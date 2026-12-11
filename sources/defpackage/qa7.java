package defpackage;

import android.content.Context;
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
public final class qa7 implements Runnable {
    public final byte a;
    public final Object b;

    public qa7(Object obj, byte b) {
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
                ((ya7) ((j97) obj).T).n.f();
                return;
            case 1:
                ((hb7) obj).a();
                return;
            case 2:
                am.H3(((oc7) obj).l1);
                return;
            case 3:
                ((po1) obj).run();
                return;
            case 4:
                aeb aebVar = ((pi7) obj).E;
                if (aebVar != null) {
                    aebVar.p(3, true);
                    return;
                }
                return;
            case 5:
                ((rg2) obj).a(null);
                return;
            case 6:
                ((zm7) obj).invalidateSelf();
                return;
            case 7:
                xib xibVar = (xib) obj;
                if (xibVar.J) {
                    xibVar.J = false;
                    xibVar.invalidate();
                    return;
                }
                return;
            case 8:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 9:
                ((hp7) obj).invalidateSelf();
                return;
            case 10:
                xq7 xq7Var = (xq7) obj;
                rc3 rc3Var = (rc3) xq7Var.a.get();
                if (rc3Var != null) {
                    int h = xq7Var.c.h();
                    sc3 sc3Var = rc3Var.a;
                    synchronized (sc3Var) {
                        int i2 = sc3Var.n;
                        if (i2 == 0 || sc3Var.e) {
                            if (i2 != h || sc3Var.o == null) {
                                sc3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (sc3Var.o == null) {
                                        Context context = sc3Var.a;
                                        String str = nkc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = m0e.d(networkCountryIso);
                                                sc3Var.o = d;
                                            }
                                        }
                                        d = m0e.d(Locale.getDefault().getCountry());
                                        sc3Var.o = d;
                                    }
                                    sc3Var.l = sc3Var.c(h);
                                    sc3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (sc3Var.g > 0) {
                                        i = (int) (elapsedRealtime - sc3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    sc3Var.e(sc3Var.i, i, sc3Var.l);
                                    sc3Var.h = elapsedRealtime;
                                    sc3Var.i = 0L;
                                    sc3Var.k = 0L;
                                    sc3Var.j = 0L;
                                    lva lvaVar = sc3Var.f;
                                    lvaVar.a.clear();
                                    lvaVar.c = -1;
                                    lvaVar.d = 0;
                                    lvaVar.e = 0;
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
            case 11:
                am.H3(((fr7) ((w64) obj).b).F1);
                return;
            case 12:
                ((ks7) obj).requestLayout();
                return;
            case 13:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 14:
                ((is7) obj).k.setVisibility(4);
                return;
            case 15:
                ((nl3) obj).jumpDrawablesToCurrentState();
                return;
            case 16:
                ss7 ss7Var = (ss7) obj;
                ss7Var.y = null;
                ss7Var.g0(true);
                return;
            case 17:
                ((xs7) obj).a(Boolean.FALSE);
                return;
            case 18:
                ((hc6) obj).setLoading(null);
                return;
            case 19:
                ((tt7) obj).c();
                return;
            case 20:
                ((tv0) obj).a("");
                return;
            case 21:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 22:
                ((NotificationsSettingsActivity) obj).B0();
                return;
            case 23:
                ru7.f(((dx7) obj).a).k(45, new Object[0]);
                return;
            case 24:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 25:
                ((t08) obj).run();
                return;
            case 26:
                EditTextBoldCursor editTextBoldCursor = ((w08) obj).j1;
                editTextBoldCursor.requestFocus();
                am.H3(editTextBoldCursor);
                return;
            case 27:
                c18 c18Var = (c18) obj;
                c18Var.a.h3.O(true);
                c18Var.b0(true);
                return;
            case 28:
                ((e28) obj).c();
                return;
            default:
                q79 q79Var = ((v48) obj).b.a;
                if (q79Var != null) {
                    q79Var.V();
                    return;
                }
                return;
        }
    }
}
