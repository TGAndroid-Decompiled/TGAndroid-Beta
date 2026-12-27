package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class owc extends TLMethod {
    public String api_hash;
    public int api_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-503089271 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (jic) TLObject.TLdeserialize("auth.passkeyLoginOptions", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "auth.initPasskeyLogin";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1368051895);
        outputSerializedData.writeInt32(this.api_id);
        outputSerializedData.writeString(this.api_hash);
    }
}
