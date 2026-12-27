package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class c28 {
    public static final c28[] g = new c28[4];
    public final int a;
    public boolean c;
    public boolean d;
    public b28 f;
    public final t05 b = new t05(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public c28(int i) {
        this.a = i;
    }

    public static c28 b(int i) {
        c28[] c28VarArr = g;
        if (c28VarArr[i] == null) {
            c28VarArr[i] = new c28(i);
        }
        return c28VarArr[i];
    }

    public final File a() {
        return new File(a.h(), ayb.j(new StringBuilder("news_translations_"), this.a, ".dat"));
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
        Utilities.e.b(new b28(this, (byte) 1));
    }
}
