package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class njd extends TLMethod {
    public int limit;
    public TLRPC.InputWebFileLocation location;
    public int offset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_upload_webFile.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "upload.getWebFile";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(619086221);
        this.location.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
