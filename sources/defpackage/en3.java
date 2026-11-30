package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class en3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public en3(Context context, tic ticVar) {
        this.d = context.getApplicationContext();
        this.e = ticVar;
        this.c = 15000L;
        this.h = new uic();
        this.g = skb.a;
    }

    public static en3 c(cn3 cn3Var, za6 za6Var) {
        int i;
        long nativeSessionNew;
        an3 an3Var = (an3) cn3Var.b;
        long h = DictationAsr.h(an3Var);
        if (h == 0) {
            return null;
        }
        en3 en3Var = new en3(cn3Var, za6Var);
        String a = an3Var.a((String) cn3Var.c);
        String str = a.split(",")[0];
        if (qia.o() == 0) {
            i = 2;
        } else {
            i = 4;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, i);
        en3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.V(an3Var);
            return null;
        }
        return en3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.V((an3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en3.b(java.lang.String):void");
    }

    public en3(cn3 cn3Var, za6 za6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = cn3Var;
        this.e = (an3) cn3Var.b;
        this.f = za6Var;
    }
}
