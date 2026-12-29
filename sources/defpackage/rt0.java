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
public final class rt0 implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public rt0(int i, ze zeVar, Context context, long j, ule uleVar, sv0 sv0Var, p pVar) {
        this.b = i;
        this.d = zeVar;
        this.e = context;
        this.c = j;
        this.f = uleVar;
        this.g = sv0Var;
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
                nm.h3(new tt0(tLObject, this.b, (ze) obj5, (Context) obj3, this.c, (ule) obj4, (sv0) obj2, (p) obj));
                return;
            case 1:
                nm.h3(new tt0(this.b, tL_error, (iu0) obj5, (p5c) obj3, (TwoStepVerificationActivity) obj4, (v00) obj2, (e) obj, this.c));
                return;
            case 2:
                og5 og5Var = (og5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                oe2 oe2Var = (oe2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof y1d;
                long j = this.c;
                if (z) {
                    y1d y1dVar = (y1d) tLObject;
                    mk7.w1(og5Var.a).d4(y1dVar, false);
                    nm.h3(new og2(og5Var, y1dVar, j, (byte) 26));
                } else {
                    og5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    nm.h3(new me5(og5Var, hashSet, oe2Var, str, (byte) 0));
                    return;
                }
                return;
            case 3:
                String str2 = LaunchActivity.I1;
                nm.h3(new tt0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (k2d) obj2, (String) obj, this.c));
                return;
            default:
                Activity activity = (Activity) obj5;
                ule uleVar = (ule) obj4;
                byte[] bArr = (byte[]) obj3;
                yv1 yv1Var = (yv1) obj2;
                dc7 dc7Var = (dc7) obj;
                if (tLObject != null) {
                    if (tLObject instanceof l9d) {
                        nm.h3(new gx6((l9d) tLObject, activity, uleVar, this.c, bArr, yv1Var, dc7Var, (byte) 4));
                        return;
                    } else if (tLObject instanceof m9d) {
                        nm.i3(new el9(yv1Var, activity, uleVar, dc7Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof k9d) {
                        nm.i3(new fn1(yv1Var, i, dc7Var), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    nm.i3(new el9(yv1Var, activity, uleVar, dc7Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public rt0(int i, iu0 iu0Var, p5c p5cVar, TwoStepVerificationActivity twoStepVerificationActivity, v00 v00Var, e eVar, long j) {
        this.b = i;
        this.d = iu0Var;
        this.e = p5cVar;
        this.f = twoStepVerificationActivity;
        this.g = v00Var;
        this.h = eVar;
        this.c = j;
    }

    public rt0(og5 og5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, oe2 oe2Var, String str) {
        this.d = og5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = oe2Var;
        this.h = str;
    }

    public rt0(Activity activity, ule uleVar, long j, byte[] bArr, yv1 yv1Var, dc7 dc7Var, int i) {
        this.d = activity;
        this.f = uleVar;
        this.c = j;
        this.e = bArr;
        this.g = yv1Var;
        this.h = dc7Var;
        this.b = i;
    }

    public rt0(LaunchActivity launchActivity, int i, String str, String str2, k2d k2dVar, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = k2dVar;
        this.h = str3;
        this.c = j;
    }
}
