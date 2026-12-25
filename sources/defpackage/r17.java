package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.tgnet.TLRPC;
public final class r17 implements Runnable {
    public final byte a;
    public final Object b;

    public r17(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        h8b h8bVar;
        int i2;
        String d;
        TelephonyManager telephonyManager;
        byte b = this.a;
        int i3 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                q17 q17Var = (q17) obj;
                try {
                    x04 x04Var = new x04();
                    x04Var.b = q17Var;
                    Thread thread = new Thread(x04Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 1:
                ((s51) obj).f();
                return;
            case 2:
                fm7 fm7Var = (fm7) obj;
                if (fm7Var != null) {
                    fm7Var.a(null);
                    return;
                }
                return;
            case 3:
                v28.e().k(302, 0, (TLRPC.Document) obj, 7);
                return;
            case 4:
                ((c77) obj).n = -1;
                return;
            case 5:
                ae7 ae7Var = (ae7) obj;
                ae7Var.f();
                ae7Var.e(true);
                return;
            case 6:
                final xe7 xe7Var = (xe7) obj;
                boolean z = xe7Var.N;
                boolean z2 = !z;
                ma8 ma8Var = xe7Var.e;
                we7 we7Var = xe7Var.b;
                if (we7Var != null && ma8Var != null) {
                    if (xe7Var.Q && (h8bVar = xe7Var.P) != null && h8bVar.f && !z) {
                        xe7Var.T = 0;
                        return;
                    }
                    boolean g = xe7Var.g();
                    if (!z) {
                        f = (-xe7Var.s) - cn.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = we7Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - ma8Var.h) + xe7Var.s;
                        if (computeVerticalScrollRange <= 0 && xe7Var.f.K() > 0 && (i = xe7Var.T) < 3) {
                            xe7Var.T = i + 1;
                            xe7Var.o(true);
                            return;
                        }
                    }
                    xe7Var.T = 0;
                    float f2 = xe7Var.w;
                    final float f3 = 0.0f;
                    if (g) {
                        max = -Math.max(0.0f, f2 - f);
                    } else {
                        max = Math.max(0.0f, f2 - f) + (-f2);
                    }
                    if (!z && !g) {
                        max += we7Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    h8b h8bVar2 = xe7Var.P;
                    if (h8bVar2 != null) {
                        h8bVar2.d();
                    }
                    xe7Var.Q = z2;
                    final float translationY = we7Var.getTranslationY();
                    final float f5 = xe7Var.R;
                    if (!z) {
                        f3 = 1.0f;
                    }
                    if (translationY == f4) {
                        xe7Var.P = null;
                        if (z) {
                            i3 = 0;
                        }
                        num = Integer.valueOf(i3);
                        if (xe7Var.S && !z) {
                            xe7Var.S = false;
                            we7Var.setLayoutManager(xe7Var.getNeededLayoutManager());
                            xe7Var.N = true;
                            xe7Var.o(true);
                        }
                    } else {
                        h8b h8bVar3 = new h8b(new rt4(translationY));
                        i8b i8bVar = new i8b(f4);
                        i8bVar.a(1.0f);
                        i8bVar.b(550.0f);
                        h8bVar3.m = i8bVar;
                        xe7Var.P = h8bVar3;
                        h8bVar3.b(new kz3() {
                            @Override
                            public final void a(h8b h8bVar4, float f6, float f7) {
                                xe7 xe7Var2 = xe7.this;
                                xe7Var2.b.setTranslationY(f6);
                                xe7Var2.i();
                                float f8 = translationY;
                                xe7Var2.R = cn.V1(f5, f3, (f6 - f8) / (f4 - f8));
                            }
                        });
                        if (!z) {
                            xe7Var.P.a(new db6(xe7Var, z2, (byte) 2));
                        }
                        xe7Var.P.a(new Object());
                        xe7Var.P.h();
                    }
                    if (num != null && xe7Var.getVisibility() != num.intValue()) {
                        xe7Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                xe7Var.T = 0;
                return;
            case 7:
                ((sg7) obj).setVisibility(8);
                return;
            case 8:
                pc8 pc8Var = (pc8) obj;
                pc8Var.C0 = true;
                pc8Var.s();
                return;
            case 9:
                ((mi7) ((xg7) obj).T).n.f();
                return;
            case 10:
                ((ui7) obj).a();
                return;
            case 11:
                cn.I3(((ek7) obj).o1);
                return;
            case 12:
                ((fq1) obj).run();
                return;
            case 13:
                iob iobVar = ((gq7) obj).H;
                if (iobVar != null) {
                    iobVar.p(3, true);
                    return;
                }
                return;
            case 14:
                ((fj2) obj).a(null);
                return;
            case 15:
                ((ru7) obj).invalidateSelf();
                return;
            case 16:
                try {
                    ((rw7) obj).c.N(i1e.p());
                    return;
                } catch (Exception e2) {
                    b2e.e("MultiInputVG", "Error releasing GlObjectsProvider", e2);
                    return;
                }
            case 17:
                rw7 rw7Var = (rw7) ((jo4) obj).b;
                rw7Var.d.a(rw7Var.s);
                return;
            case 18:
                qtb qtbVar = (qtb) obj;
                if (qtbVar.M) {
                    qtbVar.M = false;
                    qtbVar.invalidate();
                    return;
                }
                return;
            case 19:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 20:
                ((fx7) obj).invalidateSelf();
                return;
            case 21:
                zy7 zy7Var = (zy7) obj;
                vf3 vf3Var = (vf3) zy7Var.a.get();
                if (vf3Var != null) {
                    int h = zy7Var.c.h();
                    wf3 wf3Var = vf3Var.a;
                    synchronized (wf3Var) {
                        int i4 = wf3Var.n;
                        if (i4 == 0 || wf3Var.e) {
                            if (i4 != h || wf3Var.o == null) {
                                wf3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (wf3Var.o == null) {
                                        Context context = wf3Var.a;
                                        String str = swc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = ife.d(networkCountryIso);
                                                wf3Var.o = d;
                                            }
                                        }
                                        d = ife.d(Locale.getDefault().getCountry());
                                        wf3Var.o = d;
                                    }
                                    wf3Var.l = wf3Var.c(h);
                                    wf3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (wf3Var.g > 0) {
                                        i2 = (int) (elapsedRealtime - wf3Var.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    wf3Var.e(wf3Var.i, i2, wf3Var.l);
                                    wf3Var.h = elapsedRealtime;
                                    wf3Var.i = 0L;
                                    wf3Var.k = 0L;
                                    wf3Var.j = 0L;
                                    t5b t5bVar = wf3Var.f;
                                    t5bVar.a.clear();
                                    t5bVar.c = -1;
                                    t5bVar.d = 0;
                                    t5bVar.e = 0;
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
            case 22:
                cn.I3(((hz7) ((jo4) obj).b).I1);
                return;
            case 23:
                ((m08) obj).requestLayout();
                return;
            case 24:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 25:
                ((k08) obj).l.setVisibility(4);
                return;
            case 26:
                ((rp3) obj).jumpDrawablesToCurrentState();
                return;
            case 27:
                u08 u08Var = (u08) obj;
                u08Var.y = null;
                u08Var.m0(true);
                return;
            case 28:
                ((z08) obj).a(Boolean.FALSE);
                return;
            default:
                ((tj6) obj).setLoading(null);
                return;
        }
    }
}
