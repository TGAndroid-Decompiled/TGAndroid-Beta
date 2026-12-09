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
public final class o97 implements Runnable {
    public final byte a;
    public final Object b;

    public o97(Object obj, byte b) {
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
                ((q97) obj).setVisibility(8);
                return;
            case 1:
                o48 o48Var = (o48) obj;
                o48Var.z0 = true;
                o48Var.s();
                return;
            case 2:
                ((lb7) ((w97) obj).T).n.f();
                return;
            case 3:
                ((tb7) obj).a();
                return;
            case 4:
                bm.H3(((ad7) obj).l1);
                return;
            case 5:
                ((so1) obj).run();
                return;
            case 6:
                feb febVar = ((bj7) obj).E;
                if (febVar != null) {
                    febVar.p(3, true);
                    return;
                }
                return;
            case 7:
                ((sg2) obj).a(null);
                return;
            case 8:
                ((mn7) obj).invalidateSelf();
                return;
            case 9:
                cjb cjbVar = (cjb) obj;
                if (cjbVar.J) {
                    cjbVar.J = false;
                    cjbVar.invalidate();
                    return;
                }
                return;
            case 10:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 11:
                ((up7) obj).invalidateSelf();
                return;
            case 12:
                kr7 kr7Var = (kr7) obj;
                tc3 tc3Var = (tc3) kr7Var.a.get();
                if (tc3Var != null) {
                    int h = kr7Var.c.h();
                    uc3 uc3Var = tc3Var.a;
                    synchronized (uc3Var) {
                        int i2 = uc3Var.n;
                        if (i2 == 0 || uc3Var.e) {
                            if (i2 != h || uc3Var.o == null) {
                                uc3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (uc3Var.o == null) {
                                        Context context = uc3Var.a;
                                        String str = wkc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = t0e.d(networkCountryIso);
                                                uc3Var.o = d;
                                            }
                                        }
                                        d = t0e.d(Locale.getDefault().getCountry());
                                        uc3Var.o = d;
                                    }
                                    uc3Var.l = uc3Var.c(h);
                                    uc3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (uc3Var.g > 0) {
                                        i = (int) (elapsedRealtime - uc3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    uc3Var.e(uc3Var.i, i, uc3Var.l);
                                    uc3Var.h = elapsedRealtime;
                                    uc3Var.i = 0L;
                                    uc3Var.k = 0L;
                                    uc3Var.j = 0L;
                                    rva rvaVar = uc3Var.f;
                                    rvaVar.a.clear();
                                    rvaVar.c = -1;
                                    rvaVar.d = 0;
                                    rvaVar.e = 0;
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
                bm.H3(((sr7) ((tm4) obj).b).F1);
                return;
            case 14:
                ((xs7) obj).requestLayout();
                return;
            case 15:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 16:
                ((vs7) obj).k.setVisibility(4);
                return;
            case 17:
                ((ol3) obj).jumpDrawablesToCurrentState();
                return;
            case 18:
                ft7 ft7Var = (ft7) obj;
                ft7Var.y = null;
                ft7Var.f0(true);
                return;
            case 19:
                ((cg7) obj).a(Boolean.FALSE);
                return;
            case 20:
                ((ic6) obj).setLoading(null);
                return;
            case 21:
                ((fu7) obj).c();
                return;
            case 22:
                ((tv0) obj).a("");
                return;
            case 23:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 24:
                ((NotificationsSettingsActivity) obj).A0();
                return;
            case 25:
                dv7.f(((qx7) obj).a).k(45, new Object[0]);
                return;
            case 26:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 27:
                ((e18) obj).run();
                return;
            case 28:
                EditTextBoldCursor editTextBoldCursor = ((h18) obj).j1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            default:
                n18 n18Var = (n18) obj;
                n18Var.a.h3.O(true);
                n18Var.a0(true);
                return;
        }
    }
}
