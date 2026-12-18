package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class ds3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public ds3(Context context, uyc uycVar) {
        this.d = context.getApplicationContext();
        this.e = uycVar;
        this.c = 15000L;
        this.h = new vyc();
        this.g = dzb.a;
    }

    public static ds3 c(re3 re3Var, qk6 qk6Var) {
        int i;
        long nativeSessionNew;
        yr3 yr3Var = (yr3) re3Var.b;
        long h = DictationAsr.h(yr3Var);
        if (h == 0) {
            return null;
        }
        ds3 ds3Var = new ds3(re3Var, qk6Var);
        String a = yr3Var.a((String) re3Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.F()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, i, !DictationAsr.F());
        ds3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.h0(yr3Var);
            return null;
        }
        return ds3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.h0((yr3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds3.b(java.lang.String):void");
    }

    public ds3(re3 re3Var, qk6 qk6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = re3Var;
        this.e = (yr3) re3Var.b;
        this.f = qk6Var;
    }
}
