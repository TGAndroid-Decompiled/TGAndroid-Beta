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
public final class ut0 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ut0(int i, ee eeVar, Context context, long j, f6c f6cVar, yv0 yv0Var, o oVar) {
        this.b = i;
        this.d = eeVar;
        this.e = context;
        this.c = j;
        this.f = f6cVar;
        this.g = yv0Var;
        this.h = oVar;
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
                cm.f3(new xt0(tLObject, this.b, (ee) obj5, (Context) obj3, this.c, (f6c) obj4, (yv0) obj2, (o) obj));
                return;
            case 1:
                cm.f3(new xt0(this.b, tL_error, (nu0) obj5, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj4, (m00) obj2, (e) obj, this.c));
                return;
            case 2:
                rk5 rk5Var = (rk5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                bg2 bg2Var = (bg2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ep7.s1(rk5Var.a).Z3(updates, false);
                    cm.f3(new ei2(rk5Var, updates, j, (byte) 26));
                } else {
                    rk5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    cm.f3(new yf5(rk5Var, hashSet, bg2Var, str, (byte) 2));
                    return;
                }
                return;
            case 3:
                String str2 = LaunchActivity.G1;
                cm.f3(new xt0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                return;
            default:
                Activity activity = (Activity) obj5;
                f6c f6cVar = (f6c) obj4;
                byte[] bArr = (byte[]) obj3;
                zw1 zw1Var = (zw1) obj2;
                ug7 ug7Var = (ug7) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        cm.f3(new u17((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, activity, f6cVar, this.c, bArr, zw1Var, ug7Var, (byte) 4));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        cm.g3(new er9(zw1Var, activity, f6cVar, ug7Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        cm.g3(new xn1(zw1Var, i, ug7Var), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    cm.g3(new er9(zw1Var, activity, f6cVar, ug7Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public ut0(int i, nu0 nu0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, m00 m00Var, e eVar, long j) {
        this.b = i;
        this.d = nu0Var;
        this.e = tL_inputCheckPasswordSRP;
        this.f = twoStepVerificationActivity;
        this.g = m00Var;
        this.h = eVar;
        this.c = j;
    }

    public ut0(rk5 rk5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, bg2 bg2Var, String str) {
        this.d = rk5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = bg2Var;
        this.h = str;
    }

    public ut0(Activity activity, f6c f6cVar, long j, byte[] bArr, zw1 zw1Var, ug7 ug7Var, int i) {
        this.d = activity;
        this.f = f6cVar;
        this.c = j;
        this.e = bArr;
        this.g = zw1Var;
        this.h = ug7Var;
        this.b = i;
    }

    public ut0(LaunchActivity launchActivity, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = user;
        this.h = str3;
        this.c = j;
    }
}
