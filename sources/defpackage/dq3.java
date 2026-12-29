package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class dq3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public dq3(Context context, ref refVar) {
        this.d = context.getApplicationContext();
        this.e = refVar;
        this.c = 15000L;
        this.h = new sef();
        this.g = irb.a;
    }

    public static dq3 c(cl2 cl2Var, rf6 rf6Var) {
        int i;
        long nativeSessionNew;
        yp3 yp3Var = (yp3) cl2Var.b;
        long n = DictationAsr.n(yp3Var);
        if (n == 0) {
            return null;
        }
        dq3 dq3Var = new dq3(cl2Var, rf6Var);
        String a = yp3Var.a((String) cl2Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.P()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(n, a, str, i, !DictationAsr.P());
        dq3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.s0(yp3Var);
            return null;
        }
        return dq3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.s0((yp3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq3.b(java.lang.String):void");
    }

    public dq3(cl2 cl2Var, rf6 rf6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = cl2Var;
        this.e = (yp3) cl2Var.b;
        this.f = rf6Var;
    }
}
