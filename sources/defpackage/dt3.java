package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class dt3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public dt3(Context context, kke kkeVar) {
        this.d = context.getApplicationContext();
        this.e = kkeVar;
        this.c = 15000L;
        this.h = new lke();
        this.g = y0c.a;
    }

    public static dt3 c(t63 t63Var, tl6 tl6Var) {
        int i;
        long nativeSessionNew;
        ys3 ys3Var = (ys3) t63Var.b;
        long n = DictationAsr.n(ys3Var);
        if (n == 0) {
            return null;
        }
        dt3 dt3Var = new dt3(t63Var, tl6Var);
        String a = ys3Var.a((String) t63Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.P()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(n, a, str, i, !DictationAsr.P());
        dt3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.s0(ys3Var);
            return null;
        }
        return dt3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.s0((ys3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt3.b(java.lang.String):void");
    }

    public dt3(t63 t63Var, tl6 tl6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = t63Var;
        this.e = (ys3) t63Var.b;
        this.f = tl6Var;
    }
}
