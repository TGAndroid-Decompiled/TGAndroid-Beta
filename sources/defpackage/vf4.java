package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class vf4 implements ak2 {
    public final File a;
    public final lca b;
    public final ev5 c;
    public final rf4 d;
    public final AtomicBoolean e;
    public final on7 f;

    public vf4(File file, lca lcaVar, ev5 ev5Var, rf4 rf4Var) {
        lcaVar.getClass();
        ev5Var.getClass();
        this.a = file;
        this.b = lcaVar;
        this.c = ev5Var;
        this.d = rf4Var;
        this.e = new AtomicBoolean(false);
        this.f = new on7();
    }

    public final java.lang.Object a(defpackage.j83 r8, defpackage.ix2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf4.a(j83, ix2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.z83 r10, defpackage.ix2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf4.b(z83, ix2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
