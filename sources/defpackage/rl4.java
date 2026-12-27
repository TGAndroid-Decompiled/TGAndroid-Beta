package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class rl4 implements bo2 {
    public final File a;
    public final bra b;
    public final b46 c;
    public final nl4 d;
    public final AtomicBoolean e;
    public final sx7 f;

    public rl4(File file, bra braVar, b46 b46Var, nl4 nl4Var) {
        braVar.getClass();
        b46Var.getClass();
        this.a = file;
        this.b = braVar;
        this.c = b46Var;
        this.d = nl4Var;
        this.e = new AtomicBoolean(false);
        this.f = new sx7();
    }

    public final java.lang.Object a(defpackage.uc3 r8, defpackage.q13 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl4.a(uc3, q13):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.kd3 r10, defpackage.q13 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl4.b(kd3, q13):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
