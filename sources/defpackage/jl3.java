package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jl3 {
    public final am3 a;

    public jl3(am3 am3Var) {
        this.a = am3Var;
    }

    public final long a() {
        am3 am3Var = this.a;
        sk3 sk3Var = am3Var.H3;
        if (sk3Var != null && (sk3Var.getFragment() instanceof z7c)) {
            return -((z7c) am3Var.H3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        am3 am3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(am3Var.getParentActivity());
        v4a v4aVar = am3Var.D0.e0;
        boolean z = v4aVar.O;
        ce ceVar = alertDialog$Builder.a;
        if (z && v4aVar.O()) {
            ceVar.S = jh6.M0(2131752018, null);
            v4a v4aVar2 = am3Var.D0.e0;
            if (v4aVar2.O) {
                arrayList = v4aVar2.w0;
            } else {
                arrayList = v4aVar2.v0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            ceVar.U = jh6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(jh6.M0(2131752060, null), new ud(this) {
                public final jl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ce ceVar2, int i2) {
                    byte b = r2;
                    jl3 jl3Var = this.b;
                    switch (b) {
                        case 0:
                            jl3Var.a.D0.e0.E();
                            return;
                        default:
                            am3 am3Var2 = jl3Var.a;
                            boolean O = am3Var2.D0.e0.O();
                            hl3 hl3Var = am3Var2.D0;
                            if (O) {
                                hl3Var.e0.E();
                                return;
                            }
                            v4a v4aVar3 = hl3Var.e0;
                            v4aVar3.k0.c();
                            v4aVar3.K.clear();
                            v4aVar3.f();
                            return;
                    }
                }
            });
        } else {
            ceVar.S = jh6.M0(2131752015, null);
            ceVar.U = jh6.M0(2131752020, null);
            alertDialog$Builder.j(jh6.M0(2131752058, null), new ud(this) {
                public final jl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ce ceVar2, int i2) {
                    byte b = r2;
                    jl3 jl3Var = this.b;
                    switch (b) {
                        case 0:
                            jl3Var.a.D0.e0.E();
                            return;
                        default:
                            am3 am3Var2 = jl3Var.a;
                            boolean O = am3Var2.D0.e0.O();
                            hl3 hl3Var = am3Var2.D0;
                            if (O) {
                                hl3Var.e0.E();
                                return;
                            }
                            v4a v4aVar3 = hl3Var.e0;
                            v4aVar3.k0.c();
                            v4aVar3.K.clear();
                            v4aVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        am3Var.showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, am3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        hl3 hl3Var = this.a.D0;
        if (hl3Var != null) {
            ce9 ce9Var = hl3Var.g0;
            int i2 = hl3Var.U0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            ce9Var.b(i);
            hl3Var.U0 = hl3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        am3 am3Var = this.a;
        if (am3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (am3Var.l2 && am3Var.m2) {
            hl3 hl3Var = am3Var.D0;
            if (hl3Var.c0 != null) {
                if (!z && hl3Var.e0.b() == 0) {
                    am3Var.D0.c0.e(false, z2);
                } else {
                    am3Var.D0.c0.e(true, z2);
                }
            }
        }
        if (z && am3Var.D0.e0.b() == 0) {
            hl3 hl3Var2 = am3Var.D0;
            hl3Var2.g0.a();
            hl3Var2.b0.invalidate();
            hl3Var2.U0 = 0;
        }
    }
}
