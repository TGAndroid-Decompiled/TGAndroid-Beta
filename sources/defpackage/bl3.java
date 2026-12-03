package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class bl3 {
    public final sl3 a;

    public bl3(sl3 sl3Var) {
        this.a = sl3Var;
    }

    public final long a() {
        sl3 sl3Var = this.a;
        kk3 kk3Var = sl3Var.H3;
        if (kk3Var != null && (kk3Var.getFragment() instanceof r5c)) {
            return -((r5c) sl3Var.H3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        sl3 sl3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl3Var.getParentActivity());
        s2a s2aVar = sl3Var.D0.e0;
        boolean z = s2aVar.O;
        qd qdVar = alertDialog$Builder.a;
        if (z && s2aVar.O()) {
            qdVar.S = qf6.M0(2131752016, null);
            s2a s2aVar2 = sl3Var.D0.e0;
            if (s2aVar2.O) {
                arrayList = s2aVar2.w0;
            } else {
                arrayList = s2aVar2.v0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            qdVar.U = qf6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(qf6.M0(2131752058, null), new nd(this) {
                public final bl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(qd qdVar2, int i2) {
                    byte b = r2;
                    bl3 bl3Var = this.b;
                    switch (b) {
                        case 0:
                            bl3Var.a.D0.e0.E();
                            return;
                        default:
                            sl3 sl3Var2 = bl3Var.a;
                            boolean O = sl3Var2.D0.e0.O();
                            zk3 zk3Var = sl3Var2.D0;
                            if (O) {
                                zk3Var.e0.E();
                                return;
                            }
                            s2a s2aVar3 = zk3Var.e0;
                            s2aVar3.k0.c();
                            s2aVar3.K.clear();
                            s2aVar3.f();
                            return;
                    }
                }
            });
        } else {
            qdVar.S = qf6.M0(2131752013, null);
            qdVar.U = qf6.M0(2131752018, null);
            alertDialog$Builder.j(qf6.M0(2131752056, null), new nd(this) {
                public final bl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(qd qdVar2, int i2) {
                    byte b = r2;
                    bl3 bl3Var = this.b;
                    switch (b) {
                        case 0:
                            bl3Var.a.D0.e0.E();
                            return;
                        default:
                            sl3 sl3Var2 = bl3Var.a;
                            boolean O = sl3Var2.D0.e0.O();
                            zk3 zk3Var = sl3Var2.D0;
                            if (O) {
                                zk3Var.e0.E();
                                return;
                            }
                            s2a s2aVar3 = zk3Var.e0;
                            s2aVar3.k0.c();
                            s2aVar3.K.clear();
                            s2aVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        sl3Var.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, sl3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        zk3 zk3Var = this.a.D0;
        if (zk3Var != null) {
            qb9 qb9Var = zk3Var.g0;
            int i2 = zk3Var.V0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            qb9Var.b(i);
            zk3Var.V0 = zk3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        sl3 sl3Var = this.a;
        if (sl3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (sl3Var.l2 && sl3Var.m2) {
            zk3 zk3Var = sl3Var.D0;
            if (zk3Var.c0 != null) {
                if (!z && zk3Var.e0.b() == 0) {
                    sl3Var.D0.c0.e(false, z2);
                } else {
                    sl3Var.D0.c0.e(true, z2);
                }
            }
        }
        if (z && sl3Var.D0.e0.b() == 0) {
            zk3 zk3Var2 = sl3Var.D0;
            zk3Var2.g0.a();
            zk3Var2.b0.invalidate();
            zk3Var2.V0 = 0;
        }
    }
}
