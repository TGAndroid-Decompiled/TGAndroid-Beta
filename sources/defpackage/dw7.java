package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class dw7 {
    public static final dw7[] g = new dw7[4];
    public final int a;
    public boolean c;
    public boolean d;
    public cw7 f;
    public final uw4 b = new uw4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public dw7(int i) {
        this.a = i;
    }

    public static dw7 b(int i) {
        dw7[] dw7VarArr = g;
        if (dw7VarArr[i] == null) {
            dw7VarArr[i] = new dw7(i);
        }
        return dw7VarArr[i];
    }

    public final File a() {
        return new File(a.h(), mob.k(new StringBuilder("news_translations_"), this.a, ".dat"));
    }

    public final void c(Runnable runnable) {
        if (this.c) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (runnable != null) {
            this.e.add(runnable);
        }
        if (this.d) {
            return;
        }
        this.d = true;
        Utilities.e.b(new cw7(this, (byte) 1));
    }
}
