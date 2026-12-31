package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class no3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public no3(Context context, umf umfVar) {
        this.d = context.getApplicationContext();
        this.e = umfVar;
        this.c = 15000L;
        this.h = new vmf();
        this.g = xjb.a;
    }

    public static no3 c(oh2 oh2Var, dc6 dc6Var) {
        int i;
        long nativeSessionNew;
        io3 io3Var = (io3) oh2Var.b;
        long n = DictationAsr.n(io3Var);
        if (n == 0) {
            return null;
        }
        no3 no3Var = new no3(oh2Var, dc6Var);
        String a = io3Var.a((String) oh2Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.P()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(n, a, str, i, !DictationAsr.P());
        no3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.s0(io3Var);
            return null;
        }
        return no3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.s0((io3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no3.b(java.lang.String):void");
    }

    public no3(oh2 oh2Var, dc6 dc6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = oh2Var;
        this.e = (io3) oh2Var.b;
        this.f = dc6Var;
    }
}
