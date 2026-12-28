package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class cqc extends TLObject {
    public static cqc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1758614593) {
            if (i != -30197422) {
                if (i != 1998212710) {
                    tLObject = null;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.bid_levels = new ArrayList<>();
                    tLObject2.top_bidders = new ArrayList<>();
                    tLObject2.rounds = new ArrayList<>();
                    tLObject = tLObject2;
                }
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (cqc) TLObject.TLdeserialize("StarGiftAuctionState", tLObject, inputSerializedData, i, z);
    }
}
