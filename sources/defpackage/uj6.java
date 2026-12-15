package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class uj6 implements fw2 {
    public final byte a;
    public final bk6 b;

    public uj6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                bk6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                bk6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new sj6(bk6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new vj6(bk6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new clc((byte) 25, bk6Var, true));
                return;
        }
    }
}
