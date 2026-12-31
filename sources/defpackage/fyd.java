package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class fyd extends TLMethod {
    public String email;
    public dwb purpose;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-2128640689 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (ffd) TLObject.TLdeserialize("account.sentEmailCode", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.sendVerifyEmailCode";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1730136133);
        this.purpose.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.email);
    }
}
