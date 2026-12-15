package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class sj6 implements fw2 {
    public final byte a;
    public final zj6 b;

    public sj6(zj6 zj6Var, byte b) {
        this.a = b;
        this.b = zj6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        zj6 zj6Var = this.b;
        switch (b) {
            case 0:
                zj6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                zj6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new qj6(zj6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new tj6(zj6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new vkc((byte) 25, zj6Var, true));
                return;
        }
    }
}
