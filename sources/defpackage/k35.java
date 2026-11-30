package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class k35 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final hq7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public k35(ef7 ef7Var, HashMap hashMap, String str, ik6 ik6Var, long j, int i) {
        this.d = ef7Var;
        this.e = hashMap;
        this.f = str;
        this.g = ik6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        hq7 hq7Var = this.d;
        switch (b) {
            case 0:
                hl.d3(new as0(tL_error, tLObject, (TwoStepVerificationActivity) hq7Var, (e) obj3, this.b, (qs0) obj2, (vy) obj, this.c));
                return;
            default:
                hl.d3(new qe((ef7) hq7Var, (HashMap) obj3, (String) obj2, tLObject, (ik6) obj, this.b, this.c));
                return;
        }
    }

    public k35(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, qs0 qs0Var, vy vyVar, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = qs0Var;
        this.g = vyVar;
        this.c = i;
    }
}
