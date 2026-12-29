package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class o8e extends TLMethod {
    public int msg_id;
    public g8c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        whd whdVar;
        if (i != -625215430) {
            if (i != 1891958275) {
                whdVar = null;
            } else {
                whdVar = new whd();
            }
        } else {
            whdVar = new whd();
        }
        return (whd) TLObject.TLdeserialize("payments.PaymentReceipt", whdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getPaymentReceipt";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(611897804);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
    }
}
