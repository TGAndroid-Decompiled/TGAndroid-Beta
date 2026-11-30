package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class oj3 {
    public final gk3 a;

    public oj3(gk3 gk3Var) {
        this.a = gk3Var;
    }

    public final long a() {
        gk3 gk3Var = this.a;
        xi3 xi3Var = gk3Var.H3;
        if (xi3Var != null && (xi3Var.getFragment() instanceof r3c)) {
            return -((r3c) gk3Var.H3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        gk3 gk3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gk3Var.getParentActivity());
        z0a z0aVar = gk3Var.D0.e0;
        boolean z = z0aVar.O;
        id idVar = alertDialog$Builder.a;
        if (z && z0aVar.O()) {
            idVar.S = xd6.M0(2131752016, null);
            z0a z0aVar2 = gk3Var.D0.e0;
            if (z0aVar2.O) {
                arrayList = z0aVar2.w0;
            } else {
                arrayList = z0aVar2.v0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            idVar.U = xd6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(xd6.M0(2131752058, null), new fd(this) {
                public final oj3 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(id idVar2, int i2) {
                    byte b = r2;
                    oj3 oj3Var = this.b;
                    switch (b) {
                        case 0:
                            oj3Var.a.D0.e0.E();
                            return;
                        default:
                            gk3 gk3Var2 = oj3Var.a;
                            boolean O = gk3Var2.D0.e0.O();
                            mj3 mj3Var = gk3Var2.D0;
                            if (O) {
                                mj3Var.e0.E();
                                return;
                            }
                            z0a z0aVar3 = mj3Var.e0;
                            z0aVar3.k0.c();
                            z0aVar3.K.clear();
                            z0aVar3.f();
                            return;
                    }
                }
            });
        } else {
            idVar.S = xd6.M0(2131752013, null);
            idVar.U = xd6.M0(2131752018, null);
            alertDialog$Builder.j(xd6.M0(2131752056, null), new fd(this) {
                public final oj3 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(id idVar2, int i2) {
                    byte b = r2;
                    oj3 oj3Var = this.b;
                    switch (b) {
                        case 0:
                            oj3Var.a.D0.e0.E();
                            return;
                        default:
                            gk3 gk3Var2 = oj3Var.a;
                            boolean O = gk3Var2.D0.e0.O();
                            mj3 mj3Var = gk3Var2.D0;
                            if (O) {
                                mj3Var.e0.E();
                                return;
                            }
                            z0a z0aVar3 = mj3Var.e0;
                            z0aVar3.k0.c();
                            z0aVar3.K.clear();
                            z0aVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        gk3Var.showDialog(idVar);
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, gk3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        mj3 mj3Var = this.a.D0;
        if (mj3Var != null) {
            w99 w99Var = mj3Var.g0;
            int i2 = mj3Var.V0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            w99Var.b(i);
            mj3Var.V0 = mj3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        gk3 gk3Var = this.a;
        if (gk3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (gk3Var.l2 && gk3Var.m2) {
            mj3 mj3Var = gk3Var.D0;
            if (mj3Var.c0 != null) {
                if (!z && mj3Var.e0.b() == 0) {
                    gk3Var.D0.c0.e(false, z2);
                } else {
                    gk3Var.D0.c0.e(true, z2);
                }
            }
        }
        if (z && gk3Var.D0.e0.b() == 0) {
            mj3 mj3Var2 = gk3Var.D0;
            mj3Var2.g0.a();
            mj3Var2.b0.invalidate();
            mj3Var2.V0 = 0;
        }
    }
}
