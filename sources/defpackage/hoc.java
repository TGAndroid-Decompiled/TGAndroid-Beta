package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class hoc extends goc {
    private int flags;
    public byte[] option;
    public boolean optional;

    @Override
    public final String getName() {
        return "reportResultAddComment";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.optional = TLObject.hasFlag(readInt32, 1);
        this.option = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1862904881);
        int flag = TLObject.setFlag(this.flags, 1, this.optional);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeByteArray(this.option);
    }
}
