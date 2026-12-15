package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class nu7 {
    public static final nu7[] g = new nu7[4];
    public final int a;
    public boolean c;
    public boolean d;
    public mu7 f;
    public final nv4 b = new nv4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public nu7(int i) {
        this.a = i;
    }

    public static nu7 b(int i) {
        nu7[] nu7VarArr = g;
        if (nu7VarArr[i] == null) {
            nu7VarArr[i] = new nu7(i);
        }
        return nu7VarArr[i];
    }

    public final File a() {
        return new File(a.h(), ms9.k(new StringBuilder("news_translations_"), this.a, ".dat"));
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
        Utilities.e.b(new mu7(this, (byte) 1));
    }
}
