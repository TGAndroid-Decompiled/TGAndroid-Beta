package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class lge extends TLMethod {
    public int offer_msg_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return erd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.acceptStarGiftOnchainOffer";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-71655714);
        outputSerializedData.writeInt32(this.offer_msg_id);
    }
}
