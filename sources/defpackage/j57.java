package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.tgnet.TLRPC;
public final class j57 implements Runnable {
    public final byte a;
    public final Object b;

    public j57(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        g9b g9bVar;
        int i2;
        String d;
        TelephonyManager telephonyManager;
        byte b = this.a;
        int i3 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                um7 um7Var = (um7) obj;
                if (um7Var != null) {
                    um7Var.a(null);
                    return;
                }
                return;
            case 1:
                j38.e().k(302, 0, (TLRPC.Document) obj, 7);
                return;
            case 2:
                ((r77) obj).n = -1;
                return;
            case 3:
                pe7 pe7Var = (pe7) obj;
                pe7Var.f();
                pe7Var.e(true);
                return;
            case 4:
                final mf7 mf7Var = (mf7) obj;
                boolean z = mf7Var.N;
                boolean z2 = !z;
                lb8 lb8Var = mf7Var.e;
                lf7 lf7Var = mf7Var.b;
                if (lf7Var != null && lb8Var != null) {
                    if (mf7Var.Q && (g9bVar = mf7Var.P) != null && g9bVar.f && !z) {
                        mf7Var.T = 0;
                        return;
                    }
                    boolean g = mf7Var.g();
                    if (!z) {
                        f = (-mf7Var.s) - cn.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = lf7Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - lb8Var.h) + mf7Var.s;
                        if (computeVerticalScrollRange <= 0 && mf7Var.f.K() > 0 && (i = mf7Var.T) < 3) {
                            mf7Var.T = i + 1;
                            mf7Var.o(true);
                            return;
                        }
                    }
                    mf7Var.T = 0;
                    float f2 = mf7Var.w;
                    final float f3 = 0.0f;
                    if (g) {
                        max = -Math.max(0.0f, f2 - f);
                    } else {
                        max = Math.max(0.0f, f2 - f) + (-f2);
                    }
                    if (!z && !g) {
                        max += lf7Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    g9b g9bVar2 = mf7Var.P;
                    if (g9bVar2 != null) {
                        g9bVar2.d();
                    }
                    mf7Var.Q = z2;
                    final float translationY = lf7Var.getTranslationY();
                    final float f5 = mf7Var.R;
                    if (!z) {
                        f3 = 1.0f;
                    }
                    if (translationY == f4) {
                        mf7Var.P = null;
                        if (z) {
                            i3 = 0;
                        }
                        num = Integer.valueOf(i3);
                        if (mf7Var.S && !z) {
                            mf7Var.S = false;
                            lf7Var.setLayoutManager(mf7Var.getNeededLayoutManager());
                            mf7Var.N = true;
                            mf7Var.o(true);
                        }
                    } else {
                        g9b g9bVar3 = new g9b(new tt4(translationY));
                        h9b h9bVar = new h9b(f4);
                        h9bVar.a(1.0f);
                        h9bVar.b(550.0f);
                        g9bVar3.m = h9bVar;
                        mf7Var.P = g9bVar3;
                        g9bVar3.b(new mz3() {
                            @Override
                            public final void a(g9b g9bVar4, float f6, float f7) {
                                mf7 mf7Var2 = mf7.this;
                                mf7Var2.b.setTranslationY(f6);
                                mf7Var2.i();
                                float f8 = translationY;
                                mf7Var2.R = cn.V1(f5, f3, (f6 - f8) / (f4 - f8));
                            }
                        });
                        if (!z) {
                            mf7Var.P.a(new gb6(mf7Var, z2, (byte) 2));
                        }
                        mf7Var.P.a(new Object());
                        mf7Var.P.h();
                    }
                    if (num != null && mf7Var.getVisibility() != num.intValue()) {
                        mf7Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                mf7Var.T = 0;
                return;
            case 5:
                ((hh7) obj).setVisibility(8);
                return;
            case 6:
                pd8 pd8Var = (pd8) obj;
                pd8Var.C0 = true;
                pd8Var.s();
                return;
            case 7:
                ((aj7) ((mh7) obj).T).n.f();
                return;
            case 8:
                ((ij7) obj).a();
                return;
            case 9:
                cn.I3(((tk7) obj).o1);
                return;
            case 10:
                ((hq1) obj).run();
                return;
            case 11:
                hpb hpbVar = ((tq7) obj).H;
                if (hpbVar != null) {
                    hpbVar.p(3, true);
                    return;
                }
                return;
            case 12:
                ((hj2) obj).a(null);
                return;
            case 13:
                ((fv7) obj).invalidateSelf();
                return;
            case 14:
                try {
                    ((fx7) obj).c.N(q2e.p());
                    return;
                } catch (Exception e) {
                    j3e.e("MultiInputVG", "Error releasing GlObjectsProvider", e);
                    return;
                }
            case 15:
                fx7 fx7Var = (fx7) ((lo4) obj).b;
                fx7Var.d.a(fx7Var.s);
                return;
            case 16:
                oub oubVar = (oub) obj;
                if (oubVar.M) {
                    oubVar.M = false;
                    oubVar.invalidate();
                    return;
                }
                return;
            case 17:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 18:
                ((tx7) obj).invalidateSelf();
                return;
            case 19:
                nz7 nz7Var = (nz7) obj;
                xf3 xf3Var = (xf3) nz7Var.a.get();
                if (xf3Var != null) {
                    int h = nz7Var.c.h();
                    yf3 yf3Var = xf3Var.a;
                    synchronized (yf3Var) {
                        int i4 = yf3Var.n;
                        if (i4 == 0 || yf3Var.e) {
                            if (i4 != h || yf3Var.o == null) {
                                yf3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (yf3Var.o == null) {
                                        Context context = yf3Var.a;
                                        String str = ayc.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = mge.d(networkCountryIso);
                                                yf3Var.o = d;
                                            }
                                        }
                                        d = mge.d(Locale.getDefault().getCountry());
                                        yf3Var.o = d;
                                    }
                                    yf3Var.l = yf3Var.c(h);
                                    yf3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (yf3Var.g > 0) {
                                        i2 = (int) (elapsedRealtime - yf3Var.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    yf3Var.e(yf3Var.i, i2, yf3Var.l);
                                    yf3Var.h = elapsedRealtime;
                                    yf3Var.i = 0L;
                                    yf3Var.k = 0L;
                                    yf3Var.j = 0L;
                                    s6b s6bVar = yf3Var.f;
                                    s6bVar.a.clear();
                                    s6bVar.c = -1;
                                    s6bVar.d = 0;
                                    s6bVar.e = 0;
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
            case 20:
                cn.I3(((vz7) ((lo4) obj).b).I1);
                return;
            case 21:
                ((a18) obj).requestLayout();
                return;
            case 22:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 23:
                ((y08) obj).l.setVisibility(4);
                return;
            case 24:
                ((tp3) obj).jumpDrawablesToCurrentState();
                return;
            case 25:
                i18 i18Var = (i18) obj;
                i18Var.y = null;
                i18Var.m0(true);
                return;
            case 26:
                ((n18) obj).a(Boolean.FALSE);
                return;
            case 27:
                ((vj6) obj).setLoading(null);
                return;
            case 28:
                ((j28) obj).c();
                return;
            default:
                ((gx0) obj).a("");
                return;
        }
    }
}
