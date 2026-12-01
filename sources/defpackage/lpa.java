package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class lpa implements Callable {
    public final byte a = 1;
    public final Object b;
    public final Object c;

    public lpa(ak7 ak7Var, jt5 jt5Var) {
        this.b = ak7Var;
        this.c = jt5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (npa) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = r9f.a;
                qcf.O3();
                int i2 = mcf.a;
                qcf.O3();
                int i3 = r9f.a;
                return ((ak7) obj2).b.e((jt5) obj);
        }
    }

    public lpa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
