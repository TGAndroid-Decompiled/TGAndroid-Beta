package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class i45 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final jr7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public i45(fg7 fg7Var, HashMap hashMap, String str, gl6 gl6Var, long j, int i) {
        this.d = fg7Var;
        this.e = hashMap;
        this.f = str;
        this.g = gl6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        jr7 jr7Var = this.d;
        switch (b) {
            case 0:
                gl.d3(new ms0(tL_error, tLObject, (TwoStepVerificationActivity) jr7Var, (e) obj3, this.b, (ct0) obj2, (hz) obj, this.c));
                return;
            default:
                gl.d3(new pe((fg7) jr7Var, (HashMap) obj3, (String) obj2, tLObject, (gl6) obj, this.b, this.c));
                return;
        }
    }

    public i45(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ct0 ct0Var, hz hzVar, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = ct0Var;
        this.g = hzVar;
        this.c = i;
    }
}
