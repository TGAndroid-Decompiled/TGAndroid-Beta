package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class bn3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public bn3(Context context, lhc lhcVar) {
        this.d = context.getApplicationContext();
        this.e = lhcVar;
        this.c = 15000L;
        this.h = new mhc();
        this.g = ljb.a;
    }

    public static bn3 c(zm3 zm3Var, w96 w96Var) {
        int i;
        long nativeSessionNew;
        xm3 xm3Var = (xm3) zm3Var.b;
        long h = DictationAsr.h(xm3Var);
        if (h == 0) {
            return null;
        }
        bn3 bn3Var = new bn3(zm3Var, w96Var);
        String a = xm3Var.a((String) zm3Var.c);
        String str = a.split(",")[0];
        if (kha.o() == 0) {
            i = 2;
        } else {
            i = 4;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, i);
        bn3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.U(xm3Var);
            return null;
        }
        return bn3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.U((xm3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn3.b(java.lang.String):void");
    }

    public bn3(zm3 zm3Var, w96 w96Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = zm3Var;
        this.e = (xm3) zm3Var.b;
        this.f = w96Var;
    }
}
