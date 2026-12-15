package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class sta implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public sta(bn7 bn7Var, qw5 qw5Var) {
        this.b = bn7Var;
        this.c = qw5Var;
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
                int i = pef.a;
                ohf.M3();
                int i2 = khf.a;
                ohf.M3();
                int i3 = pef.a;
                return ((bn7) obj2).b.h((qw5) obj);
        }
    }

    public sta(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
