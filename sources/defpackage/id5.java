package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class id5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final a38 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public id5(kq7 kq7Var, HashMap hashMap, String str, fv6 fv6Var, long j, int i) {
        this.d = kq7Var;
        this.e = hashMap;
        this.f = str;
        this.g = fv6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        a38 a38Var = this.d;
        switch (b) {
            case 0:
                an.h3(new ru0(tL_error, tLObject, (TwoStepVerificationActivity) a38Var, (e) obj3, this.b, (iv0) obj2, (k10) obj, this.c));
                return;
            default:
                an.h3(new lg((kq7) a38Var, (HashMap) obj3, (String) obj2, tLObject, (fv6) obj, this.b, this.c));
                return;
        }
    }

    public id5(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iv0 iv0Var, k10 k10Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = iv0Var;
        this.g = k10Var;
        this.c = i;
    }
}
