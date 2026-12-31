package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class avd extends TLObject {
    public double apr;
    public long available;
    public long daily_profit;
    public boolean deposits_closed;
    public long earned_total;
    public int flags;
    public boolean halted;
    public long monthly_profit;
    public long pending_ton;
    public int round_closes_at;
    public long staked;

    public static avd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -653652662) {
            if (i != 2012441587) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (avd) TLObject.TLdeserialize("wallet.StakingInfo", tLObject, inputSerializedData, i, z);
    }
}
