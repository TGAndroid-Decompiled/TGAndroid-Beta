package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class vr7 {
    public static final vr7[] g = new vr7[4];
    public final int a;
    public boolean c;
    public boolean d;
    public ur7 f;
    public final eu4 b = new eu4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public vr7(int i) {
        this.a = i;
    }

    public static vr7 b(int i) {
        vr7[] vr7VarArr = g;
        if (vr7VarArr[i] == null) {
            vr7VarArr[i] = new vr7(i);
        }
        return vr7VarArr[i];
    }

    public final File a() {
        return new File(a.h(), loa.l(new StringBuilder("news_translations_"), this.a, ".dat"));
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
        Utilities.e.b(new ur7(this, (byte) 1));
    }
}
