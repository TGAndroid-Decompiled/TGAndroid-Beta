package defpackage;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;
public final class aqa implements Callable {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public aqa(tk7 tk7Var, cu5 cu5Var) {
        this.b = tk7Var;
        this.c = cu5Var;
    }

    @Override
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (dqa) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = raf.a;
                qdf.O3();
                int i2 = mdf.a;
                qdf.O3();
                int i3 = raf.a;
                return ((tk7) obj2).b.h((cu5) obj);
        }
    }

    public aqa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
