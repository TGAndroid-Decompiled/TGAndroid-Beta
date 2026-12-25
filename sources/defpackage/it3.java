package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class it3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public it3(Context context, tzc tzcVar) {
        this.d = context.getApplicationContext();
        this.e = tzcVar;
        this.c = 15000L;
        this.h = new uzc();
        this.g = yzb.a;
    }

    public static it3 c(z63 z63Var, xl6 xl6Var) {
        int i;
        long nativeSessionNew;
        dt3 dt3Var = (dt3) z63Var.b;
        long n = DictationAsr.n(dt3Var);
        if (n == 0) {
            return null;
        }
        it3 it3Var = new it3(z63Var, xl6Var);
        String a = dt3Var.a((String) z63Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.P()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(n, a, str, i, !DictationAsr.P());
        it3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.s0(dt3Var);
            return null;
        }
        return it3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.s0((dt3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.it3.b(java.lang.String):void");
    }

    public it3(z63 z63Var, xl6 xl6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = z63Var;
        this.e = (dt3) z63Var.b;
        this.f = xl6Var;
    }
}
