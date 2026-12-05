package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class so3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public so3(Context context, kmc kmcVar) {
        this.d = context.getApplicationContext();
        this.e = kmcVar;
        this.c = 15000L;
        this.h = new lmc();
        this.g = eob.a;
    }

    public static so3 c(oo3 oo3Var, cd6 cd6Var) {
        int i;
        long nativeSessionNew;
        mo3 mo3Var = (mo3) oo3Var.b;
        long h = DictationAsr.h(mo3Var);
        if (h == 0) {
            return null;
        }
        so3 so3Var = new so3(oo3Var, cd6Var);
        String a = mo3Var.a((String) oo3Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.D()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, i, !DictationAsr.D());
        so3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.d0(mo3Var);
            return null;
        }
        return so3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.d0((mo3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so3.b(java.lang.String):void");
    }

    public so3(oo3 oo3Var, cd6 cd6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = oo3Var;
        this.e = (mo3) oo3Var.b;
        this.f = cd6Var;
    }
}
