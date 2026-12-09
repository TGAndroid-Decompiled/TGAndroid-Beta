package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class bp3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public bp3(Context context, nnc nncVar) {
        this.d = context.getApplicationContext();
        this.e = nncVar;
        this.c = 15000L;
        this.h = new onc();
        this.g = ipb.a;
    }

    public static bp3 c(xo3 xo3Var, me6 me6Var) {
        int i;
        long nativeSessionNew;
        vo3 vo3Var = (vo3) xo3Var.b;
        long h = DictationAsr.h(vo3Var);
        if (h == 0) {
            return null;
        }
        bp3 bp3Var = new bp3(xo3Var, me6Var);
        String a = vo3Var.a((String) xo3Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.D()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, i, !DictationAsr.D());
        bp3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.d0(vo3Var);
            return null;
        }
        return bp3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.d0((vo3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp3.b(java.lang.String):void");
    }

    public bp3(xo3 xo3Var, me6 me6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = xo3Var;
        this.e = (vo3) xo3Var.b;
        this.f = me6Var;
    }
}
