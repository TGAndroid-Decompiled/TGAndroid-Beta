package defpackage;

import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.util.Size;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.s;
public final class kz6 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public kz6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz6.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz6.b():void");
    }

    private final void c() {
        fs9 fs9Var = (fs9) this.b;
        ov9 ov9Var = (ov9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        qv9 qv9Var = ov9Var.w;
        Iterator it = ov9Var.L.iterator();
        while (it.hasNext()) {
            ikc ikcVar = (ikc) it.next();
            rv9 m = qv9Var.m(ikcVar);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (dw9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    dhe.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            dw9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        dw9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    dhe.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(dhe.h(ikcVar));
                if (spannableStringBuilder2.length() <= 0 || (dw9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                dhe.l(ikcVar, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        dw9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    dw9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                dhe.d(ikcVar, spannableStringBuilder2);
            }
        }
        qv9Var.invalidate();
        nr9 nr9Var = ov9Var.I;
        if (nr9Var != null && ov9Var.a != null) {
            nr9Var.a();
        }
        fs9Var.R2();
    }

    private final void d() {
        Size size;
        int i;
        boolean z;
        yx9 yx9Var = (yx9) this.b;
        boolean z2 = this.c;
        yw9 yw9Var = (yw9) this.d;
        if (!yx9Var.p) {
            return;
        }
        if (!yx9Var.l0 && z2 != yx9Var.P && yx9Var.Y0 && yx9Var.O0 && yx9Var.M0 > 0 && yx9Var.P0 > 0) {
            yx9Var.O0 = false;
            yx9Var.d0 = SystemClock.elapsedRealtimeNanos();
            yx9Var.i0 = yx9Var.P;
        }
        yx9Var.P = z2;
        if (z2) {
            size = yx9Var.m;
        } else {
            size = yx9Var.l;
        }
        yx9Var.k = size;
        if (z2) {
            i = yx9Var.v;
        } else {
            i = yx9Var.u;
        }
        yx9Var.t = i;
        if (z2) {
            z = yx9Var.y;
        } else {
            z = yx9Var.x;
        }
        yx9Var.w = z;
        hy9 hy9Var = yx9Var.X;
        if (hy9Var != null) {
            hy9Var.D(size, i);
        }
        yx9Var.t0 = -1L;
        yx9Var.a1 = yw9Var;
        lx9 lx9Var = yx9Var.s;
        lx9Var.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void e() {
        long cameraFlipElapsedMs;
        fx9 fx9Var = (fx9) this.d;
        iz9 iz9Var = (iz9) ((v87) this.b).b;
        if (!iz9Var.r()) {
            cz9 cz9Var = fx9Var.a;
            ez9 ez9Var = fx9Var.c;
            dz9 dz9Var = fx9Var.b;
            iz9Var.v = cz9Var;
            iz9Var.w = dz9Var;
            iz9Var.x = ez9Var;
            iz9Var.y = fx9Var.e;
            iz9Var.h0 = fx9Var.f;
            iz9Var.I();
            iz9Var.u();
            lx9 lx9Var = iz9Var.o;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(cz9Var);
            sb.append(", mode=");
            sb.append(dz9Var);
            sb.append(", recording=");
            sb.append(fx9Var.d);
            sb.append(", fps=");
            sb.append((int) ez9Var.a);
            sb.append(", maxZoom=");
            sb.append(iz9Var.y);
            sb.append(", flash=");
            sb.append(y69.z(iz9Var.m0));
            sb.append(", switch=");
            boolean z = this.c;
            sb.append(z);
            lx9Var.b(sb.toString());
            if (!z && !iz9Var.D) {
                return;
            }
            iz9Var.D = false;
            if (iz9Var.A && iz9Var.l0 == 3 && iz9Var.m0 != 1) {
                iz9Var.z = true;
                iz9Var.a();
            }
            iz9Var.A = false;
            s sVar = (s) iz9Var.d.a;
            sVar.u0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(cz9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            ug4.b(sb2.toString());
            sVar.B();
            iz9Var.v();
        }
    }

    private final void f() {
        eac eacVar;
        yua yuaVar = (yua) this.b;
        boolean z = this.c;
        y57 y57Var = (y57) this.d;
        ava avaVar = yuaVar.R;
        if (z) {
            eacVar = yuaVar.j("logout");
        } else {
            eacVar = null;
        }
        if (!z) {
            avaVar.b();
            y57Var.run();
            return;
        }
        avaVar.g = true;
        avaVar.d(eacVar);
        uka ukaVar = new uka(avaVar, new boolean[1], y57Var, (byte) 10);
        if (ConnectionsManager.getInstance(avaVar.a).getCurrentTime() >= avaVar.f && avaVar.k(ukaVar)) {
            Utilities.d.c(ukaVar, 5000L);
        } else {
            ukaVar.run();
        }
    }

    private final void g() {
        yua yuaVar = (yua) this.b;
        yuaVar.J = null;
        yuaVar.d((String) this.d, this.c);
    }

    private final void h() {
        ((nbf) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((b15) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz6.run():void");
    }

    public kz6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
