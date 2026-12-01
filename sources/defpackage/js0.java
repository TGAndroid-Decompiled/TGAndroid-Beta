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
public final class js0 implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public js0(int i, hd hdVar, Context context, long j, vsb vsbVar, nu0 nu0Var, p pVar) {
        this.b = i;
        this.d = hdVar;
        this.e = context;
        this.c = j;
        this.f = vsbVar;
        this.g = nu0Var;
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
                gl.d3(new ms0(tLObject, this.b, (hd) obj5, (Context) obj3, this.c, (vsb) obj4, (nu0) obj2, (p) obj));
                return;
            case 1:
                gl.d3(new ms0(this.b, tL_error, (ct0) obj5, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj4, (hz) obj2, (e) obj, this.c));
                return;
            case 2:
                jc5 jc5Var = (jc5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                yd2 yd2Var = (yd2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    fg7.s1(jc5Var.a).Y3(updates, false);
                    gl.d3(new xf2(jc5Var, updates, j, (byte) 24));
                } else {
                    jc5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    gl.d3(new e95(jc5Var, hashSet, yd2Var, str, (byte) 1));
                    return;
                }
                return;
            case 3:
                String str2 = LaunchActivity.C1;
                gl.d3(new ms0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                return;
            default:
                Activity activity = (Activity) obj5;
                vsb vsbVar = (vsb) obj4;
                byte[] bArr = (byte[]) obj3;
                ov1 ov1Var = (ov1) obj2;
                z77 z77Var = (z77) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        gl.d3(new ws6((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, activity, vsbVar, this.c, bArr, ov1Var, z77Var, (byte) 4));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        gl.e3(new uf9(ov1Var, activity, vsbVar, z77Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        gl.e3(new hm1(ov1Var, i, z77Var), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    gl.e3(new uf9(ov1Var, activity, vsbVar, z77Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public js0(int i, ct0 ct0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, hz hzVar, e eVar, long j) {
        this.b = i;
        this.d = ct0Var;
        this.e = tL_inputCheckPasswordSRP;
        this.f = twoStepVerificationActivity;
        this.g = hzVar;
        this.h = eVar;
        this.c = j;
    }

    public js0(jc5 jc5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, yd2 yd2Var, String str) {
        this.d = jc5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = yd2Var;
        this.h = str;
    }

    public js0(Activity activity, vsb vsbVar, long j, byte[] bArr, ov1 ov1Var, z77 z77Var, int i) {
        this.d = activity;
        this.f = vsbVar;
        this.c = j;
        this.e = bArr;
        this.g = ov1Var;
        this.h = z77Var;
        this.b = i;
    }

    public js0(LaunchActivity launchActivity, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = user;
        this.h = str3;
        this.c = j;
    }
}
