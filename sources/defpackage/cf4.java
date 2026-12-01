package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class cf4 implements vk2 {
    public final File a;
    public final pda b;
    public final ou5 c;
    public final ye4 d;
    public final AtomicBoolean e;
    public final jn7 f;

    public cf4(File file, pda pdaVar, ou5 ou5Var, ye4 ye4Var) {
        pdaVar.getClass();
        ou5Var.getClass();
        this.a = file;
        this.b = pdaVar;
        this.c = ou5Var;
        this.d = ye4Var;
        this.e = new AtomicBoolean(false);
        this.f = new jn7();
    }

    public final java.lang.Object a(defpackage.d93 r8, defpackage.ey2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf4.a(d93, ey2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.t93 r10, defpackage.ey2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf4.b(t93, ey2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
