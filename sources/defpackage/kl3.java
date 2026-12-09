package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kl3 {
    public final bm3 a;

    public kl3(bm3 bm3Var) {
        this.a = bm3Var;
    }

    public final long a() {
        bm3 bm3Var = this.a;
        tk3 tk3Var = bm3Var.H3;
        if (tk3Var != null && (tk3Var.getFragment() instanceof f8c)) {
            return -((f8c) bm3Var.H3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        bm3 bm3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bm3Var.getParentActivity());
        d5a d5aVar = bm3Var.D0.e0;
        boolean z = d5aVar.O;
        de deVar = alertDialog$Builder.a;
        if (z && d5aVar.O()) {
            deVar.S = kh6.M0(2131752017, null);
            d5a d5aVar2 = bm3Var.D0.e0;
            if (d5aVar2.O) {
                arrayList = d5aVar2.w0;
            } else {
                arrayList = d5aVar2.v0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            deVar.U = kh6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(kh6.M0(2131752059, null), new vd(this) {
                public final kl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void m(de deVar2, int i2) {
                    byte b = r2;
                    kl3 kl3Var = this.b;
                    switch (b) {
                        case 0:
                            kl3Var.a.D0.e0.E();
                            return;
                        default:
                            bm3 bm3Var2 = kl3Var.a;
                            boolean O = bm3Var2.D0.e0.O();
                            il3 il3Var = bm3Var2.D0;
                            if (O) {
                                il3Var.e0.E();
                                return;
                            }
                            d5a d5aVar3 = il3Var.e0;
                            d5aVar3.k0.c();
                            d5aVar3.K.clear();
                            d5aVar3.f();
                            return;
                    }
                }
            });
        } else {
            deVar.S = kh6.M0(2131752014, null);
            deVar.U = kh6.M0(2131752019, null);
            alertDialog$Builder.j(kh6.M0(2131752057, null), new vd(this) {
                public final kl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void m(de deVar2, int i2) {
                    byte b = r2;
                    kl3 kl3Var = this.b;
                    switch (b) {
                        case 0:
                            kl3Var.a.D0.e0.E();
                            return;
                        default:
                            bm3 bm3Var2 = kl3Var.a;
                            boolean O = bm3Var2.D0.e0.O();
                            il3 il3Var = bm3Var2.D0;
                            if (O) {
                                il3Var.e0.E();
                                return;
                            }
                            d5a d5aVar3 = il3Var.e0;
                            d5aVar3.k0.c();
                            d5aVar3.K.clear();
                            d5aVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        bm3Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            lxb.X(textView, nwb.q7, bm3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        il3 il3Var = this.a.D0;
        if (il3Var != null) {
            le9 le9Var = il3Var.g0;
            int i2 = il3Var.U0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            le9Var.b(i);
            il3Var.U0 = il3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        bm3 bm3Var = this.a;
        if (bm3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (bm3Var.l2 && bm3Var.m2) {
            il3 il3Var = bm3Var.D0;
            if (il3Var.c0 != null) {
                if (!z && il3Var.e0.b() == 0) {
                    bm3Var.D0.c0.e(false, z2);
                } else {
                    bm3Var.D0.c0.e(true, z2);
                }
            }
        }
        if (z && bm3Var.D0.e0.b() == 0) {
            il3 il3Var2 = bm3Var.D0;
            il3Var2.g0.a();
            il3Var2.b0.invalidate();
            il3Var2.U0 = 0;
        }
    }
}
