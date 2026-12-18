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
import org.telegram.ui.NotificationsSettingsActivity;
public final class vf7 implements Runnable {
    public final byte a;
    public final Object b;

    public vf7(Object obj, byte b) {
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
                zb8 zb8Var = (zb8) obj;
                zb8Var.C0 = true;
                zb8Var.s();
                return;
            case 1:
                ((ph7) ((ag7) obj).T).n.f();
                return;
            case 2:
                ((xh7) obj).a();
                return;
            case 3:
                cm.H3(((hj7) obj).o1);
                return;
            case 4:
                ((jp1) obj).run();
                return;
            case 5:
                jnb jnbVar = ((ip7) obj).H;
                if (jnbVar != null) {
                    jnbVar.p(3, true);
                    return;
                }
                return;
            case 6:
                ((di2) obj).a(null);
                return;
            case 7:
                ((tt7) obj).invalidateSelf();
                return;
            case 8:
                try {
                    ((uv7) obj).c.A(c0e.p());
                    return;
                } catch (Exception e) {
                    v0e.e("MultiInputVG", "Error releasing GlObjectsProvider", e);
                    return;
                }
            case 9:
                uv7 uv7Var = (uv7) ((hn4) obj).b;
                uv7Var.d.a(uv7Var.s);
                return;
            case 10:
                nsb nsbVar = (nsb) obj;
                if (nsbVar.M) {
                    nsbVar.M = false;
                    nsbVar.invalidate();
                    return;
                }
                return;
            case 11:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 12:
                ((iw7) obj).invalidateSelf();
                return;
            case 13:
                cy7 cy7Var = (cy7) obj;
                ue3 ue3Var = (ue3) cy7Var.a.get();
                if (ue3Var != null) {
                    int h = cy7Var.c.h();
                    ve3 ve3Var = ue3Var.a;
                    synchronized (ve3Var) {
                        int i2 = ve3Var.n;
                        if (i2 == 0 || ve3Var.e) {
                            if (i2 != h || ve3Var.o == null) {
                                ve3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (ve3Var.o == null) {
                                        Context context = ve3Var.a;
                                        String str = ovc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = vde.d(networkCountryIso);
                                                ve3Var.o = d;
                                            }
                                        }
                                        d = vde.d(Locale.getDefault().getCountry());
                                        ve3Var.o = d;
                                    }
                                    ve3Var.l = ve3Var.c(h);
                                    ve3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (ve3Var.g > 0) {
                                        i = (int) (elapsedRealtime - ve3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    ve3Var.e(ve3Var.i, i, ve3Var.l);
                                    ve3Var.h = elapsedRealtime;
                                    ve3Var.i = 0L;
                                    ve3Var.k = 0L;
                                    ve3Var.j = 0L;
                                    v4b v4bVar = ve3Var.f;
                                    v4bVar.a.clear();
                                    v4bVar.c = -1;
                                    v4bVar.d = 0;
                                    v4bVar.e = 0;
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
            case 14:
                cm.H3(((jy7) ((hn4) obj).b).I1);
                return;
            case 15:
                ((nz7) obj).requestLayout();
                return;
            case 16:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 17:
                ((lz7) obj).k.setVisibility(4);
                return;
            case 18:
                ((oo3) obj).jumpDrawablesToCurrentState();
                return;
            case 19:
                vz7 vz7Var = (vz7) obj;
                vz7Var.y = null;
                vz7Var.m0(true);
                return;
            case 20:
                ((a08) obj).a(Boolean.FALSE);
                return;
            case 21:
                ((mi6) obj).setLoading(null);
                return;
            case 22:
                ((v08) obj).c();
                return;
            case 23:
                ((hw0) obj).a("");
                return;
            case 24:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 25:
                ((NotificationsSettingsActivity) obj).I0();
                return;
            case 26:
                v18.f(((h48) obj).a).k(45, new Object[0]);
                return;
            case 27:
                ((hb2) obj).X();
                return;
            case 28:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            default:
                ((m88) obj).run();
                return;
        }
    }
}
