package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ohe extends TLMethod {
    private int flags;
    public g2c invoice;
    public nub theme_params;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        hqd hqdVar;
        if (i != -1610250415) {
            if (i != -1272590367) {
                if (i != 2079764828) {
                    hqdVar = null;
                } else {
                    hqdVar = new hqd();
                }
            } else {
                hqdVar = new hqd();
            }
        } else {
            hqdVar = new hqd();
        }
        return (hqd) TLObject.TLdeserialize("payments.PaymentForm", hqdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getPaymentForm";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(924093883);
        int i = this.flags;
        if (this.theme_params != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.invoice.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.theme_params.serializeToStream(outputSerializedData);
        }
    }
}
