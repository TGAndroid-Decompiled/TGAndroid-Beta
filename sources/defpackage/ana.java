package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class ana implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public ana(ck7 ck7Var, rt5 rt5Var) {
        this.b = ck7Var;
        this.c = rt5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (cna) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = rci.a;
                rfi.k();
                int i2 = nfi.a;
                rfi.k();
                int i3 = rci.a;
                return ((ck7) obj2).b.u((rt5) obj);
        }
    }

    public ana(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
