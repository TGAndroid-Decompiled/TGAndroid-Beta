package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class d55 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final as7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public d55(ah7 ah7Var, HashMap hashMap, String str, bm6 bm6Var, long j, int i) {
        this.d = ah7Var;
        this.e = hashMap;
        this.f = str;
        this.g = bm6Var;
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
                pl.e3(new zs0(tL_error, tLObject, (TwoStepVerificationActivity) as7Var, (e) obj3, this.b, (pt0) obj2, (vz) obj, this.c));
                return;
            default:
                pl.e3(new ye((ah7) as7Var, (HashMap) obj3, (String) obj2, tLObject, (bm6) obj, this.b, this.c));
                return;
        }
    }

    public d55(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, pt0 pt0Var, vz vzVar, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = pt0Var;
        this.g = vzVar;
        this.c = i;
    }
}
