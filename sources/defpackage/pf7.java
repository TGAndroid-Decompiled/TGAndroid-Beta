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
public final class pf7 implements Runnable {
    public final byte a;
    public final Object b;

    public pf7(Object obj, byte b) {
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
                ((no1) obj).run();
                return;
            case 1:
                lbb lbbVar = ((eh7) obj).E;
                if (lbbVar != null) {
                    lbbVar.p(3, true);
                    return;
                }
                return;
            case 2:
                ((kg2) obj).a(null);
                return;
            case 3:
                ((pl7) obj).invalidateSelf();
                return;
            case 4:
                kgb kgbVar = (kgb) obj;
                if (kgbVar.J) {
                    kgbVar.J = false;
                    kgbVar.invalidate();
                    return;
                }
                return;
            case 5:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 6:
                ((wn7) obj).invalidateSelf();
                return;
            case 7:
                lp7 lp7Var = (lp7) obj;
                kc3 kc3Var = (kc3) lp7Var.a.get();
                if (kc3Var != null) {
                    int h = lp7Var.c.h();
                    lc3 lc3Var = kc3Var.a;
                    synchronized (lc3Var) {
                        int i2 = lc3Var.n;
                        if (i2 == 0 || lc3Var.e) {
                            if (i2 != h || lc3Var.o == null) {
                                lc3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (lc3Var.o == null) {
                                        Context context = lc3Var.a;
                                        String str = hic.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = gyd.d(networkCountryIso);
                                                lc3Var.o = d;
                                            }
                                        }
                                        d = gyd.d(Locale.getDefault().getCountry());
                                        lc3Var.o = d;
                                    }
                                    lc3Var.l = lc3Var.c(h);
                                    lc3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (lc3Var.g > 0) {
                                        i = (int) (elapsedRealtime - lc3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    lc3Var.e(lc3Var.i, i, lc3Var.l);
                                    lc3Var.h = elapsedRealtime;
                                    lc3Var.i = 0L;
                                    lc3Var.k = 0L;
                                    lc3Var.j = 0L;
                                    ata ataVar = lc3Var.f;
                                    ataVar.a.clear();
                                    ataVar.c = -1;
                                    ataVar.d = 0;
                                    ataVar.e = 0;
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
                pl.G3(((up7) ((oz3) obj).b).F1);
                return;
            case 9:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 10:
                ((uq7) obj).k.setVisibility(8);
                return;
            case 11:
                ((fl3) obj).jumpDrawablesToCurrentState();
                return;
            case 12:
                ((cr7) obj).a(Boolean.FALSE);
                return;
            case 13:
                ((oa6) obj).setLoading(null);
                return;
            case 14:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 15:
                ((NotificationsSettingsActivity) obj).A0();
                return;
            case 16:
                es7.f(((uu7) obj).a).k(43, new Object[0]);
                return;
            case 17:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 18:
                ((jy7) obj).run();
                return;
            case 19:
                EditTextBoldCursor editTextBoldCursor = ((ny7) obj).j1;
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                return;
            case 20:
                ty7 ty7Var = (ty7) obj;
                ty7Var.a.g3.O(true);
                ty7Var.a0(true);
                return;
            case 21:
                ((wz7) obj).c();
                return;
            case 22:
                yt8 yt8Var = ((l28) obj).b.a;
                if (yt8Var != null) {
                    yt8Var.Z();
                    return;
                }
                return;
            case 23:
                m28 m28Var = ((l28) obj).b;
                if (m28Var.d == null) {
                    m28Var.L = null;
                    return;
                }
                int currentColor = m28Var.f.getCurrentColor();
                m28Var.l(m28Var.b, false, false);
                ey d2 = m28Var.d(m28Var.b, currentColor, new RectF(m28Var.h));
                m28Var.b();
                hia hiaVar = m28Var.d;
                RectF rectF = new RectF();
                m28Var.h = rectF;
                hiaVar.a(rectF);
                m28Var.p(m28Var.e(hiaVar, currentColor, new RectF(m28Var.h)), false);
                m28Var.p(d2, false);
                m28Var.e(hiaVar, currentColor, null);
                m28Var.d = null;
                m28Var.J = 0.0f;
                m28Var.L = null;
                return;
            case 24:
                ((PasscodeActivity) ((ej6) obj).n).v0();
                return;
            case 25:
                try {
                    ((x38) obj).d.N.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 26:
                ((PasskeysActivity) obj).a0();
                return;
            case 27:
                ((l58) obj).a.finishFragment();
                return;
            case 28:
                rj.u0(((q58) obj).e.getParentActivity(), qf6.M0(2131743458, null), true);
                return;
            default:
                double currentTimeMillis = System.currentTimeMillis();
                x58 x58Var = (x58) ((zy3) obj).b;
                double d3 = currentTimeMillis - x58Var.H;
                x58Var.H = currentTimeMillis;
                int i3 = (int) (x58Var.F - d3);
                x58Var.F = i3;
                if (i3 <= 1000) {
                    x58Var.r.setVisibility(0);
                    x58Var.n.setVisibility(8);
                    x58Var.q();
                    return;
                }
                return;
        }
    }
}
