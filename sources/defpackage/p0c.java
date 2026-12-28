package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p0c extends TLObject {
    public boolean autofill_new_broadcasts;
    public boolean autofill_new_correspondents;
    public boolean autofill_public_groups;
    private int flags;
    public int id;
    public TLRPC.ChatPhoto photo;
    public String title;

    public static p0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-11252123 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (p0c) TLObject.TLdeserialize("folder", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "folder";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.autofill_new_broadcasts = TLObject.hasFlag(readInt32, 1);
        this.autofill_public_groups = TLObject.hasFlag(this.flags, 2);
        this.autofill_new_correspondents = TLObject.hasFlag(this.flags, 4);
        this.id = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.photo = TLRPC.ChatPhoto.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-11252123);
        int flag = TLObject.setFlag(this.flags, 1, this.autofill_new_broadcasts);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.autofill_public_groups);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.autofill_new_correspondents);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.photo.serializeToStream(outputSerializedData);
        }
    }
}
