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
public final class ub7 implements Runnable {
    public final byte a;
    public final Object b;

    public ub7(Object obj, byte b) {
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
                ul.G3(((vb7) obj).l1);
                return;
            case 1:
                ((no1) obj).run();
                return;
            case 2:
                jdb jdbVar = ((uh7) obj).E;
                if (jdbVar != null) {
                    jdbVar.p(3, true);
                    return;
                }
                return;
            case 3:
                ((og2) obj).a(null);
                return;
            case 4:
                ((gm7) obj).invalidateSelf();
                return;
            case 5:
                gib gibVar = (gib) obj;
                if (gibVar.J) {
                    gibVar.J = false;
                    gibVar.invalidate();
                    return;
                }
                return;
            case 6:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 7:
                ((no7) obj).invalidateSelf();
                return;
            case 8:
                cq7 cq7Var = (cq7) obj;
                oc3 oc3Var = (oc3) cq7Var.a.get();
                if (oc3Var != null) {
                    int h = cq7Var.c.h();
                    pc3 pc3Var = oc3Var.a;
                    synchronized (pc3Var) {
                        int i2 = pc3Var.n;
                        if (i2 == 0 || pc3Var.e) {
                            if (i2 != h || pc3Var.o == null) {
                                pc3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (pc3Var.o == null) {
                                        Context context = pc3Var.a;
                                        String str = dkc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = a0e.d(networkCountryIso);
                                                pc3Var.o = d;
                                            }
                                        }
                                        d = a0e.d(Locale.getDefault().getCountry());
                                        pc3Var.o = d;
                                    }
                                    pc3Var.l = pc3Var.c(h);
                                    pc3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (pc3Var.g > 0) {
                                        i = (int) (elapsedRealtime - pc3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    pc3Var.e(pc3Var.i, i, pc3Var.l);
                                    pc3Var.h = elapsedRealtime;
                                    pc3Var.i = 0L;
                                    pc3Var.k = 0L;
                                    pc3Var.j = 0L;
                                    uua uuaVar = pc3Var.f;
                                    uuaVar.a.clear();
                                    uuaVar.c = -1;
                                    uuaVar.d = 0;
                                    uuaVar.e = 0;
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
                ul.G3(((kq7) ((ad3) obj).b).F1);
                return;
            case 10:
                ((pr7) obj).requestLayout();
                return;
            case 11:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 12:
                ((nr7) obj).k.setVisibility(4);
                return;
            case 13:
                ((kl3) obj).jumpDrawablesToCurrentState();
                return;
            case 14:
                yr7 yr7Var = (yr7) obj;
                yr7Var.y = null;
                yr7Var.f0(true);
                return;
            case 15:
                ((ds7) obj).a(Boolean.FALSE);
                return;
            case 16:
                ((db6) obj).setLoading(null);
                return;
            case 17:
                ((at7) obj).c();
                return;
            case 18:
                ((ov0) obj).a("");
                return;
            case 19:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 20:
                ((NotificationsSettingsActivity) obj).A0();
                return;
            case 21:
                yt7.f(((lw7) obj).a).k(45, new Object[0]);
                return;
            case 22:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 23:
                ((zz7) obj).run();
                return;
            case 24:
                EditTextBoldCursor editTextBoldCursor = ((c08) obj).j1;
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
                return;
            case 25:
                i08 i08Var = (i08) obj;
                i08Var.a.h3.O(true);
                i08Var.a0(true);
                return;
            case 26:
                ((k18) obj).c();
                return;
            case 27:
                cp8 cp8Var = ((z38) obj).b.a;
                if (cp8Var != null) {
                    cp8Var.Y();
                    return;
                }
                return;
            case 28:
                a48 a48Var = ((z38) obj).b;
                if (a48Var.d == null) {
                    a48Var.L = null;
                    return;
                }
                int currentColor = a48Var.f.getCurrentColor();
                a48Var.l(a48Var.b, false, false);
                jy d2 = a48Var.d(a48Var.b, currentColor, new RectF(a48Var.h));
                a48Var.b();
                zja zjaVar = a48Var.d;
                RectF rectF = new RectF();
                a48Var.h = rectF;
                zjaVar.a(rectF);
                a48Var.p(a48Var.e(zjaVar, currentColor, new RectF(a48Var.h)), false);
                a48Var.p(d2, false);
                a48Var.e(zjaVar, currentColor, null);
                a48Var.d = null;
                a48Var.J = 0.0f;
                a48Var.L = null;
                return;
            default:
                ((PasscodeActivity) ((tj6) obj).n).v0();
                return;
        }
    }
}
