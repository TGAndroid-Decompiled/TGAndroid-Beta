package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class pp3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public pp3(Context context, dpc dpcVar) {
        this.d = context.getApplicationContext();
        this.e = dpcVar;
        this.c = 15000L;
        this.h = new epc();
        this.g = wqb.a;
    }

    public static pp3 c(lp3 lp3Var, jf6 jf6Var) {
        int i;
        long nativeSessionNew;
        jp3 jp3Var = (jp3) lp3Var.b;
        long h = DictationAsr.h(jp3Var);
        if (h == 0) {
            return null;
        }
        pp3 pp3Var = new pp3(lp3Var, jf6Var);
        String a = jp3Var.a((String) lp3Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.E()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, i, !DictationAsr.E());
        pp3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.g0(jp3Var);
            return null;
        }
        return pp3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.g0((jp3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp3.b(java.lang.String):void");
    }

    public pp3(lp3 lp3Var, jf6 jf6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = lp3Var;
        this.e = (jp3) lp3Var.b;
        this.f = jf6Var;
    }
}
