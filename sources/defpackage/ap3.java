package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class ap3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public ap3(Context context, cnc cncVar) {
        this.d = context.getApplicationContext();
        this.e = cncVar;
        this.c = 15000L;
        this.h = new dnc();
        this.g = epb.a;
    }

    public static ap3 c(wo3 wo3Var, le6 le6Var) {
        int i;
        long nativeSessionNew;
        uo3 uo3Var = (uo3) wo3Var.b;
        long h = DictationAsr.h(uo3Var);
        if (h == 0) {
            return null;
        }
        ap3 ap3Var = new ap3(wo3Var, le6Var);
        String a = uo3Var.a((String) wo3Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.D()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, i, !DictationAsr.D());
        ap3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.d0(uo3Var);
            return null;
        }
        return ap3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.d0((uo3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap3.b(java.lang.String):void");
    }

    public ap3(wo3 wo3Var, le6 le6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = wo3Var;
        this.e = (uo3) wo3Var.b;
        this.f = le6Var;
    }
}
