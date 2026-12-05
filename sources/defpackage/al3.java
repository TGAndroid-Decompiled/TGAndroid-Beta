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
        if (jk3Var != null && (jk3Var.getFragment() instanceof f7c)) {
            return -((f7c) rl3Var.H3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        rl3 rl3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl3Var.getParentActivity());
        z3a z3aVar = rl3Var.D0.e0;
        boolean z = z3aVar.O;
        qd qdVar = alertDialog$Builder.a;
        if (z && z3aVar.O()) {
            qdVar.S = ag6.M0(2131752016, null);
            z3a z3aVar2 = rl3Var.D0.e0;
            if (z3aVar2.O) {
                arrayList = z3aVar2.w0;
            } else {
                arrayList = z3aVar2.v0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            qdVar.U = ag6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(ag6.M0(2131752058, null), new nd(this) {
                public final al3 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(qd qdVar2, int i2) {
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
                            z3a z3aVar3 = yk3Var.e0;
                            z3aVar3.k0.c();
                            z3aVar3.K.clear();
                            z3aVar3.f();
                            return;
                    }
                }
            });
        } else {
            qdVar.S = ag6.M0(2131752013, null);
            qdVar.U = ag6.M0(2131752018, null);
            alertDialog$Builder.j(ag6.M0(2131752056, null), new nd(this) {
                public final al3 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(qd qdVar2, int i2) {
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
                            z3a z3aVar3 = yk3Var.e0;
                            z3aVar3.k0.c();
                            z3aVar3.K.clear();
                            z3aVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        rl3Var.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            jwb.X(textView, lvb.q7, rl3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        yk3 yk3Var = this.a.D0;
        if (yk3Var != null) {
            yc9 yc9Var = yk3Var.g0;
            int i2 = yk3Var.V0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            yc9Var.b(i);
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
