package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class np3 {
    public final eq3 a;

    public np3(eq3 eq3Var) {
        this.a = eq3Var;
    }

    public final long a() {
        eq3 eq3Var = this.a;
        wo3 wo3Var = eq3Var.K3;
        if (wo3Var != null && (wo3Var.getFragment() instanceof gjc)) {
            return -((gjc) eq3Var.K3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        eq3 eq3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eq3Var.getParentActivity());
        lea leaVar = eq3Var.G0.h0;
        boolean z = leaVar.R;
        ef efVar = alertDialog$Builder.a;
        if (z && leaVar.O()) {
            efVar.V = uo6.M0(2131751982, null);
            lea leaVar2 = eq3Var.G0.h0;
            if (leaVar2.R) {
                arrayList = leaVar2.z0;
            } else {
                arrayList = leaVar2.y0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            efVar.X = uo6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(uo6.M0(2131752024, null), new we(this) {
                public final np3 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i2) {
                    byte b = r2;
                    np3 np3Var = this.b;
                    switch (b) {
                        case 0:
                            np3Var.a.G0.h0.E();
                            return;
                        default:
                            eq3 eq3Var2 = np3Var.a;
                            boolean O = eq3Var2.G0.h0.O();
                            lp3 lp3Var = eq3Var2.G0;
                            if (O) {
                                lp3Var.h0.E();
                                return;
                            }
                            lea leaVar3 = lp3Var.h0;
                            leaVar3.n0.c();
                            leaVar3.N.clear();
                            leaVar3.f();
                            return;
                    }
                }
            });
        } else {
            efVar.V = uo6.M0(2131751979, null);
            efVar.X = uo6.M0(2131751984, null);
            alertDialog$Builder.j(uo6.M0(2131752022, null), new we(this) {
                public final np3 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i2) {
                    byte b = r2;
                    np3 np3Var = this.b;
                    switch (b) {
                        case 0:
                            np3Var.a.G0.h0.E();
                            return;
                        default:
                            eq3 eq3Var2 = np3Var.a;
                            boolean O = eq3Var2.G0.h0.O();
                            lp3 lp3Var = eq3Var2.G0;
                            if (O) {
                                lp3Var.h0.E();
                                return;
                            }
                            lea leaVar3 = lp3Var.h0;
                            leaVar3.n0.c();
                            leaVar3.N.clear();
                            leaVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        eq3Var.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, eq3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        lp3 lp3Var = this.a.G0;
        if (lp3Var != null) {
            zm9 zm9Var = lp3Var.j0;
            int i2 = lp3Var.X0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            zm9Var.b(i);
            lp3Var.X0 = lp3Var.h0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        eq3 eq3Var = this.a;
        if (eq3Var.G0.f0.getVisibility() == 0) {
            z2 = true;
        }
        if (eq3Var.o2 && eq3Var.p2) {
            lp3 lp3Var = eq3Var.G0;
            if (lp3Var.f0 != null) {
                if (!z && lp3Var.h0.b() == 0) {
                    eq3Var.G0.f0.e(false, z2);
                } else {
                    eq3Var.G0.f0.e(true, z2);
                }
            }
        }
        if (z && eq3Var.G0.h0.b() == 0) {
            lp3 lp3Var2 = eq3Var.G0;
            lp3Var2.j0.a();
            lp3Var2.e0.invalidate();
            lp3Var2.X0 = 0;
        }
    }
}
