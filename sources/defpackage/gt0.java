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

    public gt0(int i, de deVar, Context context, long j, cyb cybVar, kv0 kv0Var, p pVar) {
        this.b = i;
        this.d = deVar;
        this.e = context;
        this.c = j;
        this.f = cybVar;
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
                bm.f3(new jt0(tLObject, this.b, (de) obj5, (Context) obj3, this.c, (cyb) obj4, (kv0) obj2, (p) obj));
                return;
            case 1:
                bm.f3(new jt0(this.b, tL_error, (zt0) obj5, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj4, (g00) obj2, (e) obj, this.c));
                return;
            case 2:
                xf5 xf5Var = (xf5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                ze2 ze2Var = (ze2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    oj7.s1(xf5Var.a).Z3(updates, false);
                    bm.f3(new bh2(xf5Var, updates, j, (byte) 24));
                } else {
                    xf5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    bm.f3(new kb5(xf5Var, hashSet, ze2Var, str, (byte) 2));
                    return;
                }
                return;
            case 3:
                String str2 = LaunchActivity.D1;
                bm.f3(new jt0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                return;
            default:
                Activity activity = (Activity) obj5;
                cyb cybVar = (cyb) obj4;
                byte[] bArr = (byte[]) obj3;
                gw1 gw1Var = (gw1) obj2;
                db7 db7Var = (db7) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        bm.f3(new bw6((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, activity, cybVar, this.c, bArr, gw1Var, db7Var, (byte) 4));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        bm.g3(new hk9(gw1Var, activity, cybVar, db7Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        bm.g3(new cn1(gw1Var, i, db7Var), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    bm.g3(new hk9(gw1Var, activity, cybVar, db7Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public gt0(int i, zt0 zt0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, g00 g00Var, e eVar, long j) {
        this.b = i;
        this.d = zt0Var;
        this.e = tL_inputCheckPasswordSRP;
        this.f = twoStepVerificationActivity;
        this.g = g00Var;
        this.h = eVar;
        this.c = j;
    }

    public gt0(xf5 xf5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, ze2 ze2Var, String str) {
        this.d = xf5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = ze2Var;
        this.h = str;
    }

    public gt0(Activity activity, cyb cybVar, long j, byte[] bArr, gw1 gw1Var, db7 db7Var, int i) {
        this.d = activity;
        this.f = cybVar;
        this.c = j;
        this.e = bArr;
        this.g = gw1Var;
        this.h = db7Var;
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
