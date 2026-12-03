package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class ro3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public ro3(Context context, vkc vkcVar) {
        this.d = context.getApplicationContext();
        this.e = vkcVar;
        this.c = 15000L;
        this.h = new wkc();
        this.g = qmb.a;
    }

    public static ro3 c(no3 no3Var, rc6 rc6Var) {
        int i;
        long nativeSessionNew;
        lo3 lo3Var = (lo3) no3Var.b;
        long h = DictationAsr.h(lo3Var);
        if (h == 0) {
            return null;
        }
        ro3 ro3Var = new ro3(no3Var, rc6Var);
        String a = lo3Var.a((String) no3Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.B()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, i, !DictationAsr.B());
        ro3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.Z(lo3Var);
            return null;
        }
        return ro3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.Z((lo3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro3.b(java.lang.String):void");
    }

    public ro3(no3 no3Var, rc6 rc6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = no3Var;
        this.e = (lo3) no3Var.b;
        this.f = rc6Var;
    }
}
