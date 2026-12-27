package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ip3 {
    public final zp3 a;

    public ip3(zp3 zp3Var) {
        this.a = zp3Var;
    }

    public final long a() {
        zp3 zp3Var = this.a;
        ro3 ro3Var = zp3Var.K3;
        if (ro3Var != null && (ro3Var.getFragment() instanceof u3e)) {
            return -((u3e) zp3Var.K3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        zp3 zp3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zp3Var.getParentActivity());
        dfa dfaVar = zp3Var.G0.h0;
        boolean z = dfaVar.R;
        df dfVar = alertDialog$Builder.a;
        if (z && dfaVar.O()) {
            dfVar.V = qo6.M0(2131751982, null);
            dfa dfaVar2 = zp3Var.G0.h0;
            if (dfaVar2.R) {
                arrayList = dfaVar2.z0;
            } else {
                arrayList = dfaVar2.y0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            dfVar.X = qo6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(qo6.M0(2131752024, null), new ve(this) {
                public final ip3 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(df dfVar2, int i2) {
                    byte b = r2;
                    ip3 ip3Var = this.b;
                    switch (b) {
                        case 0:
                            ip3Var.a.G0.h0.E();
                            return;
                        default:
                            zp3 zp3Var2 = ip3Var.a;
                            boolean O = zp3Var2.G0.h0.O();
                            gp3 gp3Var = zp3Var2.G0;
                            if (O) {
                                gp3Var.h0.E();
                                return;
                            }
                            dfa dfaVar3 = gp3Var.h0;
                            dfaVar3.n0.c();
                            dfaVar3.N.clear();
                            dfaVar3.f();
                            return;
                    }
                }
            });
        } else {
            dfVar.V = qo6.M0(2131751979, null);
            dfVar.X = qo6.M0(2131751984, null);
            alertDialog$Builder.j(qo6.M0(2131752022, null), new ve(this) {
                public final ip3 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(df dfVar2, int i2) {
                    byte b = r2;
                    ip3 ip3Var = this.b;
                    switch (b) {
                        case 0:
                            ip3Var.a.G0.h0.E();
                            return;
                        default:
                            zp3 zp3Var2 = ip3Var.a;
                            boolean O = zp3Var2.G0.h0.O();
                            gp3 gp3Var = zp3Var2.G0;
                            if (O) {
                                gp3Var.h0.E();
                                return;
                            }
                            dfa dfaVar3 = gp3Var.h0;
                            dfaVar3.n0.c();
                            dfaVar3.N.clear();
                            dfaVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        zp3Var.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, zp3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        gp3 gp3Var = this.a.G0;
        if (gp3Var != null) {
            tn9 tn9Var = gp3Var.j0;
            int i2 = gp3Var.X0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            tn9Var.b(i);
            gp3Var.X0 = gp3Var.h0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        zp3 zp3Var = this.a;
        if (zp3Var.G0.f0.getVisibility() == 0) {
            z2 = true;
        }
        if (zp3Var.o2 && zp3Var.p2) {
            gp3 gp3Var = zp3Var.G0;
            if (gp3Var.f0 != null) {
                if (!z && gp3Var.h0.b() == 0) {
                    zp3Var.G0.f0.e(false, z2);
                } else {
                    zp3Var.G0.f0.e(true, z2);
                }
            }
        }
        if (z && zp3Var.G0.h0.b() == 0) {
            gp3 gp3Var2 = zp3Var.G0;
            gp3Var2.j0.a();
            gp3Var2.e0.invalidate();
            gp3Var2.X0 = 0;
        }
    }
}
