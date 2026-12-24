package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class f3b implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public f3b(ku7 ku7Var, x26 x26Var) {
        this.b = ku7Var;
        this.c = x26Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (h3b) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = wrf.a;
                wuf.N1();
                int i2 = suf.a;
                wuf.N1();
                int i3 = wrf.a;
                return ((ku7) obj2).b.u((x26) obj);
        }
    }

    public f3b(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
