package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class sp3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public sp3(Context context, msc mscVar) {
        this.d = context.getApplicationContext();
        this.e = mscVar;
        this.c = 15000L;
        this.h = new nsc();
        this.g = itb.a;
    }

    public static sp3 c(ue3 ue3Var, yf6 yf6Var) {
        int i;
        long nativeSessionNew;
        np3 np3Var = (np3) ue3Var.b;
        long n = DictationAsr.n(np3Var);
        if (n == 0) {
            return null;
        }
        sp3 sp3Var = new sp3(ue3Var, yf6Var);
        String a = np3Var.a((String) ue3Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.P()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(n, a, str, i, !DictationAsr.P());
        sp3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.s0(np3Var);
            return null;
        }
        return sp3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.s0((np3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp3.b(java.lang.String):void");
    }

    public sp3(ue3 ue3Var, yf6 yf6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = ue3Var;
        this.e = (np3) ue3Var.b;
        this.f = yf6Var;
    }
}
