package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class h5c extends TLObject {
    public String id;
    public String raw_id;
    public i5c response;

    @Override
    public final String getName() {
        return "inputPasskeyCredentialPublicKey";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.id = inputSerializedData.readString(z);
        this.raw_id = inputSerializedData.readString(z);
        int readInt32 = inputSerializedData.readInt32(z);
        if (readInt32 != -1021329078) {
            if (readInt32 != 1046713180) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        this.response = (i5c) TLObject.TLdeserialize("InputPasskeyResponse", tLObject, inputSerializedData, readInt32, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1009235855);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.raw_id);
        this.response.serializeToStream(outputSerializedData);
    }
}
