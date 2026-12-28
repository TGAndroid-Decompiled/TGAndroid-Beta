package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class imd extends TLMethod {
    public String email;
    public xyb purpose;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-2128640689 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (j4d) TLObject.TLdeserialize("account.sentEmailCode", tLObject, inputSerializedData, i, z);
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
