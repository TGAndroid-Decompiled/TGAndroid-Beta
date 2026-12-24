package defpackage;

import android.util.Size;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class kz6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public kz6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz6.a():void");
    }

    private final void b() {
        gt9 gt9Var = (gt9) this.d;
        gt9Var.f.s3(true);
        ut9.k((e) this.c, this.b, new rt9(gt9Var, (byte) 2));
    }

    private final void c() {
        Size size;
        int i;
        boolean z;
        ty9 ty9Var = (ty9) this.c;
        boolean z2 = this.b;
        by9 by9Var = (by9) this.d;
        if (!ty9Var.f) {
            return;
        }
        ty9Var.F = z2;
        if (z2) {
            size = ty9Var.c;
        } else {
            size = ty9Var.b;
        }
        ty9Var.a = size;
        if (z2) {
            i = ty9Var.l;
        } else {
            i = ty9Var.k;
        }
        ty9Var.j = i;
        if (z2) {
            z = ty9Var.o;
        } else {
            z = ty9Var.n;
        }
        ty9Var.m = z;
        dz9 dz9Var = ty9Var.N;
        if (dz9Var != null) {
            dz9Var.c = size;
            dz9Var.d = i;
            dz9Var.v();
            dz9Var.B = false;
            dz9Var.A = 0L;
        }
        ty9Var.Q = -1L;
        ty9Var.v0 = by9Var;
        oy9 oy9Var = ty9Var.i;
        oy9Var.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void d() {
        int i;
        String str;
        long cameraFlipElapsedMs;
        hy9 hy9Var = (hy9) this.d;
        c0a c0aVar = (c0a) ((k59) this.c).b;
        int i2 = c0aVar.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            vz9 vz9Var = hy9Var.a;
            xz9 xz9Var = hy9Var.c;
            wz9 wz9Var = hy9Var.b;
            c0aVar.t = vz9Var;
            c0aVar.u = wz9Var;
            c0aVar.v = xz9Var;
            c0aVar.w = hy9Var.e;
            if (vz9Var == vz9.a) {
                if (c0aVar.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (hy9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            c0aVar.c0 = i;
            c0aVar.n();
            oy9 oy9Var = c0aVar.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(vz9Var);
            sb.append(", mode=");
            sb.append(wz9Var);
            sb.append(", recording=");
            sb.append(hy9Var.d);
            sb.append(", fps=");
            sb.append((int) xz9Var.a);
            sb.append(", maxZoom=");
            sb.append(c0aVar.w);
            sb.append(", flash=");
            int i3 = c0aVar.c0;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        str = "null";
                    } else {
                        str = "SCREEN";
                    }
                } else {
                    str = "TORCH";
                }
            } else {
                str = "NONE";
            }
            sb.append(str);
            sb.append(", switch=");
            boolean z = this.b;
            sb.append(z);
            oy9Var.b(sb.toString());
            if (!z && !c0aVar.z) {
                return;
            }
            c0aVar.z = false;
            r rVar = (r) c0aVar.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(vz9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            zf4.b(sb2.toString());
            rVar.q();
            c0aVar.o();
        }
    }

    private final void e() {
        uk5 uk5Var = (uk5) this.c;
        ay9 ay9Var = (ay9) this.d;
        if (this.b) {
            pk7.u1(uk5Var.a).n0(true);
            ay9Var.run();
        } else {
            e T = LaunchActivity.T();
            if (T == null) {
                return;
            }
            T.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(3)));
        }
        uk5Var.dismiss();
    }

    private final void f() {
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
        swa swaVar = (swa) this.c;
        boolean z = this.b;
        uf7 uf7Var = (uf7) this.d;
        uwa uwaVar = swaVar.O;
        if (z) {
            inputsimbinddiagnosticevent = swaVar.j("logout");
        } else {
            inputsimbinddiagnosticevent = null;
        }
        if (!z) {
            uwaVar.b();
            uf7Var.run();
            return;
        }
        uwaVar.g = true;
        uwaVar.d(inputsimbinddiagnosticevent);
        dra draVar = new dra(uwaVar, new boolean[1], uf7Var, (byte) 7);
        if (ConnectionsManager.getInstance(uwaVar.a).getCurrentTime() >= uwaVar.f && uwaVar.k(draVar)) {
            Utilities.d.c(draVar, 5000L);
        } else {
            draVar.run();
        }
    }

    private final void g() {
        swa swaVar = (swa) this.c;
        swaVar.G = null;
        swaVar.d((String) this.d, this.b);
    }

    private final void h() {
        ((vpc) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void i() {
        ((f05) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void j() {
        ((xg2) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz6.run():void");
    }

    public kz6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
