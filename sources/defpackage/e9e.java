package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class e9e extends TLMethod {
    public g8c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (961445665 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (xid) TLObject.TLdeserialize("payments.starsRevenueAdsAccountUrl", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getStarsRevenueAdsAccountUrl";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-774377531);
        this.peer.serializeToStream(outputSerializedData);
    }
}
