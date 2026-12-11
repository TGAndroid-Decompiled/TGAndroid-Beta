package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class rt7 {
    public static final rt7[] g = new rt7[4];
    public final int a;
    public boolean c;
    public boolean d;
    public qt7 f;
    public final zu4 b = new zu4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public rt7(int i) {
        this.a = i;
    }

    public static rt7 b(int i) {
        rt7[] rt7VarArr = g;
        if (rt7VarArr[i] == null) {
            rt7VarArr[i] = new rt7(i);
        }
        return rt7VarArr[i];
    }

    public final File a() {
        return new File(a.h(), gp9.l(new StringBuilder("news_translations_"), this.a, ".dat"));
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
        Utilities.e.b(new qt7(this, (byte) 1));
    }
}
