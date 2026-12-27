package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ucd extends TLMethod {
    public int offer_msg_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return roc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.cancelStarGiftOnchainOffer";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(470989500);
        outputSerializedData.writeInt32(this.offer_msg_id);
    }
}
