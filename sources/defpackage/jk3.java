package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jk3 {
    public final bl3 a;

    public jk3(bl3 bl3Var) {
        this.a = bl3Var;
    }

    public final long a() {
        bl3 bl3Var = this.a;
        sj3 sj3Var = bl3Var.H3;
        if (sj3Var != null && (sj3Var.getFragment() instanceof u2c)) {
            return -((u2c) bl3Var.H3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        bl3 bl3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bl3Var.getParentActivity());
        a0a a0aVar = bl3Var.D0.e0;
        boolean z = a0aVar.O;
        ie ieVar = alertDialog$Builder.a;
        if (z && a0aVar.O()) {
            ieVar.S = nd6.M0(2131751992, null);
            a0a a0aVar2 = bl3Var.D0.e0;
            if (a0aVar2.O) {
                arrayList = a0aVar2.w0;
            } else {
                arrayList = a0aVar2.v0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            ieVar.U = nd6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(nd6.M0(2131752034, null), new fe(this) {
                public final jk3 b;

                {
                    this.b = this;
                }

                @Override
                public final void v(ie ieVar2, int i2) {
                    byte b = r2;
                    jk3 jk3Var = this.b;
                    switch (b) {
                        case 0:
                            jk3Var.a.D0.e0.E();
                            return;
                        default:
                            bl3 bl3Var2 = jk3Var.a;
                            boolean O = bl3Var2.D0.e0.O();
                            hk3 hk3Var = bl3Var2.D0;
                            if (O) {
                                hk3Var.e0.E();
                                return;
                            }
                            a0a a0aVar3 = hk3Var.e0;
                            a0aVar3.k0.c();
                            a0aVar3.K.clear();
                            a0aVar3.f();
                            return;
                    }
                }
            });
        } else {
            ieVar.S = nd6.M0(2131751989, null);
            ieVar.U = nd6.M0(2131751994, null);
            alertDialog$Builder.j(nd6.M0(2131752032, null), new fe(this) {
                public final jk3 b;

                {
                    this.b = this;
                }

                @Override
                public final void v(ie ieVar2, int i2) {
                    byte b = r2;
                    jk3 jk3Var = this.b;
                    switch (b) {
                        case 0:
                            jk3Var.a.D0.e0.E();
                            return;
                        default:
                            bl3 bl3Var2 = jk3Var.a;
                            boolean O = bl3Var2.D0.e0.O();
                            hk3 hk3Var = bl3Var2.D0;
                            if (O) {
                                hk3Var.e0.E();
                                return;
                            }
                            a0a a0aVar3 = hk3Var.e0;
                            a0aVar3.k0.c();
                            a0aVar3.K.clear();
                            a0aVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        bl3Var.showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, bl3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        hk3 hk3Var = this.a.D0;
        if (hk3Var != null) {
            x89 x89Var = hk3Var.g0;
            int i2 = hk3Var.V0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            x89Var.b(i);
            hk3Var.V0 = hk3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        bl3 bl3Var = this.a;
        if (bl3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (bl3Var.l2 && bl3Var.m2) {
            hk3 hk3Var = bl3Var.D0;
            if (hk3Var.c0 != null) {
                if (!z && hk3Var.e0.b() == 0) {
                    bl3Var.D0.c0.e(false, z2);
                } else {
                    bl3Var.D0.c0.e(true, z2);
                }
            }
        }
        if (z && bl3Var.D0.e0.b() == 0) {
            hk3 hk3Var2 = bl3Var.D0;
            hk3Var2.g0.a();
            hk3Var2.b0.invalidate();
            hk3Var2.V0 = 0;
        }
    }
}
