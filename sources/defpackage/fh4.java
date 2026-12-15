package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class fh4 implements dm2 {
    public final File a;
    public final vha b;
    public final zx5 c;
    public final bh4 d;
    public final AtomicBoolean e;
    public final mq7 f;

    public fh4(File file, vha vhaVar, zx5 zx5Var, bh4 bh4Var) {
        vhaVar.getClass();
        zx5Var.getClass();
        this.a = file;
        this.b = vhaVar;
        this.c = zx5Var;
        this.d = bh4Var;
        this.e = new AtomicBoolean(false);
        this.f = new mq7();
    }

    public final java.lang.Object a(defpackage.sa3 r8, defpackage.rz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh4.a(sa3, rz2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.ib3 r10, defpackage.rz2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh4.b(ib3, rz2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
