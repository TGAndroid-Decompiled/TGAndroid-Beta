package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ld5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final r28 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ld5(cq7 cq7Var, HashMap hashMap, String str, jv6 jv6Var, long j, int i) {
        this.d = cq7Var;
        this.e = hashMap;
        this.f = str;
        this.g = jv6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        r28 r28Var = this.d;
        switch (b) {
            case 0:
                cn.g3(new wu0(tL_error, tLObject, (TwoStepVerificationActivity) r28Var, (e) obj3, this.b, (mv0) obj2, (m10) obj, this.c));
                return;
            default:
                cn.g3(new mg((cq7) r28Var, (HashMap) obj3, (String) obj2, tLObject, (jv6) obj, this.b, this.c));
                return;
        }
    }

    public ld5(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, mv0 mv0Var, m10 m10Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = mv0Var;
        this.g = m10Var;
        this.c = i;
    }
}
