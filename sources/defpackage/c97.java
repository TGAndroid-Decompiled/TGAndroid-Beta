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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
public final class c97 implements Runnable {
    public final byte a;
    public final Object b;

    public c97(Object obj, byte b) {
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
                hm.E3(((d97) obj).p1);
                return;
            case 1:
                ((go1) obj).run();
                return;
            case 2:
                n8b n8bVar = ((cf7) obj).E;
                if (n8bVar != null) {
                    n8bVar.p(3, true);
                    return;
                }
                return;
            case 3:
                ((zf2) obj).a(null);
                return;
            case 4:
                ((rj7) obj).invalidateSelf();
                return;
            case 5:
                odb odbVar = (odb) obj;
                if (odbVar.J) {
                    odbVar.J = false;
                    odbVar.invalidate();
                    return;
                }
                return;
            case 6:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 7:
                ((zl7) obj).invalidateSelf();
                return;
            case 8:
                on7 on7Var = (on7) obj;
                sb3 sb3Var = (sb3) on7Var.a.get();
                if (sb3Var != null) {
                    int h = on7Var.c.h();
                    tb3 tb3Var = sb3Var.a;
                    synchronized (tb3Var) {
                        int i2 = tb3Var.n;
                        if (i2 == 0 || tb3Var.e) {
                            if (i2 != h || tb3Var.o == null) {
                                tb3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (tb3Var.o == null) {
                                        Context context = tb3Var.a;
                                        String str = ifc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = wud.d(networkCountryIso);
                                                tb3Var.o = d;
                                            }
                                        }
                                        d = wud.d(Locale.getDefault().getCountry());
                                        tb3Var.o = d;
                                    }
                                    tb3Var.l = tb3Var.c(h);
                                    tb3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (tb3Var.g > 0) {
                                        i = (int) (elapsedRealtime - tb3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    tb3Var.e(tb3Var.i, i, tb3Var.l);
                                    tb3Var.h = elapsedRealtime;
                                    tb3Var.i = 0L;
                                    tb3Var.k = 0L;
                                    tb3Var.j = 0L;
                                    dqa dqaVar = tb3Var.f;
                                    dqaVar.a.clear();
                                    dqaVar.c = -1;
                                    dqaVar.d = 0;
                                    dqaVar.e = 0;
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
                hm.E3(((xn7) ((ci4) obj).b).J1);
                return;
            case 10:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 11:
                ((nk3) obj).jumpDrawablesToCurrentState();
                return;
            case 12:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 13:
                ((NotificationsSettingsActivity) obj).A0();
                return;
            case 14:
                op7.f(((cs7) obj).a).k(43, new Object[0]);
                return;
            case 15:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 16:
                ((qv7) obj).run();
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = ((uv7) obj).n1;
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
                return;
            case 18:
                aw7 aw7Var = (aw7) obj;
                aw7Var.a.g3.O(true);
                aw7Var.a0(true);
                return;
            case 19:
                ((ex7) obj).c();
                return;
            case 20:
                dr8 dr8Var = ((vz7) obj).b.a;
                if (dr8Var != null) {
                    dr8Var.a0();
                    return;
                }
                return;
            case 21:
                wz7 wz7Var = ((vz7) obj).b;
                if (wz7Var.d == null) {
                    wz7Var.L = null;
                    return;
                }
                int currentColor = wz7Var.f.getCurrentColor();
                wz7Var.l(wz7Var.b, false, false);
                ry d2 = wz7Var.d(wz7Var.b, currentColor, new RectF(wz7Var.h));
                wz7Var.b();
                mfa mfaVar = wz7Var.d;
                RectF rectF = new RectF();
                wz7Var.h = rectF;
                mfaVar.a(rectF);
                wz7Var.p(wz7Var.e(mfaVar, currentColor, new RectF(wz7Var.h)), false);
                wz7Var.p(d2, false);
                wz7Var.e(mfaVar, currentColor, null);
                wz7Var.d = null;
                wz7Var.J = 0.0f;
                wz7Var.L = null;
                return;
            case 22:
                ((PasscodeActivity) ((bh6) obj).n).v0();
                return;
            case 23:
                try {
                    ((h18) obj).d.N.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                ((PasskeysActivity) obj).a0();
                return;
            case 25:
                ((u28) obj).a.finishFragment();
                return;
            case 26:
                jk.u0(((z28) obj).e.getParentActivity(), nd6.M0(2131743443, null), true);
                return;
            case 27:
                double currentTimeMillis = System.currentTimeMillis();
                f38 f38Var = (f38) ((by3) obj).b;
                double d3 = currentTimeMillis - f38Var.H;
                f38Var.H = currentTimeMillis;
                int i3 = (int) (f38Var.F - d3);
                f38Var.F = i3;
                if (i3 <= 1000) {
                    f38Var.r.setVisibility(0);
                    f38Var.n.setVisibility(8);
                    f38Var.q();
                    return;
                }
                return;
            case 28:
                e38 e38Var = (e38) obj;
                f38 f38Var2 = e38Var.a;
                int i4 = f38Var2.E;
                g38 g38Var = f38Var2.s;
                xb xbVar = f38Var2.n;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    int i8 = f38Var2.N;
                    if (i8 != 4 && i8 != 3) {
                        if (i8 == 2) {
                            xbVar.setText(nd6.a0("SmsText", null, 2131744991, Integer.valueOf(i6), Integer.valueOf(i7)));
                        }
                    } else {
                        xbVar.setText(nd6.a0("CallText", null, 2131752550, Integer.valueOf(i6), Integer.valueOf(i7)));
                    }
                    if (g38Var != null) {
                        g38Var.c = 1.0f - (f38Var2.E / f38Var2.Q);
                        g38Var.invalidate();
                        return;
                    }
                    return;
                }
                if (g38Var != null) {
                    g38Var.c = 1.0f;
                    g38Var.invalidate();
                }
                f38Var2.r();
                int i9 = f38Var2.M;
                if (i9 == 3) {
                    hm.x3(false);
                    op7.e().n(f38Var2, 262);
                    f38Var2.J = false;
                    f38Var2.q();
                    f38Var2.s();
                    return;
                } else if (i9 == 2 || i9 == 4) {
                    int i10 = f38Var2.N;
                    if (i10 != 4) {
                        if (i10 == 2) {
                            xbVar.setText(nd6.M0(2131745273, null));
                        } else if (i10 == 3) {
                            hm.y3(false);
                            op7.e().n(f38Var2, 261);
                            f38Var2.J = false;
                            f38Var2.q();
                            f38Var2.s();
                            return;
                        } else {
                            return;
                        }
                    } else {
                        xbVar.setText(nd6.M0(2131752546, null));
                    }
                    f38Var2.o();
                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                    tL_auth_resendCode.phone_number = f38Var2.a;
                    tL_auth_resendCode.phone_code_hash = f38Var2.b;
                    ConnectionsManager.getInstance(j38.i0(f38Var2.R)).sendRequest(tL_auth_resendCode, new o35(e38Var, (byte) 17), 2);
                    return;
                } else {
                    return;
                }
            default:
                m11.u(((u48) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
