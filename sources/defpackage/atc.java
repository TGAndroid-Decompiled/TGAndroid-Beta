package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class atc extends TLObject {
    public int collection_id;
    public int flags;
    public int gifts_count;
    public long hash;
    public TLRPC.Document icon;
    public String title;

    public static atc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1653926992 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (atc) TLObject.TLdeserialize("starGiftCollection", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "starGiftCollection";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.collection_id = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.icon = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.gifts_count = inputSerializedData.readInt32(z);
        this.hash = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1653926992);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.collection_id);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.icon.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.gifts_count);
        outputSerializedData.writeInt64(this.hash);
    }
}
