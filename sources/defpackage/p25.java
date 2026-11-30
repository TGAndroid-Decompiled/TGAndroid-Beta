package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class p25 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final ap7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public p25(ce7 ce7Var, HashMap hashMap, String str, ej6 ej6Var, long j, int i) {
        this.d = ce7Var;
        this.e = hashMap;
        this.f = str;
        this.g = ej6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        ap7 ap7Var = this.d;
        switch (b) {
            case 0:
                gl.d3(new as0(tL_error, tLObject, (TwoStepVerificationActivity) ap7Var, (e) obj3, this.b, (qs0) obj2, (vy) obj, this.c));
                return;
            default:
                gl.d3(new pe((ce7) ap7Var, (HashMap) obj3, (String) obj2, tLObject, (ej6) obj, this.b, this.c));
                return;
        }
    }

    public p25(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, qs0 qs0Var, vy vyVar, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = qs0Var;
        this.g = vyVar;
        this.c = i;
    }
}
