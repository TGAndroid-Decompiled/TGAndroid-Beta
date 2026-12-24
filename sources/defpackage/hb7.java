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
public final class hb7 implements Runnable {
    public final byte a;
    public final Object b;

    public hb7(Object obj, byte b) {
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
                c78 c78Var = (c78) obj;
                c78Var.z0 = true;
                c78Var.s();
                return;
            case 1:
                ((bd7) ((mb7) obj).T).n.f();
                return;
            case 2:
                ((jd7) obj).a();
                return;
            case 3:
                bm.I3(((se7) obj).l1);
                return;
            case 4:
                ((ko1) obj).run();
                return;
            case 5:
                mhb mhbVar = ((tk7) obj).E;
                if (mhbVar != null) {
                    mhbVar.p(3, true);
                    return;
                }
                return;
            case 6:
                ((ah2) obj).a(null);
                return;
            case 7:
                ((ep7) obj).invalidateSelf();
                return;
            case 8:
                tmb tmbVar = (tmb) obj;
                if (tmbVar.J) {
                    tmbVar.J = false;
                    tmbVar.invalidate();
                    return;
                }
                return;
            case 9:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 10:
                ((lr7) obj).invalidateSelf();
                return;
            case 11:
                bt7 bt7Var = (bt7) obj;
                ad3 ad3Var = (ad3) bt7Var.a.get();
                if (ad3Var != null) {
                    int h = bt7Var.c.h();
                    bd3 bd3Var = ad3Var.a;
                    synchronized (bd3Var) {
                        int i2 = bd3Var.n;
                        if (i2 == 0 || bd3Var.e) {
                            if (i2 != h || bd3Var.o == null) {
                                bd3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (bd3Var.o == null) {
                                        Context context = bd3Var.a;
                                        String str = spc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = b6e.d(networkCountryIso);
                                                bd3Var.o = d;
                                            }
                                        }
                                        d = b6e.d(Locale.getDefault().getCountry());
                                        bd3Var.o = d;
                                    }
                                    bd3Var.l = bd3Var.c(h);
                                    bd3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (bd3Var.g > 0) {
                                        i = (int) (elapsedRealtime - bd3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    bd3Var.e(bd3Var.i, i, bd3Var.l);
                                    bd3Var.h = elapsedRealtime;
                                    bd3Var.i = 0L;
                                    bd3Var.k = 0L;
                                    bd3Var.j = 0L;
                                    yya yyaVar = bd3Var.f;
                                    yyaVar.a.clear();
                                    yyaVar.c = -1;
                                    yyaVar.d = 0;
                                    yyaVar.e = 0;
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
                bm.I3(((jt7) ((en4) obj).b).F1);
                return;
            case 13:
                ((qu7) obj).requestLayout();
                return;
            case 14:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 15:
                ((ou7) obj).l.setVisibility(4);
                return;
            case 16:
                ((am3) obj).jumpDrawablesToCurrentState();
                return;
            case 17:
                yu7 yu7Var = (yu7) obj;
                yu7Var.y = null;
                yu7Var.f0(true);
                return;
            case 18:
                ((dv7) obj).a(Boolean.FALSE);
                return;
            case 19:
                ((ud6) obj).setLoading(null);
                return;
            case 20:
                ((yv7) obj).c();
                return;
            case 21:
                ((pv0) obj).a("");
                return;
            case 22:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 23:
                ((NotificationsSettingsActivity) obj).B0();
                return;
            case 24:
                xw7.f(((jz7) obj).a).k(45, new Object[0]);
                return;
            case 25:
                ((da2) obj).X();
                return;
            case 26:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 27:
                ((o38) obj).run();
                return;
            case 28:
                EditTextBoldCursor editTextBoldCursor = ((r38) obj).j1;
                editTextBoldCursor.requestFocus();
                bm.I3(editTextBoldCursor);
                return;
            default:
                y38 y38Var = (y38) obj;
                y38Var.a.g3.O(true);
                y38Var.a0(true);
                return;
        }
    }
}
