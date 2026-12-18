package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ko3 {
    public final bp3 a;

    public ko3(bp3 bp3Var) {
        this.a = bp3Var;
    }

    public final long a() {
        bp3 bp3Var = this.a;
        tn3 tn3Var = bp3Var.K3;
        if (tn3Var != null && (tn3Var.getFragment() instanceof lic)) {
            return -((lic) bp3Var.K3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        bp3 bp3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bp3Var.getParentActivity());
        wda wdaVar = bp3Var.G0.h0;
        boolean z = wdaVar.R;
        ee eeVar = alertDialog$Builder.a;
        if (z && wdaVar.O()) {
            eeVar.V = on6.M0(2131752018, null);
            wda wdaVar2 = bp3Var.G0.h0;
            if (wdaVar2.R) {
                arrayList = wdaVar2.z0;
            } else {
                arrayList = wdaVar2.y0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            eeVar.X = on6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(on6.M0(2131752060, null), new wd(this) {
                public final ko3 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ee eeVar2, int i2) {
                    byte b = r2;
                    ko3 ko3Var = this.b;
                    switch (b) {
                        case 0:
                            ko3Var.a.G0.h0.E();
                            return;
                        default:
                            bp3 bp3Var2 = ko3Var.a;
                            boolean O = bp3Var2.G0.h0.O();
                            io3 io3Var = bp3Var2.G0;
                            if (O) {
                                io3Var.h0.E();
                                return;
                            }
                            wda wdaVar3 = io3Var.h0;
                            wdaVar3.n0.c();
                            wdaVar3.N.clear();
                            wdaVar3.f();
                            return;
                    }
                }
            });
        } else {
            eeVar.V = on6.M0(2131752015, null);
            eeVar.X = on6.M0(2131752020, null);
            alertDialog$Builder.j(on6.M0(2131752058, null), new wd(this) {
                public final ko3 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ee eeVar2, int i2) {
                    byte b = r2;
                    ko3 ko3Var = this.b;
                    switch (b) {
                        case 0:
                            ko3Var.a.G0.h0.E();
                            return;
                        default:
                            bp3 bp3Var2 = ko3Var.a;
                            boolean O = bp3Var2.G0.h0.O();
                            io3 io3Var = bp3Var2.G0;
                            if (O) {
                                io3Var.h0.E();
                                return;
                            }
                            wda wdaVar3 = io3Var.h0;
                            wdaVar3.n0.c();
                            wdaVar3.N.clear();
                            wdaVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        bp3Var.showDialog(eeVar);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, bp3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        io3 io3Var = this.a.G0;
        if (io3Var != null) {
            fm9 fm9Var = io3Var.j0;
            int i2 = io3Var.X0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            fm9Var.b(i);
            io3Var.X0 = io3Var.h0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        bp3 bp3Var = this.a;
        if (bp3Var.G0.f0.getVisibility() == 0) {
            z2 = true;
        }
        if (bp3Var.o2 && bp3Var.p2) {
            io3 io3Var = bp3Var.G0;
            if (io3Var.f0 != null) {
                if (!z && io3Var.h0.b() == 0) {
                    bp3Var.G0.f0.e(false, z2);
                } else {
                    bp3Var.G0.f0.e(true, z2);
                }
            }
        }
        if (z && bp3Var.G0.h0.b() == 0) {
            io3 io3Var2 = bp3Var.G0;
            io3Var2.j0.a();
            io3Var2.e0.invalidate();
            io3Var2.X0 = 0;
        }
    }
}
