package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class gna implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public gna(si7 si7Var, es5 es5Var) {
        this.b = si7Var;
        this.c = es5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (ina) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = j7f.a;
                iaf.O3();
                int i2 = eaf.a;
                iaf.O3();
                int i3 = j7f.a;
                return ((si7) obj2).b.e((es5) obj);
        }
    }

    public gna(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
