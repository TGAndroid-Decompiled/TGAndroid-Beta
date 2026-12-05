package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class rs7 {
    public static final rs7[] g = new rs7[4];
    public final int a;
    public boolean c;
    public boolean d;
    public qs7 f;
    public final su4 b = new su4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public rs7(int i) {
        this.a = i;
    }

    public static rs7 b(int i) {
        rs7[] rs7VarArr = g;
        if (rs7VarArr[i] == null) {
            rs7VarArr[i] = new rs7(i);
        }
        return rs7VarArr[i];
    }

    public final File a() {
        return new File(a.h(), io9.k(new StringBuilder("news_translations_"), this.a, ".dat"));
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
        Utilities.e.b(new qs7(this, (byte) 1));
    }
}
