package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class r55 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final ut7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public r55(qh7 qh7Var, HashMap hashMap, String str, qm6 qm6Var, long j, int i) {
        this.d = qh7Var;
        this.e = hashMap;
        this.f = str;
        this.g = qm6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        ut7 ut7Var = this.d;
        switch (b) {
            case 0:
                ul.e3(new et0(tL_error, tLObject, (TwoStepVerificationActivity) ut7Var, (e) obj3, this.b, (ut0) obj2, (a00) obj, this.c));
                return;
            default:
                ul.e3(new ef((qh7) ut7Var, (HashMap) obj3, (String) obj2, tLObject, (qm6) obj, this.b, this.c));
                return;
        }
    }

    public r55(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ut0 ut0Var, a00 a00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = ut0Var;
        this.g = a00Var;
        this.c = i;
    }
}
