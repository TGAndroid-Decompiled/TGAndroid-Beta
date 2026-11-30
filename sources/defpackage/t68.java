package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class t68 implements Runnable {
    public final byte a;
    public final m88 b;

    public t68(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                m88Var.h0(true);
                return;
            case 1:
                m88Var.X0(false);
                ce7.e1().edit().putInt("taptostorysoundhint", ce7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                m88Var.T1.setVisibility(8);
                return;
            case 3:
                if (!m88Var.t0.H0) {
                    m88Var.j3 = null;
                    if (m88Var.r0 == null) {
                        jh5 jh5Var = new jh5(m88Var.getContext(), 3);
                        jh5Var.o(1.0f, -22.0f);
                        m88Var.r0 = jh5Var;
                        jh5Var.i(en2.o(en2.f(0.13f, -16777216, -1), 240));
                        jh5 jh5Var2 = m88Var.r0;
                        jh5Var2.V = false;
                        jh5Var2.u(sc6.M0(2131746118, null));
                        m88Var.r0.setPadding(gl.M(8.0f), 0, gl.M(8.0f), gl.M(1.0f));
                        s78 s78Var = m88Var.M0;
                        jh5 jh5Var3 = m88Var.r0;
                        if (m88Var.h2) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        s78Var.addView(jh5Var3, que.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    m88Var.r0.w();
                    kha.G(true);
                    return;
                }
                return;
            case 4:
                m88Var.K0();
                return;
            case 5:
                ((teb) m88Var.A1).b(true);
                return;
            case 6:
                m88Var.H0();
                return;
            case 7:
                m88Var.u3 = 0L;
                f78 f78Var = m88Var.L1;
                if (f78Var != null) {
                    f78Var.P(true);
                    m88Var.L1.K2();
                    m88Var.h0(true);
                    return;
                }
                return;
            case 8:
                Activity X = gl.X(m88Var.getContext());
                if (X != null) {
                    b48 b48Var = new b48(m88Var, X, (byte) 4);
                    cfb cfbVar = ((teb) m88Var.A1).d;
                    bfb bfbVar = cfbVar.A0;
                    if (bfbVar != null) {
                        z = bfbVar.release(b48Var);
                        cfbVar.A0 = null;
                    }
                    if (!z) {
                        gl.e3(b48Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                cfb cfbVar2 = ((teb) m88Var.A1).d;
                cfbVar2.i1 = false;
                cfbVar2.U();
                return;
            case 10:
                m88Var.E0(null);
                return;
            case 11:
                cfb cfbVar3 = m88Var.t0;
                if (cfbVar3 != null) {
                    cfbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                m88Var.D3 = true;
                m88Var.setActive(false);
                return;
        }
    }
}
