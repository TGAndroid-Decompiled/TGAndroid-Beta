package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class pva implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public pva(jo7 jo7Var, fx5 fx5Var) {
        this.b = jo7Var;
        this.c = fx5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (rva) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = lif.a;
                klf.M3();
                int i2 = glf.a;
                klf.M3();
                int i3 = lif.a;
                return ((jo7) obj2).b.h((fx5) obj);
        }
    }

    public pva(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
