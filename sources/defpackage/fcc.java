package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class fcc extends ecc {
    public byte[] anchor_public_key;
    private int flags;
    public s4d proof;
    public byte[] public_key;

    @Override
    public final String getName() {
        return "inputWalletImported";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.flags = inputSerializedData.readInt32(z);
        this.public_key = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.anchor_public_key = inputSerializedData.readByteArray(z);
        }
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
        boolean z;
        outputSerializedData.writeInt32(1722182203);
        int i = this.flags;
        if (this.anchor_public_key != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeByteArray(this.public_key);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeByteArray(this.anchor_public_key);
        }
        this.proof.serializeToStream(outputSerializedData);
    }
}
