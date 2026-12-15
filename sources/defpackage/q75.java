package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class q75 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final qv7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public q75(oj7 oj7Var, HashMap hashMap, String str, wo6 wo6Var, long j, int i) {
        this.d = oj7Var;
        this.e = hashMap;
        this.f = str;
        this.g = wo6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        qv7 qv7Var = this.d;
        switch (b) {
            case 0:
                bm.f3(new jt0(tL_error, tLObject, (TwoStepVerificationActivity) qv7Var, (e) obj3, this.b, (zt0) obj2, (g00) obj, this.c));
                return;
            default:
                bm.f3(new lf((oj7) qv7Var, (HashMap) obj3, (String) obj2, tLObject, (wo6) obj, this.b, this.c));
                return;
        }
    }

    public q75(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, zt0 zt0Var, g00 g00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = zt0Var;
        this.g = g00Var;
        this.c = i;
    }
}
