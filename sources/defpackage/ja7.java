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
public final class ja7 implements Runnable {
    public final byte a;
    public final Object b;

    public ja7(Object obj, byte b) {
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
                gl.F3(((ka7) obj).l1);
                return;
            case 1:
                ((un1) obj).run();
                return;
            case 2:
                oab oabVar = ((jg7) obj).E;
                if (oabVar != null) {
                    oabVar.p(3, true);
                    return;
                }
                return;
            case 3:
                ((wf2) obj).a(null);
                return;
            case 4:
                ((yk7) obj).invalidateSelf();
                return;
            case 5:
                nfb nfbVar = (nfb) obj;
                if (nfbVar.J) {
                    nfbVar.J = false;
                    nfbVar.invalidate();
                    return;
                }
                return;
            case 6:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 7:
                ((fn7) obj).invalidateSelf();
                return;
            case 8:
                uo7 uo7Var = (uo7) obj;
                qb3 qb3Var = (qb3) uo7Var.a.get();
                if (qb3Var != null) {
                    int h = uo7Var.c.h();
                    rb3 rb3Var = qb3Var.a;
                    synchronized (rb3Var) {
                        int i2 = rb3Var.n;
                        if (i2 == 0 || rb3Var.e) {
                            if (i2 != h || rb3Var.o == null) {
                                rb3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (rb3Var.o == null) {
                                        Context context = rb3Var.a;
                                        String str = ghc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = dxd.d(networkCountryIso);
                                                rb3Var.o = d;
                                            }
                                        }
                                        d = dxd.d(Locale.getDefault().getCountry());
                                        rb3Var.o = d;
                                    }
                                    rb3Var.l = rb3Var.c(h);
                                    rb3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (rb3Var.g > 0) {
                                        i = (int) (elapsedRealtime - rb3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    rb3Var.e(rb3Var.i, i, rb3Var.l);
                                    rb3Var.h = elapsedRealtime;
                                    rb3Var.i = 0L;
                                    rb3Var.k = 0L;
                                    rb3Var.j = 0L;
                                    dsa dsaVar = rb3Var.f;
                                    dsaVar.a.clear();
                                    dsaVar.c = -1;
                                    dsaVar.d = 0;
                                    dsaVar.e = 0;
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
                gl.F3(((dp7) ((sq3) obj).a).F1);
                return;
            case 10:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 11:
                ((lk3) obj).jumpDrawablesToCurrentState();
                return;
            case 12:
                ((iq7) obj).a(Boolean.FALSE);
                return;
            case 13:
                ((t96) obj).setLoading(null);
                return;
            case 14:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 15:
                ((NotificationsSettingsActivity) obj).z0();
                return;
            case 16:
                kr7.f(((au7) obj).a).k(43, new Object[0]);
                return;
            case 17:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 18:
                ((px7) obj).run();
                return;
            case 19:
                EditTextBoldCursor editTextBoldCursor = ((tx7) obj).j1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            case 20:
                zx7 zx7Var = (zx7) obj;
                zx7Var.a.g3.O(true);
                zx7Var.Z(true);
                return;
            case 21:
                ((cz7) obj).c();
                return;
            case 22:
                fc9 fc9Var = ((r18) obj).b.a;
                if (fc9Var != null) {
                    fc9Var.f0();
                    return;
                }
                return;
            case 23:
                s18 s18Var = ((r18) obj).b;
                if (s18Var.d == null) {
                    s18Var.L = null;
                    return;
                }
                int currentColor = s18Var.f.getCurrentColor();
                s18Var.l(s18Var.b, false, false);
                px d2 = s18Var.d(s18Var.b, currentColor, new RectF(s18Var.h));
                s18Var.b();
                nha nhaVar = s18Var.d;
                RectF rectF = new RectF();
                s18Var.h = rectF;
                nhaVar.a(rectF);
                s18Var.p(s18Var.e(nhaVar, currentColor, new RectF(s18Var.h)), false);
                s18Var.p(d2, false);
                s18Var.e(nhaVar, currentColor, null);
                s18Var.d = null;
                s18Var.J = 0.0f;
                s18Var.L = null;
                return;
            case 24:
                ((PasscodeActivity) ((ii6) obj).n).u0();
                return;
            case 25:
                try {
                    ((e38) obj).d.N.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 26:
                ((PasskeysActivity) obj).Z();
                return;
            case 27:
                ((r48) obj).a.finishFragment();
                return;
            case 28:
                ij.u0(((w48) obj).e.getParentActivity(), ue6.M0(2131743467, null), true);
                return;
            default:
                double currentTimeMillis = System.currentTimeMillis();
                d58 d58Var = (d58) ((ey3) obj).b;
                double d3 = currentTimeMillis - d58Var.H;
                d58Var.H = currentTimeMillis;
                int i3 = (int) (d58Var.F - d3);
                d58Var.F = i3;
                if (i3 <= 1000) {
                    d58Var.r.setVisibility(0);
                    d58Var.n.setVisibility(8);
                    d58Var.q();
                    return;
                }
                return;
        }
    }
}
