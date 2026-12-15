package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class vj6 implements fw2 {
    public final byte a;
    public final ck6 b;

    public vj6(ck6 ck6Var, byte b) {
        this.a = b;
        this.b = ck6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                ck6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                ck6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new tj6(ck6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new wj6(ck6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new elc((byte) 25, ck6Var, true));
                return;
        }
    }
}
