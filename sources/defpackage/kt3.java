package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class kt3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public kt3(Context context, f1d f1dVar) {
        this.d = context.getApplicationContext();
        this.e = f1dVar;
        this.c = 15000L;
        this.h = new g1d();
        this.g = f1c.a;
    }

    public static kt3 c(b73 b73Var, zl6 zl6Var) {
        int i;
        long nativeSessionNew;
        ft3 ft3Var = (ft3) b73Var.b;
        long n = DictationAsr.n(ft3Var);
        if (n == 0) {
            return null;
        }
        kt3 kt3Var = new kt3(b73Var, zl6Var);
        String a = ft3Var.a((String) b73Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.P()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(n, a, str, i, !DictationAsr.P());
        kt3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.s0(ft3Var);
            return null;
        }
        return kt3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.s0((ft3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt3.b(java.lang.String):void");
    }

    public kt3(b73 b73Var, zl6 zl6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = b73Var;
        this.e = (ft3) b73Var.b;
        this.f = zl6Var;
    }
}
