package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class r1b implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public r1b(ys7 ys7Var, q16 q16Var) {
        this.b = ys7Var;
        this.c = q16Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (t1b) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = jpf.a;
                jsf.g2();
                int i2 = fsf.a;
                jsf.g2();
                int i3 = jpf.a;
                return ((ys7) obj2).b.u((q16) obj);
        }
    }

    public r1b(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
