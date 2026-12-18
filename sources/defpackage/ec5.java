package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ec5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final r18 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ec5(ep7 ep7Var, HashMap hashMap, String str, cu6 cu6Var, long j, int i) {
        this.d = ep7Var;
        this.e = hashMap;
        this.f = str;
        this.g = cu6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        r18 r18Var = this.d;
        switch (b) {
            case 0:
                cm.f3(new xt0(tL_error, tLObject, (TwoStepVerificationActivity) r18Var, (e) obj3, this.b, (nu0) obj2, (m00) obj, this.c));
                return;
            default:
                cm.f3(new mf((ep7) r18Var, (HashMap) obj3, (String) obj2, tLObject, (cu6) obj, this.b, this.c));
                return;
        }
    }

    public ec5(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, nu0 nu0Var, m00 m00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = nu0Var;
        this.g = m00Var;
        this.c = i;
    }
}
