package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class h45 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final gr7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public h45(fg7 fg7Var, HashMap hashMap, String str, fl6 fl6Var, long j, int i) {
        this.d = fg7Var;
        this.e = hashMap;
        this.f = str;
        this.g = fl6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        gr7 gr7Var = this.d;
        switch (b) {
            case 0:
                gl.d3(new ms0(tL_error, tLObject, (TwoStepVerificationActivity) gr7Var, (e) obj3, this.b, (ct0) obj2, (hz) obj, this.c));
                return;
            default:
                gl.d3(new pe((fg7) gr7Var, (HashMap) obj3, (String) obj2, tLObject, (fl6) obj, this.b, this.c));
                return;
        }
    }

    public h45(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ct0 ct0Var, hz hzVar, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = ct0Var;
        this.g = hzVar;
        this.c = i;
    }
}
