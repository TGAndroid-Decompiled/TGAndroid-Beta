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
import org.telegram.ui.p;
public final class qg7 implements Runnable {
    public final byte a;
    public final Object b;

    public qg7(Object obj, byte b) {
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
                ((df2) obj).a(null);
                return;
            case 1:
                ((yj7) obj).invalidateSelf();
                return;
            case 2:
                meb mebVar = (meb) obj;
                if (mebVar.J) {
                    mebVar.J = false;
                    mebVar.invalidate();
                    return;
                }
                return;
            case 3:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 4:
                ((gm7) obj).invalidateSelf();
                return;
            case 5:
                vn7 vn7Var = (vn7) obj;
                wa3 wa3Var = (wa3) vn7Var.a.get();
                if (wa3Var != null) {
                    int h = vn7Var.c.h();
                    xa3 xa3Var = wa3Var.a;
                    synchronized (xa3Var) {
                        int i2 = xa3Var.n;
                        if (i2 == 0 || xa3Var.e) {
                            if (i2 != h || xa3Var.o == null) {
                                xa3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (xa3Var.o == null) {
                                        Context context = xa3Var.a;
                                        String str = egc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = dwd.d(networkCountryIso);
                                                xa3Var.o = d;
                                            }
                                        }
                                        d = dwd.d(Locale.getDefault().getCountry());
                                        xa3Var.o = d;
                                    }
                                    xa3Var.l = xa3Var.c(h);
                                    xa3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (xa3Var.g > 0) {
                                        i = (int) (elapsedRealtime - xa3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    xa3Var.e(xa3Var.i, i, xa3Var.l);
                                    xa3Var.h = elapsedRealtime;
                                    xa3Var.i = 0L;
                                    xa3Var.k = 0L;
                                    xa3Var.j = 0L;
                                    cra craVar = xa3Var.f;
                                    craVar.a.clear();
                                    craVar.c = -1;
                                    craVar.d = 0;
                                    craVar.e = 0;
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
            case 6:
                hl.F3(((eo7) ((zh4) obj).b).J1);
                return;
            case 7:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 8:
                ((sj3) obj).jumpDrawablesToCurrentState();
                return;
            case 9:
                ((jp7) obj).a(Boolean.FALSE);
                return;
            case 10:
                ((v86) obj).setLoading(null);
                return;
            case 11:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 12:
                ((NotificationsSettingsActivity) obj).z0();
                return;
            case 13:
                lq7.f(((zs7) obj).a).k(43, new Object[0]);
                return;
            case 14:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 15:
                ((ow7) obj).run();
                return;
            case 16:
                EditTextBoldCursor editTextBoldCursor = ((sw7) obj).n1;
                editTextBoldCursor.requestFocus();
                hl.F3(editTextBoldCursor);
                return;
            case 17:
                yw7 yw7Var = (yw7) obj;
                yw7Var.a.g3.O(true);
                yw7Var.Z(true);
                return;
            case 18:
                ((by7) obj).c();
                return;
            case 19:
                es8 es8Var = ((q08) obj).b.a;
                if (es8Var != null) {
                    es8Var.a0();
                    return;
                }
                return;
            case 20:
                r08 r08Var = ((q08) obj).b;
                if (r08Var.d == null) {
                    r08Var.L = null;
                    return;
                }
                int currentColor = r08Var.f.getCurrentColor();
                r08Var.l(r08Var.b, false, false);
                qx d2 = r08Var.d(r08Var.b, currentColor, new RectF(r08Var.h));
                r08Var.b();
                mga mgaVar = r08Var.d;
                RectF rectF = new RectF();
                r08Var.h = rectF;
                mgaVar.a(rectF);
                r08Var.p(r08Var.e(mgaVar, currentColor, new RectF(r08Var.h)), false);
                r08Var.p(d2, false);
                r08Var.e(mgaVar, currentColor, null);
                r08Var.d = null;
                r08Var.J = 0.0f;
                r08Var.L = null;
                return;
            case 21:
                ((PasscodeActivity) ((lh6) obj).n).u0();
                return;
            case 22:
                try {
                    ((d28) obj).d.N.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 23:
                ((PasskeysActivity) obj).Z();
                return;
            case 24:
                ((r38) obj).a.finishFragment();
                return;
            case 25:
                jj.u0(((w38) obj).e.getParentActivity(), xd6.M0(2131743467, null), true);
                return;
            case 26:
                double currentTimeMillis = System.currentTimeMillis();
                c48 c48Var = (c48) ((hx3) obj).b;
                double d3 = currentTimeMillis - c48Var.H;
                c48Var.H = currentTimeMillis;
                int i3 = (int) (c48Var.F - d3);
                c48Var.F = i3;
                if (i3 <= 1000) {
                    c48Var.r.setVisibility(0);
                    c48Var.n.setVisibility(8);
                    c48Var.q();
                    return;
                }
                return;
            case 27:
                b48 b48Var = (b48) obj;
                c48 c48Var2 = b48Var.a;
                int i4 = c48Var2.E;
                d48 d48Var = c48Var2.s;
                xb xbVar = c48Var2.n;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    int i8 = c48Var2.N;
                    if (i8 != 4 && i8 != 3) {
                        if (i8 == 2) {
                            xbVar.setText(xd6.a0("SmsText", null, 2131745015, Integer.valueOf(i6), Integer.valueOf(i7)));
                        }
                    } else {
                        xbVar.setText(xd6.a0("CallText", null, 2131752574, Integer.valueOf(i6), Integer.valueOf(i7)));
                    }
                    if (d48Var != null) {
                        d48Var.c = 1.0f - (c48Var2.E / c48Var2.Q);
                        d48Var.invalidate();
                        return;
                    }
                    return;
                }
                if (d48Var != null) {
                    d48Var.c = 1.0f;
                    d48Var.invalidate();
                }
                c48Var2.r();
                int i9 = c48Var2.M;
                if (i9 == 3) {
                    hl.y3(false);
                    lq7.e().n(c48Var2, 262);
                    c48Var2.J = false;
                    c48Var2.q();
                    c48Var2.s();
                    return;
                } else if (i9 == 2 || i9 == 4) {
                    int i10 = c48Var2.N;
                    if (i10 != 4) {
                        if (i10 == 2) {
                            xbVar.setText(xd6.M0(2131745297, null));
                        } else if (i10 == 3) {
                            hl.z3(false);
                            lq7.e().n(c48Var2, 261);
                            c48Var2.J = false;
                            c48Var2.q();
                            c48Var2.s();
                            return;
                        } else {
                            return;
                        }
                    } else {
                        xbVar.setText(xd6.M0(2131752570, null));
                    }
                    c48Var2.o();
                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                    tL_auth_resendCode.phone_number = c48Var2.a;
                    tL_auth_resendCode.phone_code_hash = c48Var2.b;
                    ConnectionsManager.getInstance(g48.h0(c48Var2.R)).sendRequest(tL_auth_resendCode, new o35(b48Var, (byte) 17), 2);
                    return;
                } else {
                    return;
                }
            case 28:
                n01.u(((s58) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            default:
                p pVar = (p) ((h44) obj).b;
                pVar.h0();
                pVar.M0(true, false);
                pVar.I0(false);
                return;
        }
    }
}
