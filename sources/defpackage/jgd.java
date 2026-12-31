package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class jgd extends TLObject {
    public String digital_credential_payload;
    public String nonce;

    @Override
    public final String getName() {
        return "auth.firebasePnvIntent";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.nonce = inputSerializedData.readString(z);
        this.digital_credential_payload = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-547700724);
        outputSerializedData.writeString(this.nonce);
        outputSerializedData.writeString(this.digital_credential_payload);
    }
}
