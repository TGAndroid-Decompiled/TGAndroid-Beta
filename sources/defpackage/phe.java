package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class phe extends TLMethod {
    public int msg_id;
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        lqd lqdVar;
        if (i != -625215430) {
            if (i != 1891958275) {
                lqdVar = null;
            } else {
                lqdVar = new lqd();
            }
        } else {
            lqdVar = new lqd();
        }
        return (lqd) TLObject.TLdeserialize("payments.PaymentReceipt", lqdVar, inputSerializedData, i, z);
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
