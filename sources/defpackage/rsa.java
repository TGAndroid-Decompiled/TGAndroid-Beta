package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class rsa implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public rsa(rm7 rm7Var, wv5 wv5Var) {
        this.b = rm7Var;
        this.c = wv5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (tsa) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = fdf.a;
                egf.L3();
                int i2 = agf.a;
                egf.L3();
                int i3 = fdf.a;
                return ((rm7) obj2).b.h((wv5) obj);
        }
    }

    public rsa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
