package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class iq6 implements my2 {
    public final byte a;
    public final pq6 b;

    public iq6(pq6 pq6Var, byte b) {
        this.a = b;
        this.b = pq6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        pq6 pq6Var = this.b;
        switch (b) {
            case 0:
                pq6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                pq6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new gq6(pq6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new jq6(pq6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new xuc((byte) 25, pq6Var, true));
                return;
        }
    }
}
