package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class al3 {
    public final rl3 a;

    public al3(rl3 rl3Var) {
        this.a = rl3Var;
    }

    public final long a() {
        rl3 rl3Var = this.a;
        jk3 jk3Var = rl3Var.H3;
        if (jk3Var != null && (jk3Var.getFragment() instanceof r5c)) {
            return -((r5c) rl3Var.H3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        rl3 rl3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl3Var.getParentActivity());
        s2a s2aVar = rl3Var.D0.e0;
        boolean z = s2aVar.O;
        pd pdVar = alertDialog$Builder.a;
        if (z && s2aVar.O()) {
            pdVar.S = pf6.M0(2131752016, null);
            s2a s2aVar2 = rl3Var.D0.e0;
            if (s2aVar2.O) {
                arrayList = s2aVar2.w0;
            } else {
                arrayList = s2aVar2.v0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            pdVar.U = pf6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(pf6.M0(2131752058, null), new md(this) {
                public final al3 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(pd pdVar2, int i2) {
                    byte b = r2;
                    al3 al3Var = this.b;
                    switch (b) {
                        case 0:
                            al3Var.a.D0.e0.E();
                            return;
                        default:
                            rl3 rl3Var2 = al3Var.a;
                            boolean O = rl3Var2.D0.e0.O();
                            yk3 yk3Var = rl3Var2.D0;
                            if (O) {
                                yk3Var.e0.E();
                                return;
                            }
                            s2a s2aVar3 = yk3Var.e0;
                            s2aVar3.k0.c();
                            s2aVar3.K.clear();
                            s2aVar3.f();
                            return;
                    }
                }
            });
        } else {
            pdVar.S = pf6.M0(2131752013, null);
            pdVar.U = pf6.M0(2131752018, null);
            alertDialog$Builder.j(pf6.M0(2131752056, null), new md(this) {
                public final al3 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(pd pdVar2, int i2) {
                    byte b = r2;
                    al3 al3Var = this.b;
                    switch (b) {
                        case 0:
                            al3Var.a.D0.e0.E();
                            return;
                        default:
                            rl3 rl3Var2 = al3Var.a;
                            boolean O = rl3Var2.D0.e0.O();
                            yk3 yk3Var = rl3Var2.D0;
                            if (O) {
                                yk3Var.e0.E();
                                return;
                            }
                            s2a s2aVar3 = yk3Var.e0;
                            s2aVar3.k0.c();
                            s2aVar3.K.clear();
                            s2aVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        rl3Var.showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            vub.X(textView, xtb.q7, rl3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        yk3 yk3Var = this.a.D0;
        if (yk3Var != null) {
            qb9 qb9Var = yk3Var.g0;
            int i2 = yk3Var.V0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            qb9Var.b(i);
            yk3Var.V0 = yk3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        rl3 rl3Var = this.a;
        if (rl3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (rl3Var.l2 && rl3Var.m2) {
            yk3 yk3Var = rl3Var.D0;
            if (yk3Var.c0 != null) {
                if (!z && yk3Var.e0.b() == 0) {
                    rl3Var.D0.c0.e(false, z2);
                } else {
                    rl3Var.D0.c0.e(true, z2);
                }
            }
        }
        if (z && rl3Var.D0.e0.b() == 0) {
            yk3 yk3Var2 = rl3Var.D0;
            yk3Var2.g0.a();
            yk3Var2.b0.invalidate();
            yk3Var2.V0 = 0;
        }
    }
}
