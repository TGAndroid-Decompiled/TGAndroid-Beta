package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class mld extends TLMethod {
    public h5c credential;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1738457409 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (uhc) TLObject.TLdeserialize("passkey", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.registerPasskey";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1437867990);
        this.credential.serializeToStream(outputSerializedData);
    }
}
