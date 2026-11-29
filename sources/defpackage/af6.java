package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class af6 implements uu2 {
    public final byte a;
    public final hf6 b;

    public af6(hf6 hf6Var, byte b) {
        this.a = b;
        this.b = hf6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        hf6 hf6Var = this.b;
        switch (b) {
            case 0:
                hf6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                hf6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.c(new ye6(hf6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.c(new bf6(hf6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.c(new zdc((byte) 25, hf6Var, true));
                return;
        }
    }
}
