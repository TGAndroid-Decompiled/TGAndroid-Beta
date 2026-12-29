package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class hld extends fld {
    public byte[] request_token;

    @Override
    public final String getName() {
        return "upload.cdnFileReuploadNeeded";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.request_token = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-290921362);
        outputSerializedData.writeByteArray(this.request_token);
    }
}
