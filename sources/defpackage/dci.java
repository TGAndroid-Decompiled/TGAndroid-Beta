package defpackage;

import org.telegram.tgnet.TLObject;
public abstract class dci {
    public static long a(oud oudVar) {
        long j = oudVar.balance;
        long j2 = 0;
        if (TLObject.hasFlag(oudVar.flags, 4)) {
            j2 = Math.max(0L, oudVar.staked_balance);
        }
        return j + j2;
    }
}
