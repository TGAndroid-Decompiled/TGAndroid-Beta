package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class ipa implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public ipa(zj7 zj7Var, it5 it5Var) {
        this.b = zj7Var;
        this.c = it5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (kpa) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = o9f.a;
                ncf.O3();
                int i2 = jcf.a;
                ncf.O3();
                int i3 = o9f.a;
                return ((zj7) obj2).b.e((it5) obj);
        }
    }

    public ipa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
