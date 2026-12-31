package defpackage;

import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.util.Size;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.s;
public final class pv6 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public pv6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv6.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv6.b():void");
    }

    private final void c() {
        om9 om9Var = (om9) this.b;
        tp9 tp9Var = (tp9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        vp9 vp9Var = tp9Var.w;
        Iterator it = tp9Var.L.iterator();
        while (it.hasNext()) {
            kmc kmcVar = (kmc) it.next();
            wp9 m = vp9Var.m(kmcVar);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (eq9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    gqe.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            eq9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        eq9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    gqe.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(gqe.h(kmcVar));
                if (spannableStringBuilder2.length() <= 0 || (eq9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                gqe.l(kmcVar, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        eq9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    eq9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                gqe.d(kmcVar, spannableStringBuilder2);
            }
        }
        vp9Var.invalidate();
        wl9 wl9Var = tp9Var.I;
        if (wl9Var != null && tp9Var.a != null) {
            wl9Var.a();
        }
        om9Var.R2();
    }

    private final void d() {
        Size size;
        int i;
        boolean z;
        zr9 zr9Var = (zr9) this.b;
        boolean z2 = this.c;
        zq9 zq9Var = (zq9) this.d;
        if (!zr9Var.p) {
            return;
        }
        if (!zr9Var.l0 && z2 != zr9Var.P && zr9Var.Y0 && zr9Var.O0 && zr9Var.M0 > 0 && zr9Var.P0 > 0) {
            zr9Var.O0 = false;
            zr9Var.d0 = SystemClock.elapsedRealtimeNanos();
            zr9Var.i0 = zr9Var.P;
        }
        zr9Var.P = z2;
        if (z2) {
            size = zr9Var.m;
        } else {
            size = zr9Var.l;
        }
        zr9Var.k = size;
        if (z2) {
            i = zr9Var.v;
        } else {
            i = zr9Var.u;
        }
        zr9Var.t = i;
        if (z2) {
            z = zr9Var.y;
        } else {
            z = zr9Var.x;
        }
        zr9Var.w = z;
        is9 is9Var = zr9Var.X;
        if (is9Var != null) {
            is9Var.D(size, i);
        }
        zr9Var.t0 = -1L;
        zr9Var.a1 = zq9Var;
        mr9 mr9Var = zr9Var.s;
        mr9Var.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void e() {
        long cameraFlipElapsedMs;
        gr9 gr9Var = (gr9) this.d;
        kt9 kt9Var = (kt9) ((g88) this.b).b;
        if (!kt9Var.r()) {
            et9 et9Var = gr9Var.a;
            gt9 gt9Var = gr9Var.c;
            ft9 ft9Var = gr9Var.b;
            kt9Var.v = et9Var;
            kt9Var.w = ft9Var;
            kt9Var.x = gt9Var;
            kt9Var.y = gr9Var.e;
            kt9Var.h0 = gr9Var.f;
            kt9Var.I();
            kt9Var.u();
            mr9 mr9Var = kt9Var.o;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(et9Var);
            sb.append(", mode=");
            sb.append(ft9Var);
            sb.append(", recording=");
            sb.append(gr9Var.d);
            sb.append(", fps=");
            sb.append((int) gt9Var.a);
            sb.append(", maxZoom=");
            sb.append(kt9Var.y);
            sb.append(", flash=");
            sb.append(dd8.z(kt9Var.m0));
            sb.append(", switch=");
            boolean z = this.c;
            sb.append(z);
            mr9Var.b(sb.toString());
            if (!z && !kt9Var.D) {
                return;
            }
            kt9Var.D = false;
            if (kt9Var.A && kt9Var.l0 == 3 && kt9Var.m0 != 1) {
                kt9Var.z = true;
                kt9Var.a();
            }
            kt9Var.A = false;
            s sVar = (s) kt9Var.d.b;
            sVar.u0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(et9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            qe4.b(sb2.toString());
            sVar.B();
            kt9Var.v();
        }
    }

    private final void f() {
        g6c g6cVar;
        hoa hoaVar = (hoa) this.b;
        boolean z = this.c;
        a27 a27Var = (a27) this.d;
        joa joaVar = hoaVar.R;
        if (z) {
            g6cVar = hoaVar.j("logout");
        } else {
            g6cVar = null;
        }
        if (!z) {
            joaVar.b();
            a27Var.run();
            return;
        }
        joaVar.g = true;
        joaVar.d(g6cVar);
        lea leaVar = new lea(joaVar, new boolean[1], a27Var, (byte) 10);
        if (ConnectionsManager.getInstance(joaVar.a).getCurrentTime() >= joaVar.e && joaVar.k(leaVar)) {
            Utilities.d.c(leaVar, 5000L);
        } else {
            leaVar.run();
        }
    }

    private final void g() {
        hoa hoaVar = (hoa) this.b;
        hoaVar.J = null;
        hoaVar.d((String) this.d, this.c);
    }

    private final void h() {
        ((rjf) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((ly4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv6.run():void");
    }

    public pv6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
