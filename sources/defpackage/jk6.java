package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class jk6 implements dw2 {
    public final byte a;
    public final qk6 b;

    public jk6(qk6 qk6Var, byte b) {
        this.a = b;
        this.b = qk6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        qk6 qk6Var = this.b;
        switch (b) {
            case 0:
                qk6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                qk6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new hk6(qk6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new kk6(qk6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new ync((byte) 25, qk6Var, true));
                return;
        }
    }
}
