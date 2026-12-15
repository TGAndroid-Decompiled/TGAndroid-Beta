package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ch4 implements dm2 {
    public final File a;
    public final pha b;
    public final ux5 c;
    public final yg4 d;
    public final AtomicBoolean e;
    public final gq7 f;

    public ch4(File file, pha phaVar, ux5 ux5Var, yg4 yg4Var) {
        phaVar.getClass();
        ux5Var.getClass();
        this.a = file;
        this.b = phaVar;
        this.c = ux5Var;
        this.d = yg4Var;
        this.e = new AtomicBoolean(false);
        this.f = new gq7();
    }

    public final java.lang.Object a(defpackage.sa3 r8, defpackage.rz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch4.a(sa3, rz2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.ib3 r10, defpackage.rz2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch4.b(ib3, rz2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
