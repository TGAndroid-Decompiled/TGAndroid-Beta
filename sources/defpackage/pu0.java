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
public final class pu0 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public pu0(int i, df dfVar, Context context, long j, krd krdVar, sw0 sw0Var, o oVar) {
        this.b = i;
        this.d = dfVar;
        this.e = context;
        this.c = j;
        this.f = krdVar;
        this.g = sw0Var;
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
                an.h3(new ru0(tLObject, this.b, (df) obj5, (Context) obj3, this.c, (krd) obj4, (sw0) obj2, (o) obj));
                return;
            case 1:
                an.h3(new ru0(this.b, tL_error, (iv0) obj5, (d4c) obj3, (TwoStepVerificationActivity) obj4, (k10) obj2, (e) obj, this.c));
                return;
            case 2:
                pl5 pl5Var = (pl5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                wg2 wg2Var = (wg2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kq7.w1(pl5Var.a).f4(updates, false);
                    an.h3(new zi2(pl5Var, updates, j, (byte) 26));
                } else {
                    pl5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    an.h3(new oi5(pl5Var, hashSet, wg2Var, str, (byte) 0));
                    return;
                }
                return;
            case 3:
                String str2 = LaunchActivity.I1;
                an.h3(new ru0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                return;
            default:
                Activity activity = (Activity) obj5;
                krd krdVar = (krd) obj4;
                byte[] bArr = (byte[]) obj3;
                rx1 rx1Var = (rx1) obj2;
                vh7 vh7Var = (vh7) obj;
                if (tLObject != null) {
                    if (tLObject instanceof tic) {
                        an.h3(new w27((tic) tLObject, activity, krdVar, this.c, bArr, rx1Var, vh7Var, (byte) 4));
                        return;
                    } else if (tLObject instanceof uic) {
                        an.i3(new qs9(rx1Var, activity, krdVar, vh7Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof sic) {
                        an.i3(new po1(rx1Var, i, vh7Var), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    an.i3(new qs9(rx1Var, activity, krdVar, vh7Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public pu0(int i, iv0 iv0Var, d4c d4cVar, TwoStepVerificationActivity twoStepVerificationActivity, k10 k10Var, e eVar, long j) {
        this.b = i;
        this.d = iv0Var;
        this.e = d4cVar;
        this.f = twoStepVerificationActivity;
        this.g = k10Var;
        this.h = eVar;
        this.c = j;
    }

    public pu0(pl5 pl5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, wg2 wg2Var, String str) {
        this.d = pl5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = wg2Var;
        this.h = str;
    }

    public pu0(Activity activity, krd krdVar, long j, byte[] bArr, rx1 rx1Var, vh7 vh7Var, int i) {
        this.d = activity;
        this.f = krdVar;
        this.c = j;
        this.e = bArr;
        this.g = rx1Var;
        this.h = vh7Var;
        this.b = i;
    }

    public pu0(LaunchActivity launchActivity, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = user;
        this.h = str3;
        this.c = j;
    }
}
