package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.a;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
public final class nf7 implements Runnable {
    public final byte a;
    public final Object b;

    public nf7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int i;
        String d;
        TelephonyManager telephonyManager;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ho1) obj).run();
                return;
            case 1:
                kbb kbbVar = ((ch7) obj).E;
                if (kbbVar != null) {
                    kbbVar.p(3, true);
                    return;
                }
                return;
            case 2:
                ((jg2) obj).a(null);
                return;
            case 3:
                ((ol7) obj).invalidateSelf();
                return;
            case 4:
                jgb jgbVar = (jgb) obj;
                if (jgbVar.J) {
                    jgbVar.J = false;
                    jgbVar.invalidate();
                    return;
                }
                return;
            case 5:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 6:
                ((vn7) obj).invalidateSelf();
                return;
            case 7:
                kp7 kp7Var = (kp7) obj;
                jc3 jc3Var = (jc3) kp7Var.a.get();
                if (jc3Var != null) {
                    int h = kp7Var.c.h();
                    kc3 kc3Var = jc3Var.a;
                    synchronized (kc3Var) {
                        int i2 = kc3Var.n;
                        if (i2 == 0 || kc3Var.e) {
                            if (i2 != h || kc3Var.o == null) {
                                kc3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (kc3Var.o == null) {
                                        Context context = kc3Var.a;
                                        String str = gic.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = gyd.d(networkCountryIso);
                                                kc3Var.o = d;
                                            }
                                        }
                                        d = gyd.d(Locale.getDefault().getCountry());
                                        kc3Var.o = d;
                                    }
                                    kc3Var.l = kc3Var.c(h);
                                    kc3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (kc3Var.g > 0) {
                                        i = (int) (elapsedRealtime - kc3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    kc3Var.e(kc3Var.i, i, kc3Var.l);
                                    kc3Var.h = elapsedRealtime;
                                    kc3Var.i = 0L;
                                    kc3Var.k = 0L;
                                    kc3Var.j = 0L;
                                    zsa zsaVar = kc3Var.f;
                                    zsaVar.a.clear();
                                    zsaVar.c = -1;
                                    zsaVar.d = 0;
                                    zsaVar.e = 0;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 8:
                ol.F3(((tp7) ((nz3) obj).b).F1);
                return;
            case 9:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 10:
                ((tq7) obj).k.setVisibility(8);
                return;
            case 11:
                ((el3) obj).jumpDrawablesToCurrentState();
                return;
            case 12:
                ((br7) obj).a(Boolean.FALSE);
                return;
            case 13:
                ((ma6) obj).setLoading(null);
                return;
            case 14:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 15:
                ((NotificationsSettingsActivity) obj).A0();
                return;
            case 16:
                ds7.f(((tu7) obj).a).k(43, new Object[0]);
                return;
            case 17:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 18:
                ((iy7) obj).run();
                return;
            case 19:
                EditTextBoldCursor editTextBoldCursor = ((my7) obj).j1;
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                return;
            case 20:
                sy7 sy7Var = (sy7) obj;
                sy7Var.a.g3.O(true);
                sy7Var.a0(true);
                return;
            case 21:
                ((vz7) obj).c();
                return;
            case 22:
                xt8 xt8Var = ((k28) obj).b.a;
                if (xt8Var != null) {
                    xt8Var.Z();
                    return;
                }
                return;
            case 23:
                l28 l28Var = ((k28) obj).b;
                if (l28Var.d == null) {
                    l28Var.L = null;
                    return;
                }
                int currentColor = l28Var.f.getCurrentColor();
                l28Var.l(l28Var.b, false, false);
                dy d2 = l28Var.d(l28Var.b, currentColor, new RectF(l28Var.h));
                l28Var.b();
                gia giaVar = l28Var.d;
                RectF rectF = new RectF();
                l28Var.h = rectF;
                giaVar.a(rectF);
                l28Var.p(l28Var.e(giaVar, currentColor, new RectF(l28Var.h)), false);
                l28Var.p(d2, false);
                l28Var.e(giaVar, currentColor, null);
                l28Var.d = null;
                l28Var.J = 0.0f;
                l28Var.L = null;
                return;
            case 24:
                ((PasscodeActivity) ((cj6) obj).n).v0();
                return;
            case 25:
                try {
                    ((w38) obj).d.N.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 26:
                ((PasskeysActivity) obj).a0();
                return;
            case 27:
                ((k58) obj).a.finishFragment();
                return;
            case 28:
                qj.u0(((p58) obj).e.getParentActivity(), of6.M0(2131743461, null), true);
                return;
            default:
                double currentTimeMillis = System.currentTimeMillis();
                w58 w58Var = (w58) ((yy3) obj).b;
                double d3 = currentTimeMillis - w58Var.H;
                w58Var.H = currentTimeMillis;
                int i3 = (int) (w58Var.F - d3);
                w58Var.F = i3;
                if (i3 <= 1000) {
                    w58Var.r.setVisibility(0);
                    w58Var.n.setVisibility(8);
                    w58Var.q();
                    return;
                }
                return;
        }
    }
}
