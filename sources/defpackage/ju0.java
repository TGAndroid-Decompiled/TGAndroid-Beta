package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ju0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ju0(ru0 ru0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = ru0Var;
        this.e = twoStepVerificationActivity;
        this.f = activity;
        this.c = z;
        this.b = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                nm.h3(new ku0((ru0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                return;
            case 1:
                nm.h3(new lg2((tg2) obj3, tLObject, this.b, this.c, (String) obj2, (sd) obj));
                return;
            case 2:
                h87 h87Var = (h87) obj3;
                h87Var.getClass();
                nm.h3(new ku0(h87Var, tL_error, tLObject, (myb) obj2, this.c, this.b, (j87) obj));
                return;
            case 3:
                mk7 mk7Var = (mk7) obj3;
                sp6 sp6Var = (sp6) obj2;
                ik7 ik7Var = (ik7) obj;
                i9d i9dVar = null;
                if (tLObject != null) {
                    i9d i9dVar2 = (i9d) tLObject;
                    if (!i9dVar2.peers.isEmpty()) {
                        nm.h3(new y57(mk7Var, i9dVar2, (byte) 22));
                        i9dVar = i9dVar2;
                    }
                }
                nm.h3(new mu0(mk7Var, i9dVar, sp6Var, this.b, ik7Var, this.c, (byte) 4));
                return;
            case 4:
                nm.h3(new mu0((xfb) obj3, tL_error, this.c, this.b, (ubf) obj2, (ule) obj));
                return;
            case 5:
                nm.h3(new mu0((wwe) obj3, tLObject, this.c, this.b, (HashSet) obj2, (p50) obj));
                return;
            default:
                nm.h3(new ku0((x3f) obj3, (t3f) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                return;
        }
    }

    public ju0(ph0 ph0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ph0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public ju0(tg2 tg2Var, long j, boolean z, String str, sd sdVar) {
        this.a = (byte) 1;
        this.d = tg2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = sdVar;
    }

    public ju0(mk7 mk7Var, sp6 sp6Var, long j, ik7 ik7Var, boolean z) {
        this.a = (byte) 3;
        this.d = mk7Var;
        this.e = sp6Var;
        this.b = j;
        this.f = ik7Var;
        this.c = z;
    }

    public ju0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
