package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.tgnet.TLRPC;
public final class pt6 implements Runnable {
    public final byte a;
    public final Object b;

    public pt6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        ata ataVar;
        int i2;
        String d;
        TelephonyManager telephonyManager;
        byte b = this.a;
        int i3 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a41) obj).f();
                return;
            case 1:
                dc7 dc7Var = (dc7) obj;
                if (dc7Var != null) {
                    dc7Var.a(null);
                    return;
                }
                return;
            case 2:
                ws7.e().k(302, 0, (TLRPC.Document) obj, 7);
                return;
            case 3:
                ((xx6) obj).n = -1;
                return;
            case 4:
                r47 r47Var = (r47) obj;
                r47Var.f();
                r47Var.e(true);
                return;
            case 5:
                final l57 l57Var = (l57) obj;
                boolean z = l57Var.N;
                boolean z2 = !z;
                x08 x08Var = l57Var.e;
                k57 k57Var = l57Var.b;
                if (k57Var != null && x08Var != null) {
                    if (l57Var.Q && (ataVar = l57Var.P) != null && ataVar.f && !z) {
                        l57Var.T = 0;
                        return;
                    }
                    boolean g = l57Var.g();
                    if (!z) {
                        f = (-l57Var.s) - pm.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = k57Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - x08Var.h) + l57Var.s;
                        if (computeVerticalScrollRange <= 0 && l57Var.f.K() > 0 && (i = l57Var.T) < 3) {
                            l57Var.T = i + 1;
                            l57Var.o(true);
                            return;
                        }
                    }
                    l57Var.T = 0;
                    float f2 = l57Var.w;
                    final float f3 = 0.0f;
                    if (g) {
                        max = -Math.max(0.0f, f2 - f);
                    } else {
                        max = Math.max(0.0f, f2 - f) + (-f2);
                    }
                    if (!z && !g) {
                        max += k57Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    ata ataVar2 = l57Var.P;
                    if (ataVar2 != null) {
                        ataVar2.d();
                    }
                    l57Var.Q = z2;
                    final float translationY = k57Var.getTranslationY();
                    final float f5 = l57Var.R;
                    if (!z) {
                        f3 = 1.0f;
                    }
                    if (translationY == f4) {
                        l57Var.P = null;
                        if (z) {
                            i3 = 0;
                        }
                        num = Integer.valueOf(i3);
                        if (l57Var.S && !z) {
                            l57Var.S = false;
                            k57Var.setLayoutManager(l57Var.getNeededLayoutManager());
                            l57Var.N = true;
                            l57Var.o(true);
                        }
                    } else {
                        ata ataVar3 = new ata(new dn4(translationY));
                        bta btaVar = new bta(f4);
                        btaVar.a(1.0f);
                        btaVar.b(550.0f);
                        ataVar3.m = btaVar;
                        l57Var.P = ataVar3;
                        ataVar3.b(new qu3() {
                            @Override
                            public final void a(ata ataVar4, float f6, float f7) {
                                l57 l57Var2 = l57.this;
                                l57Var2.b.setTranslationY(f6);
                                l57Var2.i();
                                float f8 = translationY;
                                l57Var2.R = pm.V1(f5, f3, (f6 - f8) / (f4 - f8));
                            }
                        });
                        if (!z) {
                            l57Var.P.a(new r16(l57Var, z2, (byte) 2));
                        }
                        l57Var.P.a(new Object());
                        l57Var.P.h();
                    }
                    if (num != null && l57Var.getVisibility() != num.intValue()) {
                        l57Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                l57Var.T = 0;
                return;
            case 6:
                ((e77) obj).setVisibility(8);
                return;
            case 7:
                y28 y28Var = (y28) obj;
                y28Var.C0 = true;
                y28Var.s();
                return;
            case 8:
                ((s87) ((qv) obj).T).n.f();
                return;
            case 9:
                ((a97) obj).a();
                return;
            case 10:
                pm.J3(((ga7) obj).o1);
                return;
            case 11:
                ((zn1) obj).run();
                return;
            case 12:
                g8b g8bVar = ((kg7) obj).H;
                if (g8bVar != null) {
                    g8bVar.p(3, true);
                    return;
                }
                return;
            case 13:
                ((af2) obj).a(null);
                return;
            case 14:
                ((xk7) obj).invalidateSelf();
                return;
            case 15:
                try {
                    ((xm7) obj).c.M(wng.p());
                    return;
                } catch (Exception e) {
                    log.e("MultiInputVG", "Error releasing GlObjectsProvider", e);
                    return;
                }
            case 16:
                xm7 xm7Var = (xm7) ((ej4) obj).b;
                xm7Var.d.a(xm7Var.s);
                return;
            case 17:
                kdb kdbVar = (kdb) obj;
                if (kdbVar.M) {
                    kdbVar.M = false;
                    kdbVar.invalidate();
                    return;
                }
                return;
            case 18:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 19:
                ((ln7) obj).invalidateSelf();
                return;
            case 20:
                dp7 dp7Var = (dp7) obj;
                eb3 eb3Var = (eb3) dp7Var.a.get();
                if (eb3Var != null) {
                    int h = dp7Var.c.h();
                    fb3 fb3Var = eb3Var.a;
                    synchronized (fb3Var) {
                        int i4 = fb3Var.n;
                        if (i4 == 0 || fb3Var.e) {
                            if (i4 != h || fb3Var.o == null) {
                                fb3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (fb3Var.o == null) {
                                        Context context = fb3Var.a;
                                        String str = pjf.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = r1h.d(networkCountryIso);
                                                fb3Var.o = d;
                                            }
                                        }
                                        d = r1h.d(Locale.getDefault().getCountry());
                                        fb3Var.o = d;
                                    }
                                    fb3Var.l = fb3Var.c(h);
                                    fb3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (fb3Var.g > 0) {
                                        i2 = (int) (elapsedRealtime - fb3Var.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    fb3Var.e(fb3Var.i, i2, fb3Var.l);
                                    fb3Var.h = elapsedRealtime;
                                    fb3Var.i = 0L;
                                    fb3Var.k = 0L;
                                    fb3Var.j = 0L;
                                    mqa mqaVar = fb3Var.f;
                                    mqaVar.a.clear();
                                    mqaVar.c = -1;
                                    mqaVar.d = 0;
                                    mqaVar.e = 0;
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
            case 21:
                pm.J3(((kp7) ((ej4) obj).b).I1);
                return;
            case 22:
                ((pq7) obj).requestLayout();
                return;
            case 23:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 24:
                ((nq7) obj).l.setVisibility(4);
                return;
            case 25:
                ((xk3) obj).jumpDrawablesToCurrentState();
                return;
            case 26:
                wq7 wq7Var = (wq7) obj;
                wq7Var.y = null;
                wq7Var.m0(true);
                return;
            case 27:
                ((av6) obj).a(Boolean.FALSE);
                return;
            case 28:
                ((aa6) obj).setLoading(null);
                return;
            default:
                ((qv0) obj).a("");
                return;
        }
    }
}
