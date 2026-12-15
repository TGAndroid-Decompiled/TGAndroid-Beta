package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class vta implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public vta(en7 en7Var, sw5 sw5Var) {
        this.b = en7Var;
        this.c = sw5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (xta) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = zef.a;
                yhf.M3();
                int i2 = uhf.a;
                yhf.M3();
                int i3 = zef.a;
                return ((en7) obj2).b.h((sw5) obj);
        }
    }

    public vta(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
