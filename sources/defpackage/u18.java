package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class u18 {
    public static final u18[] g = new u18[4];
    public final int a;
    public boolean c;
    public boolean d;
    public s18 f;
    public final x05 b = new x05(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public u18(int i) {
        this.a = i;
    }

    public static u18 b(int i) {
        u18[] u18VarArr = g;
        if (u18VarArr[i] == null) {
            u18VarArr[i] = new u18(i);
        }
        return u18VarArr[i];
    }

    public final File a() {
        return new File(a.h(), bxb.j(new StringBuilder("news_translations_"), this.a, ".dat"));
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
        Utilities.e.b(new s18(this, (byte) 1));
    }
}
