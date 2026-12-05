package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class hg4 implements il2 {
    public final File a;
    public final mfa b;
    public final rv5 c;
    public final dg4 d;
    public final AtomicBoolean e;
    public final ko7 f;

    public hg4(File file, mfa mfaVar, rv5 rv5Var, dg4 dg4Var) {
        mfaVar.getClass();
        rv5Var.getClass();
        this.a = file;
        this.b = mfaVar;
        this.c = rv5Var;
        this.d = dg4Var;
        this.e = new AtomicBoolean(false);
        this.f = new ko7();
    }

    public final java.lang.Object a(defpackage.w93 r8, defpackage.xy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg4.a(w93, xy2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.ma3 r10, defpackage.xy2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg4.b(ma3, xy2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
