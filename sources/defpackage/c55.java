package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class c55 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final as7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public c55(zg7 zg7Var, HashMap hashMap, String str, am6 am6Var, long j, int i) {
        this.d = zg7Var;
        this.e = hashMap;
        this.f = str;
        this.g = am6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        as7 as7Var = this.d;
        switch (b) {
            case 0:
                ol.d3(new ys0(tL_error, tLObject, (TwoStepVerificationActivity) as7Var, (e) obj3, this.b, (ot0) obj2, (uz) obj, this.c));
                return;
            default:
                ol.d3(new xe((zg7) as7Var, (HashMap) obj3, (String) obj2, tLObject, (am6) obj, this.b, this.c));
                return;
        }
    }

    public c55(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ot0 ot0Var, uz uzVar, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = ot0Var;
        this.g = uzVar;
        this.c = i;
    }
}
