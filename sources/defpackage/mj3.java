package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class mj3 {
    public final dk3 a;

    public mj3(dk3 dk3Var) {
        this.a = dk3Var;
    }

    public final long a() {
        dk3 dk3Var = this.a;
        ui3 ui3Var = dk3Var.H3;
        if (ui3Var != null && (ui3Var.getFragment() instanceof k2c)) {
            return -((k2c) dk3Var.H3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        dk3 dk3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dk3Var.getParentActivity());
        sz9 sz9Var = dk3Var.D0.e0;
        boolean z = sz9Var.O;
        hd hdVar = alertDialog$Builder.a;
        if (z && sz9Var.O()) {
            hdVar.S = sc6.M0(2131752016, null);
            sz9 sz9Var2 = dk3Var.D0.e0;
            if (sz9Var2.O) {
                arrayList = sz9Var2.w0;
            } else {
                arrayList = sz9Var2.v0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            hdVar.U = sc6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(sc6.M0(2131752058, null), new ed(this) {
                public final mj3 b;

                {
                    this.b = this;
                }

                @Override
                public final void w(hd hdVar2, int i2) {
                    byte b = r2;
                    mj3 mj3Var = this.b;
                    switch (b) {
                        case 0:
                            mj3Var.a.D0.e0.E();
                            return;
                        default:
                            dk3 dk3Var2 = mj3Var.a;
                            boolean O = dk3Var2.D0.e0.O();
                            kj3 kj3Var = dk3Var2.D0;
                            if (O) {
                                kj3Var.e0.E();
                                return;
                            }
                            sz9 sz9Var3 = kj3Var.e0;
                            sz9Var3.k0.c();
                            sz9Var3.K.clear();
                            sz9Var3.f();
                            return;
                    }
                }
            });
        } else {
            hdVar.S = sc6.M0(2131752013, null);
            hdVar.U = sc6.M0(2131752018, null);
            alertDialog$Builder.j(sc6.M0(2131752056, null), new ed(this) {
                public final mj3 b;

                {
                    this.b = this;
                }

                @Override
                public final void w(hd hdVar2, int i2) {
                    byte b = r2;
                    mj3 mj3Var = this.b;
                    switch (b) {
                        case 0:
                            mj3Var.a.D0.e0.E();
                            return;
                        default:
                            dk3 dk3Var2 = mj3Var.a;
                            boolean O = dk3Var2.D0.e0.O();
                            kj3 kj3Var = dk3Var2.D0;
                            if (O) {
                                kj3Var.e0.E();
                                return;
                            }
                            sz9 sz9Var3 = kj3Var.e0;
                            sz9Var3.k0.c();
                            sz9Var3.K.clear();
                            sz9Var3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        dk3Var.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, dk3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        kj3 kj3Var = this.a.D0;
        if (kj3Var != null) {
            q89 q89Var = kj3Var.g0;
            int i2 = kj3Var.V0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            q89Var.b(i);
            kj3Var.V0 = kj3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        dk3 dk3Var = this.a;
        if (dk3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (dk3Var.l2 && dk3Var.m2) {
            kj3 kj3Var = dk3Var.D0;
            if (kj3Var.c0 != null) {
                if (!z && kj3Var.e0.b() == 0) {
                    dk3Var.D0.c0.e(false, z2);
                } else {
                    dk3Var.D0.c0.e(true, z2);
                }
            }
        }
        if (z && dk3Var.D0.e0.b() == 0) {
            kj3 kj3Var2 = dk3Var.D0;
            kj3Var2.g0.a();
            kj3Var2.b0.invalidate();
            kj3Var2.V0 = 0;
        }
    }
}
