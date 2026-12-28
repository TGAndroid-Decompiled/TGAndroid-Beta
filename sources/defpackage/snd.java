package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class snd extends TLMethod {
    public xyb purpose;
    public uyb verification;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -507835039) {
            if (i != 731303195) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (g3d) TLObject.TLdeserialize("account.EmailVerified", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.verifyEmail";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(53322959);
        this.purpose.serializeToStream(outputSerializedData);
        this.verification.serializeToStream(outputSerializedData);
    }
}
