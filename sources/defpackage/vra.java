package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class vra implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public vra(ll7 ll7Var, su5 su5Var) {
        this.b = ll7Var;
        this.c = su5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (xra) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = mcf.a;
                lff.L3();
                int i2 = hff.a;
                lff.L3();
                int i3 = mcf.a;
                return ((ll7) obj2).b.h((su5) obj);
        }
    }

    public vra(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
