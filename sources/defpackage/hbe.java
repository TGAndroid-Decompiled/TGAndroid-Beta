package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class hbe extends TLMethod {
    public byte[] file_token;
    public long offset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new dhd((byte) 8));
    }

    @Override
    public final String getName() {
        return "upload.getCdnFileHashes";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1847836879);
        outputSerializedData.writeByteArray(this.file_token);
        outputSerializedData.writeInt64(this.offset);
    }
}
