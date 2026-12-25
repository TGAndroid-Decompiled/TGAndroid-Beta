package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class f2b implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public f2b(wt7 wt7Var, t26 t26Var) {
        this.b = wt7Var;
        this.c = t26Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (h2b) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = nqf.a;
                ntf.N1();
                int i2 = jtf.a;
                ntf.N1();
                int i3 = nqf.a;
                return ((wt7) obj2).b.u((t26) obj);
        }
    }

    public f2b(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
