package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class gt0 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public gt0(int i, ce ceVar, Context context, long j, ewb ewbVar, kv0 kv0Var, p pVar) {
        this.b = i;
        this.d = ceVar;
        this.e = context;
        this.c = j;
        this.f = ewbVar;
        this.g = kv0Var;
        this.h = pVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.e;
        Object obj4 = this.f;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                am.f3(new jt0(tLObject, this.b, (ce) obj5, (Context) obj3, this.c, (ewb) obj4, (kv0) obj2, (p) obj));
                return;
            case 1:
                am.f3(new jt0(this.b, tL_error, (zt0) obj5, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj4, (f00) obj2, (e) obj, this.c));
                return;
            case 2:
                xe5 xe5Var = (xe5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                te2 te2Var = (te2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    li7.s1(xe5Var.a).Z3(updates, false);
                    am.f3(new sg2(xe5Var, updates, j, (byte) 24));
                } else {
                    xe5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    am.f3(new tb5(xe5Var, hashSet, te2Var, str, (byte) 1));
                    return;
                }
                return;
            case 3:
                String str2 = LaunchActivity.D1;
                am.f3(new jt0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                return;
            default:
                Activity activity = (Activity) obj5;
                ewb ewbVar = (ewb) obj4;
                byte[] bArr = (byte[]) obj3;
                hw1 hw1Var = (hw1) obj2;
                ca7 ca7Var = (ca7) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        am.f3(new av6((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, activity, ewbVar, this.c, bArr, hw1Var, ca7Var, (byte) 4));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        am.g3(new zi9(hw1Var, activity, ewbVar, ca7Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        am.g3(new dn1(hw1Var, i, ca7Var), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    am.g3(new zi9(hw1Var, activity, ewbVar, ca7Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public gt0(int i, zt0 zt0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, f00 f00Var, e eVar, long j) {
        this.b = i;
        this.d = zt0Var;
        this.e = tL_inputCheckPasswordSRP;
        this.f = twoStepVerificationActivity;
        this.g = f00Var;
        this.h = eVar;
        this.c = j;
    }

    public gt0(xe5 xe5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, te2 te2Var, String str) {
        this.d = xe5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = te2Var;
        this.h = str;
    }

    public gt0(Activity activity, ewb ewbVar, long j, byte[] bArr, hw1 hw1Var, ca7 ca7Var, int i) {
        this.d = activity;
        this.f = ewbVar;
        this.c = j;
        this.e = bArr;
        this.g = hw1Var;
        this.h = ca7Var;
        this.b = i;
    }

    public gt0(LaunchActivity launchActivity, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = user;
        this.h = str3;
        this.c = j;
    }
}
