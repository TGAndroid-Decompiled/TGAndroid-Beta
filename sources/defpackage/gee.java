package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class gee extends TLMethod {
    public int limit;
    public icc location;
    public int offset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (568808380 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (lld) TLObject.TLdeserialize("upload.webFile", tLObject, inputSerializedData, i, z);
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
