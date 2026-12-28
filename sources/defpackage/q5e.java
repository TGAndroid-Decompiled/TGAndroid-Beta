package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class q5e extends TLMethod {
    private int flags;
    public l4c invoice;
    public vxb theme_params;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        yed yedVar;
        if (i != -1610250415) {
            if (i != -1272590367) {
                if (i != 2079764828) {
                    yedVar = null;
                } else {
                    yedVar = new yed();
                }
            } else {
                yedVar = new yed();
            }
        } else {
            yedVar = new yed();
        }
        return (yed) TLObject.TLdeserialize("payments.PaymentForm", yedVar, inputSerializedData, i, z);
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
