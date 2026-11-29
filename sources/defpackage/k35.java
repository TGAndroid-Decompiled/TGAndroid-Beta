package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class k35 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final kp7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public k35(ye7 ye7Var, HashMap hashMap, String str, zj6 zj6Var, long j, int i) {
        this.d = ye7Var;
        this.e = hashMap;
        this.f = str;
        this.g = zj6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        kp7 kp7Var = this.d;
        switch (b) {
            case 0:
                hm.c3(new bt0(tL_error, tLObject, (TwoStepVerificationActivity) kp7Var, (e) obj3, this.b, (rt0) obj2, (vz) obj, this.c));
                return;
            default:
                hm.c3(new rf((ye7) kp7Var, (HashMap) obj3, (String) obj2, tLObject, (zj6) obj, this.b, this.c));
                return;
        }
    }

    public k35(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, rt0 rt0Var, vz vzVar, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = rt0Var;
        this.g = vzVar;
        this.c = i;
    }
}
