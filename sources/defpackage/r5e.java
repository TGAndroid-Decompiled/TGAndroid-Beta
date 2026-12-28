package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class r5e extends TLMethod {
    public int msg_id;
    public p5c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        cfd cfdVar;
        if (i != -625215430) {
            if (i != 1891958275) {
                cfdVar = null;
            } else {
                cfdVar = new cfd();
            }
        } else {
            cfdVar = new cfd();
        }
        return (cfd) TLObject.TLdeserialize("payments.PaymentReceipt", cfdVar, inputSerializedData, i, z);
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
