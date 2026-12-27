package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tdd extends TLMethod {
    public int msg_id;
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        doc docVar;
        if (i != -625215430) {
            if (i != 1891958275) {
                docVar = null;
            } else {
                docVar = new doc();
            }
        } else {
            docVar = new doc();
        }
        return (doc) TLObject.TLdeserialize("payments.PaymentReceipt", docVar, inputSerializedData, i, z);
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
