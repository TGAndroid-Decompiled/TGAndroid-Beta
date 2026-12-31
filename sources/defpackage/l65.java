package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class l65 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final ss7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public l65(gg7 gg7Var, HashMap hashMap, String str, bm6 bm6Var, long j, int i) {
        this.d = gg7Var;
        this.e = hashMap;
        this.f = str;
        this.g = bm6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        ss7 ss7Var = this.d;
        switch (b) {
            case 0:
                pm.h3(new it0(jxbVar, tLObject, (TwoStepVerificationActivity) ss7Var, (e) obj3, this.b, (xt0) obj2, (t00) obj, this.c));
                return;
            default:
                pm.h3(new jg((gg7) ss7Var, (HashMap) obj3, (String) obj2, tLObject, (bm6) obj, this.b, this.c));
                return;
        }
    }

    public l65(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, xt0 xt0Var, t00 t00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = xt0Var;
        this.g = t00Var;
        this.c = i;
    }
}
