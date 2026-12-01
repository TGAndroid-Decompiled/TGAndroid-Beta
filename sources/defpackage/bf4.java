package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class bf4 implements vk2 {
    public final File a;
    public final mda b;
    public final nu5 c;
    public final xe4 d;
    public final AtomicBoolean e;
    public final in7 f;

    public bf4(File file, mda mdaVar, nu5 nu5Var, xe4 xe4Var) {
        mdaVar.getClass();
        nu5Var.getClass();
        this.a = file;
        this.b = mdaVar;
        this.c = nu5Var;
        this.d = xe4Var;
        this.e = new AtomicBoolean(false);
        this.f = new in7();
    }

    public final java.lang.Object a(defpackage.d93 r8, defpackage.ey2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf4.a(d93, ey2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.t93 r10, defpackage.ey2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf4.b(t93, ey2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
