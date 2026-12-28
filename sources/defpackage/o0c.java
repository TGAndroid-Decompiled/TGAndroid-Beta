package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class o0c extends TLObject {
    public byte[] hash;
    public int limit;
    public long offset;

    public static o0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-207944868 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (o0c) TLObject.TLdeserialize("fileHash", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "fileHash";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.offset = inputSerializedData.readInt64(z);
        this.limit = inputSerializedData.readInt32(z);
        this.hash = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-207944868);
        outputSerializedData.writeInt64(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeByteArray(this.hash);
    }
}
