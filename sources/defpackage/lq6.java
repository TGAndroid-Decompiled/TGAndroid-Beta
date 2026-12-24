package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class lq6 implements oy2 {
    public final byte a;
    public final sq6 b;

    public lq6(sq6 sq6Var, byte b) {
        this.a = b;
        this.b = sq6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        sq6 sq6Var = this.b;
        switch (b) {
            case 0:
                sq6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                sq6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new jq6(sq6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new mq6(sq6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new gwc((byte) 25, sq6Var, true));
                return;
        }
    }
}
