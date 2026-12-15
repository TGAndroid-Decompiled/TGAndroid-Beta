package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class np3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public np3(Context context, woc wocVar) {
        this.d = context.getApplicationContext();
        this.e = wocVar;
        this.c = 15000L;
        this.h = new xoc();
        this.g = pqb.a;
    }

    public static np3 c(jp3 jp3Var, hf6 hf6Var) {
        int i;
        long nativeSessionNew;
        hp3 hp3Var = (hp3) jp3Var.b;
        long h = DictationAsr.h(hp3Var);
        if (h == 0) {
            return null;
        }
        np3 np3Var = new np3(jp3Var, hf6Var);
        String a = hp3Var.a((String) jp3Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.D()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, i, !DictationAsr.D());
        np3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.e0(hp3Var);
            return null;
        }
        return np3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.e0((hp3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np3.b(java.lang.String):void");
    }

    public np3(jp3 jp3Var, hf6 hf6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = jp3Var;
        this.e = (hp3) jp3Var.b;
        this.f = hf6Var;
    }
}
