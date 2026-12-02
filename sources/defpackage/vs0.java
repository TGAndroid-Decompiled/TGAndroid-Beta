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
public final class vs0 implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public vs0(int i, pd pdVar, Context context, long j, stb stbVar, zu0 zu0Var, p pVar) {
        this.b = i;
        this.d = pdVar;
        this.e = context;
        this.c = j;
        this.f = stbVar;
        this.g = zu0Var;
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
                ol.d3(new ys0(tLObject, this.b, (pd) obj5, (Context) obj3, this.c, (stb) obj4, (zu0) obj2, (p) obj));
                return;
            case 1:
                ol.d3(new ys0(this.b, tL_error, (ot0) obj5, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj4, (uz) obj2, (e) obj, this.c));
                return;
            case 2:
                ed5 ed5Var = (ed5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                le2 le2Var = (le2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    zg7.s1(ed5Var.a).X3(updates, false);
                    ol.d3(new kg2(ed5Var, updates, j, (byte) 24));
                } else {
                    ed5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    ol.d3(new z95(ed5Var, hashSet, le2Var, str, (byte) 1));
                    return;
                }
                return;
            case 3:
                String str2 = LaunchActivity.C1;
                ol.d3(new ys0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                return;
            default:
                Activity activity = (Activity) obj5;
                stb stbVar = (stb) obj4;
                byte[] bArr = (byte[]) obj3;
                bw1 bw1Var = (bw1) obj2;
                t87 t87Var = (t87) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        ol.d3(new qt6((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, activity, stbVar, this.c, bArr, bw1Var, t87Var, (byte) 4));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        ol.e3(new og9(bw1Var, activity, stbVar, t87Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        ol.e3(new um1(bw1Var, i, t87Var), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    ol.e3(new og9(bw1Var, activity, stbVar, t87Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public vs0(int i, ot0 ot0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, uz uzVar, e eVar, long j) {
        this.b = i;
        this.d = ot0Var;
        this.e = tL_inputCheckPasswordSRP;
        this.f = twoStepVerificationActivity;
        this.g = uzVar;
        this.h = eVar;
        this.c = j;
    }

    public vs0(ed5 ed5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, le2 le2Var, String str) {
        this.d = ed5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = le2Var;
        this.h = str;
    }

    public vs0(Activity activity, stb stbVar, long j, byte[] bArr, bw1 bw1Var, t87 t87Var, int i) {
        this.d = activity;
        this.f = stbVar;
        this.c = j;
        this.e = bArr;
        this.g = bw1Var;
        this.h = t87Var;
        this.b = i;
    }

    public vs0(LaunchActivity launchActivity, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = user;
        this.h = str3;
        this.c = j;
    }
}
