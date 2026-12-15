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
public final class da7 implements Runnable {
    public final byte a;
    public final Object b;

    public da7(Object obj, byte b) {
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
                j58 j58Var = (j58) obj;
                j58Var.z0 = true;
                j58Var.s();
                return;
            case 1:
                ((xb7) ((ia7) obj).T).n.f();
                return;
            case 2:
                ((gc7) obj).a();
                return;
            case 3:
                bm.H3(((pd7) obj).l1);
                return;
            case 4:
                ((oo1) obj).run();
                return;
            case 5:
                qfb qfbVar = ((qj7) obj).E;
                if (qfbVar != null) {
                    qfbVar.p(3, true);
                    return;
                }
                return;
            case 6:
                ((ah2) obj).a(null);
                return;
            case 7:
                ((ao7) obj).invalidateSelf();
                return;
            case 8:
                tkb tkbVar = (tkb) obj;
                if (tkbVar.J) {
                    tkbVar.J = false;
                    tkbVar.invalidate();
                    return;
                }
                return;
            case 9:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 10:
                ((hq7) obj).invalidateSelf();
                return;
            case 11:
                xr7 xr7Var = (xr7) obj;
                fd3 fd3Var = (fd3) xr7Var.a.get();
                if (fd3Var != null) {
                    int h = xr7Var.c.h();
                    gd3 gd3Var = fd3Var.a;
                    synchronized (gd3Var) {
                        int i2 = gd3Var.n;
                        if (i2 == 0 || gd3Var.e) {
                            if (i2 != h || gd3Var.o == null) {
                                gd3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (gd3Var.o == null) {
                                        Context context = gd3Var.a;
                                        String str = pmc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = r2e.d(networkCountryIso);
                                                gd3Var.o = d;
                                            }
                                        }
                                        d = r2e.d(Locale.getDefault().getCountry());
                                        gd3Var.o = d;
                                    }
                                    gd3Var.l = gd3Var.c(h);
                                    gd3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (gd3Var.g > 0) {
                                        i = (int) (elapsedRealtime - gd3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    gd3Var.e(gd3Var.i, i, gd3Var.l);
                                    gd3Var.h = elapsedRealtime;
                                    gd3Var.i = 0L;
                                    gd3Var.k = 0L;
                                    gd3Var.j = 0L;
                                    xwa xwaVar = gd3Var.f;
                                    xwaVar.a.clear();
                                    xwaVar.c = -1;
                                    xwaVar.d = 0;
                                    xwaVar.e = 0;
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
            case 12:
                bm.H3(((fs7) ((pd3) obj).b).F1);
                return;
            case 13:
                ((lt7) obj).requestLayout();
                return;
            case 14:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 15:
                ((jt7) obj).k.setVisibility(4);
                return;
            case 16:
                ((bm3) obj).jumpDrawablesToCurrentState();
                return;
            case 17:
                tt7 tt7Var = (tt7) obj;
                tt7Var.y = null;
                tt7Var.g0(true);
                return;
            case 18:
                ((yt7) obj).a(Boolean.FALSE);
                return;
            case 19:
                ((gd6) obj).setLoading(null);
                return;
            case 20:
                ((tu7) obj).c();
                return;
            case 21:
                ((tv0) obj).a("");
                return;
            case 22:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 23:
                ((NotificationsSettingsActivity) obj).B0();
                return;
            case 24:
                sv7.f(((ey7) obj).a).k(45, new Object[0]);
                return;
            case 25:
                ((ea2) obj).Y();
                return;
            case 26:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 27:
                ((z18) obj).run();
                return;
            case 28:
                EditTextBoldCursor editTextBoldCursor = ((c28) obj).j1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            default:
                j28 j28Var = (j28) obj;
                j28Var.a.h3.O(true);
                j28Var.b0(true);
                return;
        }
    }
}
