package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class uk4 implements gn2 {
    public final File a;
    public final spa b;
    public final c36 c;
    public final qk4 d;
    public final AtomicBoolean e;
    public final lw7 f;

    public uk4(File file, spa spaVar, c36 c36Var, qk4 qk4Var) {
        spaVar.getClass();
        c36Var.getClass();
        this.a = file;
        this.b = spaVar;
        this.c = c36Var;
        this.d = qk4Var;
        this.e = new AtomicBoolean(false);
        this.f = new lw7();
    }

    public final java.lang.Object a(defpackage.yb3 r8, defpackage.w03 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk4.a(yb3, w03):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.oc3 r10, defpackage.w03 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk4.b(oc3, w03):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
