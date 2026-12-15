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
                ((fa7) obj).setVisibility(8);
                return;
            case 1:
                l58 l58Var = (l58) obj;
                l58Var.z0 = true;
                l58Var.s();
                return;
            case 2:
                ((zb7) ((ka7) obj).T).n.f();
                return;
            case 3:
                ((ic7) obj).a();
                return;
            case 4:
                bm.H3(((rd7) obj).l1);
                return;
            case 5:
                ((oo1) obj).run();
                return;
            case 6:
                sfb sfbVar = ((sj7) obj).E;
                if (sfbVar != null) {
                    sfbVar.p(3, true);
                    return;
                }
                return;
            case 7:
                ((ah2) obj).a(null);
                return;
            case 8:
                ((co7) obj).invalidateSelf();
                return;
            case 9:
                vkb vkbVar = (vkb) obj;
                if (vkbVar.J) {
                    vkbVar.J = false;
                    vkbVar.invalidate();
                    return;
                }
                return;
            case 10:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 11:
                ((jq7) obj).invalidateSelf();
                return;
            case 12:
                zr7 zr7Var = (zr7) obj;
                fd3 fd3Var = (fd3) zr7Var.a.get();
                if (fd3Var != null) {
                    int h = zr7Var.c.h();
                    gd3 gd3Var = fd3Var.a;
                    synchronized (gd3Var) {
                        int i2 = gd3Var.n;
                        if (i2 == 0 || gd3Var.e) {
                            if (i2 != h || gd3Var.o == null) {
                                gd3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (gd3Var.o == null) {
                                        Context context = gd3Var.a;
                                        String str = smc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = t2e.d(networkCountryIso);
                                                gd3Var.o = d;
                                            }
                                        }
                                        d = t2e.d(Locale.getDefault().getCountry());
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
                                    zwa zwaVar = gd3Var.f;
                                    zwaVar.a.clear();
                                    zwaVar.c = -1;
                                    zwaVar.d = 0;
                                    zwaVar.e = 0;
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
            case 13:
                bm.H3(((hs7) ((pd3) obj).b).F1);
                return;
            case 14:
                ((nt7) obj).requestLayout();
                return;
            case 15:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 16:
                ((lt7) obj).k.setVisibility(4);
                return;
            case 17:
                ((bm3) obj).jumpDrawablesToCurrentState();
                return;
            case 18:
                vt7 vt7Var = (vt7) obj;
                vt7Var.y = null;
                vt7Var.g0(true);
                return;
            case 19:
                ((au7) obj).a(Boolean.FALSE);
                return;
            case 20:
                ((id6) obj).setLoading(null);
                return;
            case 21:
                ((vu7) obj).c();
                return;
            case 22:
                ((tv0) obj).a("");
                return;
            case 23:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 24:
                ((NotificationsSettingsActivity) obj).B0();
                return;
            case 25:
                uv7.f(((gy7) obj).a).k(45, new Object[0]);
                return;
            case 26:
                ((ea2) obj).Y();
                return;
            case 27:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 28:
                ((b28) obj).run();
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = ((e28) obj).j1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
        }
    }
}
