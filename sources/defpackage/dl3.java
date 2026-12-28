package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class dl3 implements mj5 {
    public final zm3 a;

    public dl3(zm3 zm3Var) {
        this.a = zm3Var;
    }

    public final long a() {
        zm3 zm3Var = this.a;
        tl3 tl3Var = zm3Var.K3;
        if (tl3Var != null && (tl3Var.getFragment() instanceof uue)) {
            return -((uue) zm3Var.K3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        zm3 zm3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zm3Var.getParentActivity());
        i5a i5aVar = zm3Var.G0.h0;
        boolean z = i5aVar.R;
        ze zeVar = alertDialog$Builder.a;
        if (z && i5aVar.O()) {
            zeVar.V = ki6.M0(2131751982, null);
            i5a i5aVar2 = zm3Var.G0.h0;
            if (i5aVar2.R) {
                arrayList = i5aVar2.z0;
            } else {
                arrayList = i5aVar2.y0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            zeVar.X = ki6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(ki6.M0(2131752024, null), new re(this) {
                public final dl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i2) {
                    byte b = r2;
                    dl3 dl3Var = this.b;
                    switch (b) {
                        case 0:
                            dl3Var.a.G0.h0.E();
                            return;
                        default:
                            zm3 zm3Var2 = dl3Var.a;
                            boolean O = zm3Var2.G0.h0.O();
                            hm3 hm3Var = zm3Var2.G0;
                            if (O) {
                                hm3Var.h0.E();
                                return;
                            }
                            i5a i5aVar3 = hm3Var.h0;
                            i5aVar3.n0.c();
                            i5aVar3.N.clear();
                            i5aVar3.f();
                            return;
                    }
                }
            });
        } else {
            zeVar.V = ki6.M0(2131751979, null);
            zeVar.X = ki6.M0(2131751984, null);
            alertDialog$Builder.j(ki6.M0(2131752022, null), new re(this) {
                public final dl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i2) {
                    byte b = r2;
                    dl3 dl3Var = this.b;
                    switch (b) {
                        case 0:
                            dl3Var.a.G0.h0.E();
                            return;
                        default:
                            zm3 zm3Var2 = dl3Var.a;
                            boolean O = zm3Var2.G0.h0.O();
                            hm3 hm3Var = zm3Var2.G0;
                            if (O) {
                                hm3Var.h0.E();
                                return;
                            }
                            i5a i5aVar3 = hm3Var.h0;
                            i5aVar3.n0.c();
                            i5aVar3.N.clear();
                            i5aVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        zm3Var.showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, zm3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        hm3 hm3Var = this.a.G0;
        if (hm3Var != null) {
            pe9 pe9Var = hm3Var.j0;
            int i2 = hm3Var.X0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            pe9Var.b(i);
            hm3Var.X0 = hm3Var.h0.b();
        }
    }

    @Override
    public final void d(nj5 nj5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(wl7.a(-j, 0L));
        zm3 zm3Var = this.a;
        tm3 tm3Var = zm3Var.H2;
        if (zm3Var.G2) {
            zm3Var.removeSelfFromStack();
        }
        tm3Var.t(zm3Var, arrayList, null, true, zm3Var.O2, zm3Var.P2, zm3Var.Q2, null);
    }

    public final void e(boolean z, boolean z2) {
        zm3 zm3Var = this.a;
        if (zm3Var.G0.f0.getVisibility() == 0) {
            z2 = true;
        }
        if (zm3Var.o2 && zm3Var.p2) {
            hm3 hm3Var = zm3Var.G0;
            if (hm3Var.f0 != null) {
                if (!z && hm3Var.h0.b() == 0) {
                    zm3Var.G0.f0.e(false, z2);
                } else {
                    zm3Var.G0.f0.e(true, z2);
                }
            }
        }
        if (z && zm3Var.G0.h0.b() == 0) {
            hm3 hm3Var2 = zm3Var.G0;
            hm3Var2.j0.a();
            hm3Var2.e0.invalidate();
            hm3Var2.X0 = 0;
        }
    }
}
