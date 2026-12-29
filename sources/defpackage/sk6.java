package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class sk6 implements pv2 {
    public final byte a;
    public final zk6 b;

    public sk6(zk6 zk6Var, byte b) {
        this.a = b;
        this.b = zk6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                zk6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                zk6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new qk6(zk6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new tk6(zk6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new s9f(zk6Var, true, (byte) 26));
                return;
        }
    }
}
