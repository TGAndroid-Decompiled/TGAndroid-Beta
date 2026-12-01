package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class mpa implements Callable {
    public final byte a = 1;
    public final Object b;
    public final Object c;

    public mpa(ak7 ak7Var, it5 it5Var) {
        this.b = ak7Var;
        this.c = it5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (opa) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = s9f.a;
                rcf.O3();
                int i2 = ncf.a;
                rcf.O3();
                int i3 = s9f.a;
                return ((ak7) obj2).b.e((it5) obj);
        }
    }

    public mpa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
