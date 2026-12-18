package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class t08 {
    public static final t08[] g = new t08[4];
    public final int a;
    public boolean c;
    public boolean d;
    public s08 f;
    public final uz4 b = new uz4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public t08(int i) {
        this.a = i;
    }

    public static t08 b(int i) {
        t08[] t08VarArr = g;
        if (t08VarArr[i] == null) {
            t08VarArr[i] = new t08(i);
        }
        return t08VarArr[i];
    }

    public final File a() {
        return new File(a.h(), cyb.h(new StringBuilder("news_translations_"), this.a, ".dat"));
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
        Utilities.e.b(new s08(this, (byte) 1));
    }
}
