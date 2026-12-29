package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class rbc extends TLObject {
    public byte[] body;
    public byte[] challenge_answer;
    public s4d proof;
    public long session_id;

    @Override
    public final String getName() {
        return "inputTonConnectOauthSession";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.session_id = inputSerializedData.readInt64(z);
        this.challenge_answer = inputSerializedData.readByteArray(z);
        this.body = inputSerializedData.readByteArray(z);
        int readInt32 = inputSerializedData.readInt32(z);
        if (1622985485 != readInt32) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        this.proof = (s4d) TLObject.TLdeserialize("walletOwnershipProof", tLObject, inputSerializedData, readInt32, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1654613710);
        outputSerializedData.writeInt64(this.session_id);
        outputSerializedData.writeByteArray(this.challenge_answer);
        outputSerializedData.writeByteArray(this.body);
        this.proof.serializeToStream(outputSerializedData);
    }
}
