package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class he4 implements al2 {
    public final File a;
    public final lba b;
    public final it5 c;
    public final de4 d;
    public final AtomicBoolean e;
    public final cm7 f;

    public he4(File file, lba lbaVar, it5 it5Var, de4 de4Var) {
        lbaVar.getClass();
        it5Var.getClass();
        this.a = file;
        this.b = lbaVar;
        this.c = it5Var;
        this.d = de4Var;
        this.e = new AtomicBoolean(false);
        this.f = new cm7();
    }

    public final java.lang.Object a(defpackage.f93 r8, defpackage.gy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he4.a(f93, gy2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.v93 r10, defpackage.gy2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he4.b(v93, gy2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
