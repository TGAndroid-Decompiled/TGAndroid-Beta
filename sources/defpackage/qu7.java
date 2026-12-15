package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class qu7 {
    public static final qu7[] g = new qu7[4];
    public final int a;
    public boolean c;
    public boolean d;
    public pu7 f;
    public final pv4 b = new pv4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public qu7(int i) {
        this.a = i;
    }

    public static qu7 b(int i) {
        qu7[] qu7VarArr = g;
        if (qu7VarArr[i] == null) {
            qu7VarArr[i] = new qu7(i);
        }
        return qu7VarArr[i];
    }

    public final File a() {
        return new File(a.h(), ps9.k(new StringBuilder("news_translations_"), this.a, ".dat"));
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
        Utilities.e.b(new pu7(this, (byte) 1));
    }
}
