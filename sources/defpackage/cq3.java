package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class cq3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public cq3(Context context, vaf vafVar) {
        this.d = context.getApplicationContext();
        this.e = vafVar;
        this.c = 15000L;
        this.h = new waf();
        this.g = apb.a;
    }

    public static cq3 c(bl2 bl2Var, nf6 nf6Var) {
        int i;
        long nativeSessionNew;
        xp3 xp3Var = (xp3) bl2Var.b;
        long n = DictationAsr.n(xp3Var);
        if (n == 0) {
            return null;
        }
        cq3 cq3Var = new cq3(bl2Var, nf6Var);
        String a = xp3Var.a((String) bl2Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.P()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(n, a, str, i, !DictationAsr.P());
        cq3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.s0(xp3Var);
            return null;
        }
        return cq3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.s0((xp3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq3.b(java.lang.String):void");
    }

    public cq3(bl2 bl2Var, nf6 nf6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = bl2Var;
        this.e = (xp3) bl2Var.b;
        this.f = nf6Var;
    }
}
