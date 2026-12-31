package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class c4c extends a4c {
    public byte[] attestation_object;
    public nub client_data;

    @Override
    public final String getName() {
        return "inputPasskeyResponseRegister";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.client_data = nub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.attestation_object = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1046713180);
        this.client_data.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.attestation_object);
    }
}
