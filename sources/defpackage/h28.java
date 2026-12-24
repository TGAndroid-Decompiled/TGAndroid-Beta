package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class h28 {
    public static final h28[] g = new h28[4];
    public final int a;
    public boolean c;
    public boolean d;
    public g28 f;
    public final z05 b = new z05(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public h28(int i) {
        this.a = i;
    }

    public static h28 b(int i) {
        h28[] h28VarArr = g;
        if (h28VarArr[i] == null) {
            h28VarArr[i] = new h28(i);
        }
        return h28VarArr[i];
    }

    public final File a() {
        return new File(a.h(), xyb.i(new StringBuilder("news_translations_"), this.a, ".dat"));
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
        Utilities.e.b(new g28(this, (byte) 1));
    }
}
