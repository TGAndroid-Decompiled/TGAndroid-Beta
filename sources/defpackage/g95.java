package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class g95 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final ax7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public g95(mk7 mk7Var, HashMap hashMap, String str, sp6 sp6Var, long j, int i) {
        this.d = mk7Var;
        this.e = hashMap;
        this.f = str;
        this.g = sp6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        ax7 ax7Var = this.d;
        switch (b) {
            case 0:
                nm.h3(new tt0(tL_error, tLObject, (TwoStepVerificationActivity) ax7Var, (e) obj3, this.b, (iu0) obj2, (v00) obj, this.c));
                return;
            default:
                nm.h3(new ig((mk7) ax7Var, (HashMap) obj3, (String) obj2, tLObject, (sp6) obj, this.b, this.c));
                return;
        }
    }

    public g95(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iu0 iu0Var, v00 v00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = iu0Var;
        this.g = v00Var;
        this.c = i;
    }
}
