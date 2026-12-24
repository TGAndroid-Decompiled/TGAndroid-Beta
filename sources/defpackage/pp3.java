package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pp3 {
    public final gq3 a;

    public pp3(gq3 gq3Var) {
        this.a = gq3Var;
    }

    public final long a() {
        gq3 gq3Var = this.a;
        yo3 yo3Var = gq3Var.K3;
        if (yo3Var != null && (yo3Var.getFragment() instanceof qkc)) {
            return -((qkc) gq3Var.K3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        gq3 gq3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gq3Var.getParentActivity());
        lfa lfaVar = gq3Var.G0.h0;
        boolean z = lfaVar.R;
        ef efVar = alertDialog$Builder.a;
        if (z && lfaVar.O()) {
            efVar.V = xo6.M0(2131751982, null);
            lfa lfaVar2 = gq3Var.G0.h0;
            if (lfaVar2.R) {
                arrayList = lfaVar2.z0;
            } else {
                arrayList = lfaVar2.y0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            efVar.X = xo6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(xo6.M0(2131752024, null), new we(this) {
                public final pp3 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i2) {
                    byte b = r2;
                    pp3 pp3Var = this.b;
                    switch (b) {
                        case 0:
                            pp3Var.a.G0.h0.E();
                            return;
                        default:
                            gq3 gq3Var2 = pp3Var.a;
                            boolean O = gq3Var2.G0.h0.O();
                            np3 np3Var = gq3Var2.G0;
                            if (O) {
                                np3Var.h0.E();
                                return;
                            }
                            lfa lfaVar3 = np3Var.h0;
                            lfaVar3.n0.c();
                            lfaVar3.N.clear();
                            lfaVar3.f();
                            return;
                    }
                }
            });
        } else {
            efVar.V = xo6.M0(2131751979, null);
            efVar.X = xo6.M0(2131751984, null);
            alertDialog$Builder.j(xo6.M0(2131752022, null), new we(this) {
                public final pp3 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i2) {
                    byte b = r2;
                    pp3 pp3Var = this.b;
                    switch (b) {
                        case 0:
                            pp3Var.a.G0.h0.E();
                            return;
                        default:
                            gq3 gq3Var2 = pp3Var.a;
                            boolean O = gq3Var2.G0.h0.O();
                            np3 np3Var = gq3Var2.G0;
                            if (O) {
                                np3Var.h0.E();
                                return;
                            }
                            lfa lfaVar3 = np3Var.h0;
                            lfaVar3.n0.c();
                            lfaVar3.N.clear();
                            lfaVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        gq3Var.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, gq3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        np3 np3Var = this.a.G0;
        if (np3Var != null) {
            zn9 zn9Var = np3Var.j0;
            int i2 = np3Var.X0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            zn9Var.b(i);
            np3Var.X0 = np3Var.h0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        gq3 gq3Var = this.a;
        if (gq3Var.G0.f0.getVisibility() == 0) {
            z2 = true;
        }
        if (gq3Var.o2 && gq3Var.p2) {
            np3 np3Var = gq3Var.G0;
            if (np3Var.f0 != null) {
                if (!z && np3Var.h0.b() == 0) {
                    gq3Var.G0.f0.e(false, z2);
                } else {
                    gq3Var.G0.f0.e(true, z2);
                }
            }
        }
        if (z && gq3Var.G0.h0.b() == 0) {
            np3 np3Var2 = gq3Var.G0;
            np3Var2.j0.a();
            np3Var2.e0.invalidate();
            np3Var2.X0 = 0;
        }
    }
}
