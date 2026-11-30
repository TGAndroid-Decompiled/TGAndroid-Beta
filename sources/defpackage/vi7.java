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
public final class vi7 implements Runnable {
    public final byte a;
    public final Object b;

    public vi7(Object obj, byte b) {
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
                ((wi7) obj).invalidateSelf();
                return;
            case 1:
                fdb fdbVar = (fdb) obj;
                if (fdbVar.J) {
                    fdbVar.J = false;
                    fdbVar.invalidate();
                    return;
                }
                return;
            case 2:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 3:
                ((el7) obj).invalidateSelf();
                return;
            case 4:
                tm7 tm7Var = (tm7) obj;
                ta3 ta3Var = (ta3) tm7Var.a.get();
                if (ta3Var != null) {
                    int h = tm7Var.c.h();
                    ua3 ua3Var = ta3Var.a;
                    synchronized (ua3Var) {
                        int i2 = ua3Var.n;
                        if (i2 == 0 || ua3Var.e) {
                            if (i2 != h || ua3Var.o == null) {
                                ua3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (ua3Var.o == null) {
                                        Context context = ua3Var.a;
                                        String str = xec.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = gud.d(networkCountryIso);
                                                ua3Var.o = d;
                                            }
                                        }
                                        d = gud.d(Locale.getDefault().getCountry());
                                        ua3Var.o = d;
                                    }
                                    ua3Var.l = ua3Var.c(h);
                                    ua3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (ua3Var.g > 0) {
                                        i = (int) (elapsedRealtime - ua3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    ua3Var.e(ua3Var.i, i, ua3Var.l);
                                    ua3Var.h = elapsedRealtime;
                                    ua3Var.i = 0L;
                                    ua3Var.k = 0L;
                                    ua3Var.j = 0L;
                                    upa upaVar = ua3Var.f;
                                    upaVar.a.clear();
                                    upaVar.c = -1;
                                    upaVar.d = 0;
                                    upaVar.e = 0;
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
            case 5:
                gl.F3(((cn7) ((e44) obj).b).J1);
                return;
            case 6:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 7:
                ((qj3) obj).jumpDrawablesToCurrentState();
                return;
            case 8:
                ((ft) obj).a(Boolean.FALSE);
                return;
            case 9:
                ((s76) obj).setLoading(null);
                return;
            case 10:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 11:
                ((NotificationsSettingsActivity) obj).z0();
                return;
            case 12:
                ep7.f(((rr7) obj).a).k(43, new Object[0]);
                return;
            case 13:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 14:
                ((hv7) obj).run();
                return;
            case 15:
                EditTextBoldCursor editTextBoldCursor = ((lv7) obj).n1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            case 16:
                rv7 rv7Var = (rv7) obj;
                rv7Var.a.g3.O(true);
                rv7Var.Y(true);
                return;
            case 17:
                ((uw7) obj).c();
                return;
            case 18:
                ui4 ui4Var = ((jz7) obj).b.a;
                if (ui4Var != null) {
                    ui4Var.v();
                    return;
                }
                return;
            case 19:
                kz7 kz7Var = ((jz7) obj).b;
                if (kz7Var.d == null) {
                    kz7Var.L = null;
                    return;
                }
                int currentColor = kz7Var.f.getCurrentColor();
                kz7Var.l(kz7Var.b, false, false);
                qx d2 = kz7Var.d(kz7Var.b, currentColor, new RectF(kz7Var.h));
                kz7Var.b();
                gfa gfaVar = kz7Var.d;
                RectF rectF = new RectF();
                kz7Var.h = rectF;
                gfaVar.a(rectF);
                kz7Var.p(kz7Var.e(gfaVar, currentColor, new RectF(kz7Var.h)), false);
                kz7Var.p(d2, false);
                kz7Var.e(gfaVar, currentColor, null);
                kz7Var.d = null;
                kz7Var.J = 0.0f;
                kz7Var.L = null;
                return;
            case 20:
                ((PasscodeActivity) ((gg6) obj).n).t0();
                return;
            case 21:
                try {
                    ((x08) obj).d.N.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 22:
                ((PasskeysActivity) obj).Y();
                return;
            case 23:
                ((k28) obj).a.finishFragment();
                return;
            case 24:
                ij.u0(((p28) obj).e.getParentActivity(), sc6.M0(2131743467, null), true);
                return;
            case 25:
                double currentTimeMillis = System.currentTimeMillis();
                v28 v28Var = (v28) ((ex3) obj).b;
                double d3 = currentTimeMillis - v28Var.H;
                v28Var.H = currentTimeMillis;
                int i3 = (int) (v28Var.F - d3);
                v28Var.F = i3;
                if (i3 <= 1000) {
                    v28Var.r.setVisibility(0);
                    v28Var.n.setVisibility(8);
                    v28Var.q();
                    return;
                }
                return;
            case 26:
                u28 u28Var = (u28) obj;
                v28 v28Var2 = u28Var.a;
                int i4 = v28Var2.E;
                w28 w28Var = v28Var2.s;
                wb wbVar = v28Var2.n;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    int i8 = v28Var2.N;
                    if (i8 != 4 && i8 != 3) {
                        if (i8 == 2) {
                            wbVar.setText(sc6.a0("SmsText", null, 2131745015, Integer.valueOf(i6), Integer.valueOf(i7)));
                        }
                    } else {
                        wbVar.setText(sc6.a0("CallText", null, 2131752574, Integer.valueOf(i6), Integer.valueOf(i7)));
                    }
                    if (w28Var != null) {
                        w28Var.c = 1.0f - (v28Var2.E / v28Var2.Q);
                        w28Var.invalidate();
                        return;
                    }
                    return;
                }
                if (w28Var != null) {
                    w28Var.c = 1.0f;
                    w28Var.invalidate();
                }
                v28Var2.r();
                int i9 = v28Var2.M;
                if (i9 == 3) {
                    gl.y3(false);
                    ep7.e().n(v28Var2, 262);
                    v28Var2.J = false;
                    v28Var2.q();
                    v28Var2.s();
                    return;
                } else if (i9 == 2 || i9 == 4) {
                    int i10 = v28Var2.N;
                    if (i10 != 4) {
                        if (i10 == 2) {
                            wbVar.setText(sc6.M0(2131745297, null));
                        } else if (i10 == 3) {
                            gl.z3(false);
                            ep7.e().n(v28Var2, 261);
                            v28Var2.J = false;
                            v28Var2.q();
                            v28Var2.s();
                            return;
                        } else {
                            return;
                        }
                    } else {
                        wbVar.setText(sc6.M0(2131752570, null));
                    }
                    v28Var2.o();
                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                    tL_auth_resendCode.phone_number = v28Var2.a;
                    tL_auth_resendCode.phone_code_hash = v28Var2.b;
                    ConnectionsManager.getInstance(z28.g0(v28Var2.R)).sendRequest(tL_auth_resendCode, new t25(u28Var, (byte) 17), 2);
                    return;
                } else {
                    return;
                }
            case 27:
                n01.u(((l48) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 28:
                p pVar = (p) ((jj3) obj).b;
                pVar.g0();
                pVar.M0(true, false);
                pVar.I0(false);
                return;
            default:
                n01.u(((l48) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
