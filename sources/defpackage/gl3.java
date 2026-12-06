package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gl3 {
    public final xl3 a;

    public gl3(xl3 xl3Var) {
        this.a = xl3Var;
    }

    public final long a() {
        xl3 xl3Var = this.a;
        pk3 pk3Var = xl3Var.H3;
        if (pk3Var != null && (pk3Var.getFragment() instanceof l7c)) {
            return -((l7c) xl3Var.H3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        xl3 xl3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xl3Var.getParentActivity());
        j4a j4aVar = xl3Var.D0.e0;
        boolean z = j4aVar.O;
        wd wdVar = alertDialog$Builder.a;
        if (z && j4aVar.O()) {
            wdVar.S = fg6.M0(2131752017, null);
            j4a j4aVar2 = xl3Var.D0.e0;
            if (j4aVar2.O) {
                arrayList = j4aVar2.w0;
            } else {
                arrayList = j4aVar2.v0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            wdVar.U = fg6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(fg6.M0(2131752059, null), new td(this) {
                public final gl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void r(wd wdVar2, int i2) {
                    byte b = r2;
                    gl3 gl3Var = this.b;
                    switch (b) {
                        case 0:
                            gl3Var.a.D0.e0.E();
                            return;
                        default:
                            xl3 xl3Var2 = gl3Var.a;
                            boolean O = xl3Var2.D0.e0.O();
                            el3 el3Var = xl3Var2.D0;
                            if (O) {
                                el3Var.e0.E();
                                return;
                            }
                            j4a j4aVar3 = el3Var.e0;
                            j4aVar3.k0.c();
                            j4aVar3.K.clear();
                            j4aVar3.f();
                            return;
                    }
                }
            });
        } else {
            wdVar.S = fg6.M0(2131752014, null);
            wdVar.U = fg6.M0(2131752019, null);
            alertDialog$Builder.j(fg6.M0(2131752057, null), new td(this) {
                public final gl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void r(wd wdVar2, int i2) {
                    byte b = r2;
                    gl3 gl3Var = this.b;
                    switch (b) {
                        case 0:
                            gl3Var.a.D0.e0.E();
                            return;
                        default:
                            xl3 xl3Var2 = gl3Var.a;
                            boolean O = xl3Var2.D0.e0.O();
                            el3 el3Var = xl3Var2.D0;
                            if (O) {
                                el3Var.e0.E();
                                return;
                            }
                            j4a j4aVar3 = el3Var.e0;
                            j4aVar3.k0.c();
                            j4aVar3.K.clear();
                            j4aVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        xl3Var.showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, xl3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        el3 el3Var = this.a.D0;
        if (el3Var != null) {
            gd9 gd9Var = el3Var.g0;
            int i2 = el3Var.U0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            gd9Var.b(i);
            el3Var.U0 = el3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        xl3 xl3Var = this.a;
        if (xl3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (xl3Var.l2 && xl3Var.m2) {
            el3 el3Var = xl3Var.D0;
            if (el3Var.c0 != null) {
                if (!z && el3Var.e0.b() == 0) {
                    xl3Var.D0.c0.e(false, z2);
                } else {
                    xl3Var.D0.c0.e(true, z2);
                }
            }
        }
        if (z && xl3Var.D0.e0.b() == 0) {
            el3 el3Var2 = xl3Var.D0;
            el3Var2.g0.a();
            el3Var2.b0.invalidate();
            el3Var2.U0 = 0;
        }
    }
}
