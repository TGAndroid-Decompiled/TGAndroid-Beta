package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class tu7 {
    public static final tu7[] g = new tu7[4];
    public final int a;
    public boolean c;
    public boolean d;
    public su7 f;
    public final sv4 b = new sv4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public tu7(int i) {
        this.a = i;
    }

    public static tu7 b(int i) {
        tu7[] tu7VarArr = g;
        if (tu7VarArr[i] == null) {
            tu7VarArr[i] = new tu7(i);
        }
        return tu7VarArr[i];
    }

    public final File a() {
        return new File(a.h(), ss9.k(new StringBuilder("news_translations_"), this.a, ".dat"));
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
        Utilities.e.b(new su7(this, (byte) 1));
    }
}
