package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class od5 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final f38 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public od5(pq7 pq7Var, HashMap hashMap, String str, mv6 mv6Var, long j, int i) {
        this.d = pq7Var;
        this.e = hashMap;
        this.f = str;
        this.g = mv6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        f38 f38Var = this.d;
        switch (b) {
            case 0:
                cn.g3(new xu0(tL_error, tLObject, (TwoStepVerificationActivity) f38Var, (e) obj3, this.b, (nv0) obj2, (m10) obj, this.c));
                return;
            default:
                cn.g3(new mg((pq7) f38Var, (HashMap) obj3, (String) obj2, tLObject, (mv6) obj, this.b, this.c));
                return;
        }
    }

    public od5(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, nv0 nv0Var, m10 m10Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = nv0Var;
        this.g = m10Var;
        this.c = i;
    }
}
