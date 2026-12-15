package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class eh4 implements dm2 {
    public final File a;
    public final sha b;
    public final wx5 c;
    public final ah4 d;
    public final AtomicBoolean e;
    public final jq7 f;

    public eh4(File file, sha shaVar, wx5 wx5Var, ah4 ah4Var) {
        shaVar.getClass();
        wx5Var.getClass();
        this.a = file;
        this.b = shaVar;
        this.c = wx5Var;
        this.d = ah4Var;
        this.e = new AtomicBoolean(false);
        this.f = new jq7();
    }

    public final java.lang.Object a(defpackage.sa3 r8, defpackage.rz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh4.a(sa3, rz2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.ib3 r10, defpackage.rz2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh4.b(ib3, rz2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
