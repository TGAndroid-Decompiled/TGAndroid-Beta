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
public final class ob7 implements Runnable {
    public final byte a;
    public final Object b;

    public ob7(Object obj, byte b) {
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
                pl.G3(((pb7) obj).l1);
                return;
            case 1:
                ((ho1) obj).run();
                return;
            case 2:
                adb adbVar = ((oh7) obj).E;
                if (adbVar != null) {
                    adbVar.p(3, true);
                    return;
                }
                return;
            case 3:
                ((jg2) obj).a(null);
                return;
            case 4:
                ((am7) obj).invalidateSelf();
                return;
            case 5:
                xhb xhbVar = (xhb) obj;
                if (xhbVar.J) {
                    xhbVar.J = false;
                    xhbVar.invalidate();
                    return;
                }
                return;
            case 6:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 7:
                ((ho7) obj).invalidateSelf();
                return;
            case 8:
                wp7 wp7Var = (wp7) obj;
                jc3 jc3Var = (jc3) wp7Var.a.get();
                if (jc3Var != null) {
                    int h = wp7Var.c.h();
                    kc3 kc3Var = jc3Var.a;
                    synchronized (kc3Var) {
                        int i2 = kc3Var.n;
                        if (i2 == 0 || kc3Var.e) {
                            if (i2 != h || kc3Var.o == null) {
                                kc3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (kc3Var.o == null) {
                                        Context context = kc3Var.a;
                                        String str = wjc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = wzd.d(networkCountryIso);
                                                kc3Var.o = d;
                                            }
                                        }
                                        d = wzd.d(Locale.getDefault().getCountry());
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
                                    mua muaVar = kc3Var.f;
                                    muaVar.a.clear();
                                    muaVar.c = -1;
                                    muaVar.d = 0;
                                    muaVar.e = 0;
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
            case 9:
                pl.G3(((eq7) ((or3) obj).a).F1);
                return;
            case 10:
                ((hr7) obj).k.setVisibility(8);
                return;
            case 11:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 12:
                ((el3) obj).jumpDrawablesToCurrentState();
                return;
            case 13:
                sr7 sr7Var = (sr7) obj;
                sr7Var.y = null;
                sr7Var.f0(true);
                return;
            case 14:
                ((xr7) obj).a(Boolean.FALSE);
                return;
            case 15:
                ((ya6) obj).setLoading(null);
                return;
            case 16:
                ((ts7) obj).c();
                return;
            case 17:
                ((jv0) obj).a("");
                return;
            case 18:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 19:
                ((NotificationsSettingsActivity) obj).A0();
                return;
            case 20:
                rt7.f(((ew7) obj).a).k(45, new Object[0]);
                return;
            case 21:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 22:
                ((sz7) obj).run();
                return;
            case 23:
                EditTextBoldCursor editTextBoldCursor = ((vz7) obj).j1;
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                return;
            case 24:
                b08 b08Var = (b08) obj;
                b08Var.a.g3.O(true);
                b08Var.a0(true);
                return;
            case 25:
                ((d18) obj).c();
                return;
            case 26:
                vp8 vp8Var = ((t38) obj).b.a;
                if (vp8Var != null) {
                    vp8Var.c0();
                    return;
                }
                return;
            case 27:
                u38 u38Var = ((t38) obj).b;
                if (u38Var.d == null) {
                    u38Var.L = null;
                    return;
                }
                int currentColor = u38Var.f.getCurrentColor();
                u38Var.l(u38Var.b, false, false);
                ey d2 = u38Var.d(u38Var.b, currentColor, new RectF(u38Var.h));
                u38Var.b();
                oja ojaVar = u38Var.d;
                RectF rectF = new RectF();
                u38Var.h = rectF;
                ojaVar.a(rectF);
                u38Var.p(u38Var.e(ojaVar, currentColor, new RectF(u38Var.h)), false);
                u38Var.p(d2, false);
                u38Var.e(ojaVar, currentColor, null);
                u38Var.d = null;
                u38Var.J = 0.0f;
                u38Var.L = null;
                return;
            case 28:
                ((PasscodeActivity) ((oj6) obj).n).v0();
                return;
            default:
                try {
                    ((g58) obj).d.N.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
