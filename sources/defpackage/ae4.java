package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ae4 implements bk2 {
    public final File a;
    public final fba b;
    public final ns5 c;
    public final wd4 d;
    public final AtomicBoolean e;
    public final hl7 f;

    public ae4(File file, fba fbaVar, ns5 ns5Var, wd4 wd4Var) {
        fbaVar.getClass();
        ns5Var.getClass();
        this.a = file;
        this.b = fbaVar;
        this.c = ns5Var;
        this.d = wd4Var;
        this.e = new AtomicBoolean(false);
        this.f = new hl7();
    }

    public final java.lang.Object a(defpackage.g83 r8, defpackage.jx2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae4.a(g83, jx2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.w83 r10, defpackage.jx2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae4.b(w83, jx2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
