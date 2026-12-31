package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class nj3 implements pg5 {
    public final jl3 a;

    public nj3(jl3 jl3Var) {
        this.a = jl3Var;
    }

    public final long a() {
        jl3 jl3Var = this.a;
        ek3 ek3Var = jl3Var.K3;
        if (ek3Var != null && (ek3Var.getFragment() instanceof l6f)) {
            return -((l6f) jl3Var.K3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        jl3 jl3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jl3Var.getParentActivity());
        e1a e1aVar = jl3Var.G0.h0;
        boolean z = e1aVar.R;
        bf bfVar = alertDialog$Builder.a;
        if (z && e1aVar.O()) {
            bfVar.V = rf6.M0(2131751982, null);
            e1a e1aVar2 = jl3Var.G0.h0;
            if (e1aVar2.R) {
                arrayList = e1aVar2.z0;
            } else {
                arrayList = e1aVar2.y0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            bfVar.X = rf6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(rf6.M0(2131752024, null), new te(this) {
                public final nj3 b;

                {
                    this.b = this;
                }

                @Override
                public final void q(bf bfVar2, int i2) {
                    byte b = r2;
                    nj3 nj3Var = this.b;
                    switch (b) {
                        case 0:
                            nj3Var.a.G0.h0.E();
                            return;
                        default:
                            jl3 jl3Var2 = nj3Var.a;
                            boolean O = jl3Var2.G0.h0.O();
                            sk3 sk3Var = jl3Var2.G0;
                            if (O) {
                                sk3Var.h0.E();
                                return;
                            }
                            e1a e1aVar3 = sk3Var.h0;
                            e1aVar3.n0.c();
                            e1aVar3.N.clear();
                            e1aVar3.f();
                            return;
                    }
                }
            });
        } else {
            bfVar.V = rf6.M0(2131751979, null);
            bfVar.X = rf6.M0(2131751984, null);
            alertDialog$Builder.j(rf6.M0(2131752022, null), new te(this) {
                public final nj3 b;

                {
                    this.b = this;
                }

                @Override
                public final void q(bf bfVar2, int i2) {
                    byte b = r2;
                    nj3 nj3Var = this.b;
                    switch (b) {
                        case 0:
                            nj3Var.a.G0.h0.E();
                            return;
                        default:
                            jl3 jl3Var2 = nj3Var.a;
                            boolean O = jl3Var2.G0.h0.O();
                            sk3 sk3Var = jl3Var2.G0;
                            if (O) {
                                sk3Var.h0.E();
                                return;
                            }
                            e1a e1aVar3 = sk3Var.h0;
                            e1aVar3.n0.c();
                            e1aVar3.N.clear();
                            e1aVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        jl3Var.showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, jl3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        sk3 sk3Var = this.a.G0;
        if (sk3Var != null) {
            wa9 wa9Var = sk3Var.j0;
            int i2 = sk3Var.X0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            wa9Var.b(i);
            sk3Var.X0 = sk3Var.h0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        jl3 jl3Var = this.a;
        if (jl3Var.G0.f0.getVisibility() == 0) {
            z2 = true;
        }
        if (jl3Var.o2 && jl3Var.p2) {
            sk3 sk3Var = jl3Var.G0;
            if (sk3Var.f0 != null) {
                if (!z && sk3Var.h0.b() == 0) {
                    jl3Var.G0.f0.e(false, z2);
                } else {
                    jl3Var.G0.f0.e(true, z2);
                }
            }
        }
        if (z && jl3Var.G0.h0.b() == 0) {
            sk3 sk3Var2 = jl3Var.G0;
            sk3Var2.j0.a();
            sk3Var2.e0.invalidate();
            sk3Var2.X0 = 0;
        }
    }

    @Override
    public final void h(qg5 qg5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(vi7.a(-j, 0L));
        jl3 jl3Var = this.a;
        dl3 dl3Var = jl3Var.H2;
        if (jl3Var.G2) {
            jl3Var.removeSelfFromStack();
        }
        dl3Var.t(jl3Var, arrayList, null, true, jl3Var.O2, jl3Var.P2, jl3Var.Q2, null);
    }
}
