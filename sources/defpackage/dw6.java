package defpackage;

import android.text.SpannableStringBuilder;
import android.util.Size;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.r;
import org.telegram.ui.TwoStepVerificationActivity;
public final class dw6 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public dw6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dw6.a():void");
    }

    private final void b() {
        dp9 dp9Var = (dp9) this.b;
        ls9 ls9Var = (ls9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        ns9 ns9Var = ls9Var.w;
        Iterator it = ls9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            os9 m = ns9Var.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (bt9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    kqb.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            bt9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        bt9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    kqb.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kqb.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (bt9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                kqb.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        bt9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    bt9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                kqb.d(pagetablecell, spannableStringBuilder2);
            }
        }
        ns9Var.invalidate();
        lo9 lo9Var = ls9Var.F;
        if (lo9Var != null && ls9Var.a != null) {
            lo9Var.a();
        }
        dp9Var.O2();
    }

    private final void c() {
        Size size;
        int i;
        boolean z;
        ou9 ou9Var = (ou9) this.b;
        boolean z2 = this.c;
        vt9 vt9Var = (vt9) this.d;
        if (!ou9Var.f) {
            return;
        }
        ou9Var.F = z2;
        if (z2) {
            size = ou9Var.c;
        } else {
            size = ou9Var.b;
        }
        ou9Var.a = size;
        if (z2) {
            i = ou9Var.l;
        } else {
            i = ou9Var.k;
        }
        ou9Var.j = i;
        if (z2) {
            z = ou9Var.o;
        } else {
            z = ou9Var.n;
        }
        ou9Var.m = z;
        yu9 yu9Var = ou9Var.N;
        if (yu9Var != null) {
            yu9Var.c = size;
            yu9Var.d = i;
            yu9Var.v();
            yu9Var.B = false;
            yu9Var.A = 0L;
        }
        ou9Var.Q = -1L;
        ou9Var.v0 = vt9Var;
        ju9 ju9Var = ou9Var.i;
        ju9Var.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void d() {
        int i;
        String str;
        bu9 bu9Var = (bu9) this.d;
        yv9 yv9Var = (yv9) ((mc9) this.b).b;
        int i2 = yv9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            rv9 rv9Var = bu9Var.a;
            tv9 tv9Var = bu9Var.c;
            sv9 sv9Var = bu9Var.b;
            yv9Var.t = rv9Var;
            yv9Var.u = sv9Var;
            yv9Var.v = tv9Var;
            yv9Var.w = bu9Var.e;
            if (rv9Var == rv9.a) {
                if (yv9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (bu9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            yv9Var.c0 = i;
            yv9Var.n();
            ju9 ju9Var = yv9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(rv9Var);
            sb.append(", mode=");
            sb.append(sv9Var);
            sb.append(", recording=");
            sb.append(bu9Var.d);
            sb.append(", fps=");
            sb.append((int) tv9Var.a);
            sb.append(", maxZoom=");
            sb.append(yv9Var.w);
            sb.append(", flash=");
            int i3 = yv9Var.c0;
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
            boolean z = this.c;
            sb.append(z);
            ju9Var.b(sb.toString());
            if (!z && !yv9Var.z) {
                return;
            }
            yv9Var.z = false;
            r rVar = (r) yv9Var.d.b;
            rVar.r0 = true;
            ef4.b("RoundVideo camera flip session ready: facing=" + rv9Var + ", elapsedMs=" + r.b(rVar));
            rVar.q();
            yv9Var.o();
        }
    }

    private final void e() {
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
        esa esaVar = (esa) this.b;
        boolean z = this.c;
        fd7 fd7Var = (fd7) this.d;
        gsa gsaVar = esaVar.a;
        if (z) {
            inputsimbinddiagnosticevent = esaVar.a("logout");
        } else {
            inputsimbinddiagnosticevent = null;
        }
        if (!z) {
            gsaVar.a();
            fd7Var.run();
            return;
        }
        gsaVar.g = true;
        gsaVar.c(inputsimbinddiagnosticevent);
        ts9 ts9Var = new ts9(gsaVar, new boolean[1], fd7Var, (byte) 26);
        if (ConnectionsManager.getInstance(gsaVar.a).getCurrentTime() >= gsaVar.f && gsaVar.i(ts9Var)) {
            Utilities.d.c(ts9Var, 5000L);
        } else {
            ts9Var.run();
        }
    }

    private final void f() {
        ((gg2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void g() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.d, this.c);
    }

    private final void h() {
        ((VideoCapturerDevice) this.b).lambda$init$4(this.c, (String) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dw6.run():void");
    }

    public dw6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
