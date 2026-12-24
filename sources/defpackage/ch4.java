package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ch4 implements dm2 {
    public final File a;
    public final rja b;
    public final ky5 c;
    public final yg4 d;
    public final AtomicBoolean e;
    public final or7 f;

    public ch4(File file, rja rjaVar, ky5 ky5Var, yg4 yg4Var) {
        rjaVar.getClass();
        ky5Var.getClass();
        this.a = file;
        this.b = rjaVar;
        this.c = ky5Var;
        this.d = yg4Var;
        this.e = new AtomicBoolean(false);
        this.f = new or7();
    }

    public final java.lang.Object a(defpackage.na3 r8, defpackage.oz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch4.a(na3, oz2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.db3 r10, defpackage.oz2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch4.b(db3, oz2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
