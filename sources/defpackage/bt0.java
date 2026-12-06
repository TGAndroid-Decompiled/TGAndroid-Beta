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
public final class bt0 implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public bt0(int i, wd wdVar, Context context, long j, nvb nvbVar, fv0 fv0Var, p pVar) {
        this.b = i;
        this.d = wdVar;
        this.e = context;
        this.c = j;
        this.f = nvbVar;
        this.g = fv0Var;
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
                ul.e3(new et0(tLObject, this.b, (wd) obj5, (Context) obj3, this.c, (nvb) obj4, (fv0) obj2, (p) obj));
                return;
            case 1:
                ul.e3(new et0(this.b, tL_error, (ut0) obj5, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj4, (a00) obj2, (e) obj, this.c));
                return;
            case 2:
                td5 td5Var = (td5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                qe2 qe2Var = (qe2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    qh7.s1(td5Var.a).Z3(updates, false);
                    ul.e3(new pg2(td5Var, updates, j, (byte) 24));
                } else {
                    td5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    ul.e3(new oa5(td5Var, hashSet, qe2Var, str, (byte) 1));
                    return;
                }
                return;
            case 3:
                String str2 = LaunchActivity.C1;
                ul.e3(new et0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                return;
            default:
                Activity activity = (Activity) obj5;
                nvb nvbVar = (nvb) obj4;
                byte[] bArr = (byte[]) obj3;
                gw1 gw1Var = (gw1) obj2;
                k97 k97Var = (k97) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        ul.e3(new hu6((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, activity, nvbVar, this.c, bArr, gw1Var, k97Var, (byte) 4));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        ul.f3(new ei9(gw1Var, activity, nvbVar, k97Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        ul.f3(new bn1(gw1Var, i, k97Var), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    ul.f3(new ei9(gw1Var, activity, nvbVar, k97Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public bt0(int i, ut0 ut0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, a00 a00Var, e eVar, long j) {
        this.b = i;
        this.d = ut0Var;
        this.e = tL_inputCheckPasswordSRP;
        this.f = twoStepVerificationActivity;
        this.g = a00Var;
        this.h = eVar;
        this.c = j;
    }

    public bt0(td5 td5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, qe2 qe2Var, String str) {
        this.d = td5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = qe2Var;
        this.h = str;
    }

    public bt0(Activity activity, nvb nvbVar, long j, byte[] bArr, gw1 gw1Var, k97 k97Var, int i) {
        this.d = activity;
        this.f = nvbVar;
        this.c = j;
        this.e = bArr;
        this.g = gw1Var;
        this.h = k97Var;
        this.b = i;
    }

    public bt0(LaunchActivity launchActivity, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = user;
        this.h = str3;
        this.c = j;
    }
}
