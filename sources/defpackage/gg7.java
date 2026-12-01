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
public final class gg7 implements Runnable {
    public final byte a;
    public final Object b;

    public gg7(Object obj, byte b) {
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
                rab rabVar = ((kg7) obj).E;
                if (rabVar != null) {
                    rabVar.p(3, true);
                    return;
                }
                return;
            case 1:
                ((wf2) obj).a(null);
                return;
            case 2:
                ((zk7) obj).invalidateSelf();
                return;
            case 3:
                qfb qfbVar = (qfb) obj;
                if (qfbVar.J) {
                    qfbVar.J = false;
                    qfbVar.invalidate();
                    return;
                }
                return;
            case 4:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 5:
                ((gn7) obj).invalidateSelf();
                return;
            case 6:
                vo7 vo7Var = (vo7) obj;
                qb3 qb3Var = (qb3) vo7Var.a.get();
                if (qb3Var != null) {
                    int h = vo7Var.c.h();
                    rb3 rb3Var = qb3Var.a;
                    synchronized (rb3Var) {
                        int i2 = rb3Var.n;
                        if (i2 == 0 || rb3Var.e) {
                            if (i2 != h || rb3Var.o == null) {
                                rb3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (rb3Var.o == null) {
                                        Context context = rb3Var.a;
                                        String str = jhc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = gxd.d(networkCountryIso);
                                                rb3Var.o = d;
                                            }
                                        }
                                        d = gxd.d(Locale.getDefault().getCountry());
                                        rb3Var.o = d;
                                    }
                                    rb3Var.l = rb3Var.c(h);
                                    rb3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (rb3Var.g > 0) {
                                        i = (int) (elapsedRealtime - rb3Var.h);
                                    } else {
                                        i = 0;
                                    }
                                    rb3Var.e(rb3Var.i, i, rb3Var.l);
                                    rb3Var.h = elapsedRealtime;
                                    rb3Var.i = 0L;
                                    rb3Var.k = 0L;
                                    rb3Var.j = 0L;
                                    gsa gsaVar = rb3Var.f;
                                    gsaVar.a.clear();
                                    gsaVar.c = -1;
                                    gsaVar.d = 0;
                                    gsaVar.e = 0;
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
            case 7:
                gl.F3(((ep7) ((tq3) obj).a).F1);
                return;
            case 8:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 9:
                ((lk3) obj).jumpDrawablesToCurrentState();
                return;
            case 10:
                ((lq7) obj).a(Boolean.FALSE);
                return;
            case 11:
                ((t96) obj).setLoading(null);
                return;
            case 12:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 13:
                ((NotificationsSettingsActivity) obj).z0();
                return;
            case 14:
                nr7.f(((du7) obj).a).k(43, new Object[0]);
                return;
            case 15:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case 16:
                ((sx7) obj).run();
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = ((wx7) obj).j1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            case 18:
                cy7 cy7Var = (cy7) obj;
                cy7Var.a.g3.O(true);
                cy7Var.Z(true);
                return;
            case 19:
                ((fz7) obj).c();
                return;
            case 20:
                ic9 ic9Var = ((u18) obj).b.a;
                if (ic9Var != null) {
                    ic9Var.f0();
                    return;
                }
                return;
            case 21:
                v18 v18Var = ((u18) obj).b;
                if (v18Var.d == null) {
                    v18Var.L = null;
                    return;
                }
                int currentColor = v18Var.f.getCurrentColor();
                v18Var.l(v18Var.b, false, false);
                px d2 = v18Var.d(v18Var.b, currentColor, new RectF(v18Var.h));
                v18Var.b();
                qha qhaVar = v18Var.d;
                RectF rectF = new RectF();
                v18Var.h = rectF;
                qhaVar.a(rectF);
                v18Var.p(v18Var.e(qhaVar, currentColor, new RectF(v18Var.h)), false);
                v18Var.p(d2, false);
                v18Var.e(qhaVar, currentColor, null);
                v18Var.d = null;
                v18Var.J = 0.0f;
                v18Var.L = null;
                return;
            case 22:
                ((PasscodeActivity) ((ji6) obj).n).u0();
                return;
            case 23:
                try {
                    ((h38) obj).d.N.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                ((PasskeysActivity) obj).Z();
                return;
            case 25:
                ((u48) obj).a.finishFragment();
                return;
            case 26:
                ij.u0(((z48) obj).e.getParentActivity(), ve6.M0(2131743467, null), true);
                return;
            case 27:
                double currentTimeMillis = System.currentTimeMillis();
                f58 f58Var = (f58) ((fy3) obj).b;
                double d3 = currentTimeMillis - f58Var.H;
                f58Var.H = currentTimeMillis;
                int i3 = (int) (f58Var.F - d3);
                f58Var.F = i3;
                if (i3 <= 1000) {
                    f58Var.r.setVisibility(0);
                    f58Var.n.setVisibility(8);
                    f58Var.q();
                    return;
                }
                return;
            case 28:
                e58 e58Var = (e58) obj;
                f58 f58Var2 = e58Var.a;
                int i4 = f58Var2.E;
                g58 g58Var = f58Var2.s;
                wb wbVar = f58Var2.n;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    int i8 = f58Var2.N;
                    if (i8 != 4 && i8 != 3) {
                        if (i8 == 2) {
                            wbVar.setText(ve6.a0("SmsText", null, 2131745015, Integer.valueOf(i6), Integer.valueOf(i7)));
                        }
                    } else {
                        wbVar.setText(ve6.a0("CallText", null, 2131752574, Integer.valueOf(i6), Integer.valueOf(i7)));
                    }
                    if (g58Var != null) {
                        g58Var.c = 1.0f - (f58Var2.E / f58Var2.Q);
                        g58Var.invalidate();
                        return;
                    }
                    return;
                }
                if (g58Var != null) {
                    g58Var.c = 1.0f;
                    g58Var.invalidate();
                }
                f58Var2.r();
                int i9 = f58Var2.M;
                if (i9 == 3) {
                    gl.y3(false);
                    nr7.e().n(f58Var2, 262);
                    f58Var2.J = false;
                    f58Var2.q();
                    f58Var2.s();
                    return;
                } else if (i9 == 2 || i9 == 4) {
                    int i10 = f58Var2.N;
                    if (i10 != 4) {
                        if (i10 == 2) {
                            wbVar.setText(ve6.M0(2131745297, null));
                        } else if (i10 == 3) {
                            gl.z3(false);
                            nr7.e().n(f58Var2, 261);
                            f58Var2.J = false;
                            f58Var2.q();
                            f58Var2.s();
                            return;
                        } else {
                            return;
                        }
                    } else {
                        wbVar.setText(ve6.M0(2131752570, null));
                    }
                    f58Var2.o();
                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                    tL_auth_resendCode.phone_number = f58Var2.a;
                    tL_auth_resendCode.phone_code_hash = f58Var2.b;
                    ConnectionsManager.getInstance(j58.h0(f58Var2.R)).sendRequest(tL_auth_resendCode, new m45(e58Var, (byte) 17), 2);
                    return;
                } else {
                    return;
                }
            default:
                y01.u(((v68) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
