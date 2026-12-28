package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class eld extends TLMethod {
    public w2c password;
    public int period;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-614138572 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (p4d) TLObject.TLdeserialize("account.tmpPassword", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.getTmpPassword";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1151208273);
        this.password.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.period);
    }
}
