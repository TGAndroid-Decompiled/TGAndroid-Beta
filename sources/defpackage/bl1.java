package defpackage;
public final class bl1 implements Runnable {
    public final byte a;
    public final ll1 b;

    public bl1(ll1 ll1Var, byte b) {
        this.a = b;
        this.b = ll1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ll1 ll1Var = this.b;
        switch (b) {
            case 0:
                ll1Var.s0(true);
                return;
            case 1:
                ll1Var.y = null;
                ll1Var.H = null;
                ll1Var.p0 = null;
                ll1Var.q0 = null;
                ll1Var.s0 = null;
                ll1Var.r0 = null;
                ll1Var.t0 = 0.0d;
                ll1Var.p0(false, true);
                ll1Var.e.m(null, null, ll1Var.s, null);
                ll1Var.h.setAnimation(ll1Var.N);
                ll1Var.N.I(0);
                return;
            case 2:
                ll1Var.n0 = true;
                ll1Var.t0();
                return;
            case 3:
                ll1Var.s0(false);
                dyc dycVar = ll1Var.x0;
                if (dycVar != null) {
                    dycVar.a(ll1Var, Long.valueOf(ll1Var.m0));
                    return;
                }
                return;
            case 4:
                ll1Var.s0(false);
                dyc dycVar2 = ll1Var.x0;
                if (dycVar2 != null) {
                    dycVar2.a(ll1Var, Long.valueOf(ll1Var.m0));
                    return;
                }
                return;
            default:
                ll1Var.n0 = true;
                if (ll1Var.x.length() > 0) {
                    ll1Var.j0(ll1Var.x.getText().toString());
                }
                ll1Var.t0();
                return;
        }
    }
}
