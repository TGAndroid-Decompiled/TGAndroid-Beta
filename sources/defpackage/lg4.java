package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class lg4 implements nl2 {
    public final File a;
    public final xfa b;
    public final wv5 c;
    public final hg4 d;
    public final AtomicBoolean e;
    public final qo7 f;

    public lg4(File file, xfa xfaVar, wv5 wv5Var, hg4 hg4Var) {
        xfaVar.getClass();
        wv5Var.getClass();
        this.a = file;
        this.b = xfaVar;
        this.c = wv5Var;
        this.d = hg4Var;
        this.e = new AtomicBoolean(false);
        this.f = new qo7();
    }

    public final java.lang.Object a(defpackage.ba3 r8, defpackage.cz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg4.a(ba3, cz2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.ra3 r10, defpackage.cz2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg4.b(ra3, cz2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
