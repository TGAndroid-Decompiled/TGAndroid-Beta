package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g0c extends TLObject {
    public String country;
    private int flags;
    public long hash;
    public boolean need_check;
    public TLRPC.TL_textWithEntities text;

    public static g0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1197736753 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (g0c) TLObject.TLdeserialize("factCheck", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "factCheck";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.need_check = TLObject.hasFlag(readInt32, 1);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.country = inputSerializedData.readString(z);
            this.text = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.hash = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1197736753);
        int flag = TLObject.setFlag(this.flags, 1, this.need_check);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.country);
            this.text.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt64(this.hash);
    }
}
