package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class sta implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public sta(io7 io7Var, bx5 bx5Var) {
        this.b = io7Var;
        this.c = bx5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (uta) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = e5i.a;
                d8i.k();
                int i2 = z7i.a;
                d8i.k();
                int i3 = e5i.a;
                return ((io7) obj2).b.u((bx5) obj);
        }
    }

    public sta(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
