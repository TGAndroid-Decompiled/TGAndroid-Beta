package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class bqa implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public bqa(uk7 uk7Var, du5 du5Var) {
        this.b = uk7Var;
        this.c = du5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (eqa) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = saf.a;
                rdf.O3();
                int i2 = ndf.a;
                rdf.O3();
                int i3 = saf.a;
                return ((uk7) obj2).b.h((du5) obj);
        }
    }

    public bqa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
