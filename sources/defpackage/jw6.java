package defpackage;

import android.text.SpannableStringBuilder;
import android.util.Size;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.r;
import org.telegram.ui.TwoStepVerificationActivity;
public final class jw6 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public jw6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw6.a():void");
    }

    private final void b() {
        op9 op9Var = (op9) this.b;
        ws9 ws9Var = (ws9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        ys9 ys9Var = ws9Var.w;
        Iterator it = ws9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            zs9 m = ys9Var.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (mt9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    sqb.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            mt9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        mt9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    sqb.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sqb.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (mt9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                sqb.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        mt9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    mt9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                sqb.d(pagetablecell, spannableStringBuilder2);
            }
        }
        ys9Var.invalidate();
        wo9 wo9Var = ws9Var.F;
        if (wo9Var != null && ws9Var.a != null) {
            wo9Var.a();
        }
        op9Var.P2();
    }

    private final void c() {
        Size size;
        int i;
        boolean z;
        zu9 zu9Var = (zu9) this.b;
        boolean z2 = this.c;
        gu9 gu9Var = (gu9) this.d;
        if (!zu9Var.f) {
            return;
        }
        zu9Var.F = z2;
        if (z2) {
            size = zu9Var.c;
        } else {
            size = zu9Var.b;
        }
        zu9Var.a = size;
        if (z2) {
            i = zu9Var.l;
        } else {
            i = zu9Var.k;
        }
        zu9Var.j = i;
        if (z2) {
            z = zu9Var.o;
        } else {
            z = zu9Var.n;
        }
        zu9Var.m = z;
        jv9 jv9Var = zu9Var.N;
        if (jv9Var != null) {
            jv9Var.c = size;
            jv9Var.d = i;
            jv9Var.v();
            jv9Var.B = false;
            jv9Var.A = 0L;
        }
        zu9Var.Q = -1L;
        zu9Var.v0 = gu9Var;
        uu9 uu9Var = zu9Var.i;
        uu9Var.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void d() {
        int i;
        String str;
        long cameraFlipElapsedMs;
        mu9 mu9Var = (mu9) this.d;
        jw9 jw9Var = (jw9) ((sg9) this.b).b;
        int i2 = jw9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            cw9 cw9Var = mu9Var.a;
            ew9 ew9Var = mu9Var.c;
            dw9 dw9Var = mu9Var.b;
            jw9Var.t = cw9Var;
            jw9Var.u = dw9Var;
            jw9Var.v = ew9Var;
            jw9Var.w = mu9Var.e;
            if (cw9Var == cw9.a) {
                if (jw9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (mu9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            jw9Var.c0 = i;
            jw9Var.n();
            uu9 uu9Var = jw9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(cw9Var);
            sb.append(", mode=");
            sb.append(dw9Var);
            sb.append(", recording=");
            sb.append(mu9Var.d);
            sb.append(", fps=");
            sb.append((int) ew9Var.a);
            sb.append(", maxZoom=");
            sb.append(jw9Var.w);
            sb.append(", flash=");
            int i3 = jw9Var.c0;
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
            uu9Var.b(sb.toString());
            if (!z && !jw9Var.z) {
                return;
            }
            jw9Var.z = false;
            r rVar = (r) jw9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(cw9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            if4.b(sb2.toString());
            rVar.q();
            jw9Var.o();
        }
    }

    private final void e() {
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
        rsa rsaVar = (rsa) this.b;
        boolean z = this.c;
        od7 od7Var = (od7) this.d;
        tsa tsaVar = rsaVar.a;
        if (z) {
            inputsimbinddiagnosticevent = rsaVar.a("logout");
        } else {
            inputsimbinddiagnosticevent = null;
        }
        if (!z) {
            tsaVar.a();
            od7Var.run();
            return;
        }
        tsaVar.g = true;
        tsaVar.c(inputsimbinddiagnosticevent);
        et9 et9Var = new et9(tsaVar, new boolean[1], od7Var, (byte) 26);
        if (ConnectionsManager.getInstance(tsaVar.a).getCurrentTime() >= tsaVar.f && tsaVar.i(et9Var)) {
            Utilities.d.c(et9Var, 5000L);
        } else {
            et9Var.run();
        }
    }

    private final void f() {
        ((fkc) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void g() {
        ((gz4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((lg2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.d, this.c);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw6.run():void");
    }

    public jw6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
