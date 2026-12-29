package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class n8e extends TLMethod {
    private int flags;
    public c7c invoice;
    public d0c theme_params;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        shd shdVar;
        if (i != -1610250415) {
            if (i != -1272590367) {
                if (i != 2079764828) {
                    shdVar = null;
                } else {
                    shdVar = new shd();
                }
            } else {
                shdVar = new shd();
            }
        } else {
            shdVar = new shd();
        }
        return (shd) TLObject.TLdeserialize("payments.PaymentForm", shdVar, inputSerializedData, i, z);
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
