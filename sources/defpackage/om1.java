package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
public final class om1 implements vd, ql7, gx5, kx5, nc9, h45, v02, i61, j61, vi5, sw2, ResultCallback, tf9, mw1, go4 {
    public final byte a;
    public final gw1 b;

    public om1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void a() {
        gw1 gw1Var = this.b;
        if (gw1Var.N3 == null && gw1Var.getParentActivity() != null) {
            gw1Var.h6();
            gw1Var.N3.m(gw1Var.l6, gw1Var.f, 8);
        }
    }

    @Override
    public final void b(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                gw1 gw1Var = this.b;
                if (gw1Var.getParentActivity() != null && gw1Var.getParentActivity() != null) {
                    pr1 pr1Var = new pr1(gw1Var, gw1Var, gw1Var.getParentActivity(), gw1Var.Ga, arrayList);
                    boolean U7 = gw1Var.U7();
                    pr1Var.g0 = U7;
                    pr1Var.h = U7;
                    pr1Var.n0 = false;
                    gw1Var.L5(false);
                    gw1Var.showDialog(pr1Var);
                    return;
                }
                return;
            default:
                gw1 gw1Var2 = this.b;
                if (gw1Var2.getParentActivity() != null && gw1Var2.getParentActivity() != null) {
                    uq1 uq1Var = new uq1(gw1Var2, gw1Var2, gw1Var2.getParentActivity(), gw1Var2.Ga, arrayList);
                    boolean U72 = gw1Var2.U7();
                    uq1Var.g0 = U72;
                    uq1Var.h = U72;
                    uq1Var.n0 = false;
                    gw1Var2.L5(false);
                    gw1Var2.showDialog(uq1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        gw1 gw1Var = this.b;
        boolean z = false;
        if (gw1Var.getParentActivity() != null) {
            w77 adapter = gw1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                w77 adapter2 = gw1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = gw1Var.X1.getAdapter().J(i - 1);
                if (J instanceof t77) {
                    t77 t77Var = (t77) J;
                    if (gw1Var.X1.getAdapter().K != null && hic.h) {
                        gw1Var.a0.setFieldText("");
                        ws1 ws1Var = gw1Var.a0;
                        String str = t77Var.a;
                        TLRPC.Chat chat = gw1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        ws1Var.K1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (gw1Var.X1.getAdapter().K != null) {
                        if (hic.h) {
                            gw1Var.a0.setFieldText("");
                            ws1 ws1Var2 = gw1Var.a0;
                            String str2 = (String) J;
                            TLRPC.Chat chat2 = gw1Var.e;
                            if (chat2 != null && chat2.megagroup) {
                                z = true;
                            }
                            ws1Var2.K1(null, str2, true, z);
                            return true;
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.Ga, gw1Var.getParentActivity());
                        String M0 = hi6.M0(2131689472, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = hi6.M0(2131752021, null);
                        alertDialog$Builder.j(hi6.M0(2131752058, null), new om1(gw1Var, (byte) 24));
                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                        gw1Var.showDialog(deVar);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void d(boolean z, boolean z2) {
        gw1 gw1Var = this.b;
        gw1Var.b1.j(gw1Var.Ha.b(), z, z2);
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
        gw1 gw1Var = this.b;
        gw1Var.getMessagesController().l(gw1Var.e, gw1Var, arrayList, i, null, null, null);
        gw1Var.getMessagesController().f2(gw1Var.l6, gw1Var.f, gw1Var.e);
        gw1Var.Ad(true);
        gw1Var.Xc(true);
    }

    @Override
    public final void g(int i) {
        gw1 gw1Var = this.b;
        if (i == 1) {
            gw1Var.ga();
        } else if (i == 2) {
            gw1Var.T9();
        } else if (i == 3) {
            gw1Var.R4 = true;
            gw1Var.getMessagesController().v1(gw1Var.l6, gw1Var.c(), gw1Var.A1, true, new ao1(gw1Var, (byte) 0));
        } else if (i == 4) {
            gw1Var.R4 = true;
            gw1Var.getMessagesController().v1(gw1Var.l6, gw1Var.c(), gw1Var.B1, false, new ao1(gw1Var, (byte) 1));
        } else if (i == 6) {
            gw1Var.u7(true);
        } else if (i == 5) {
            gw1Var.u7(false);
        } else if (i == 0) {
            o51 o51Var = gw1Var.Y1;
            if (o51Var != null) {
                o51Var.U0(0, null);
            }
            gw1Var.ja();
        }
    }

    @Override
    public final void n(boolean z) {
        gw1 gw1Var = this.b;
        rv7 notificationCenter = gw1Var.getNotificationCenter();
        int i = rv7.s;
        notificationCenter.n(gw1Var, i);
        gw1Var.getNotificationCenter().k(i, new Object[0]);
        gw1Var.finishFragment();
        gw1Var.getNotificationCenter().k(rv7.L2, Long.valueOf(gw1Var.l6), gw1Var.f, gw1Var.e, Boolean.valueOf(z));
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                eb7 eb7Var = gw1Var.x5;
                if (eb7Var != null) {
                    eb7Var.d(null, gw1Var.l6);
                }
                gw1Var.C6();
                return;
            case 1:
                gw1Var.oa(1);
                return;
            case 2:
                gw1Var.getMessagesController().u5(null, gw1Var.f.id);
                return;
            case 4:
                gw1Var.finishFragment();
                return;
            case 5:
                bt1 bt1Var = gw1Var.E0;
                if (bt1Var != null) {
                    bt1Var.callOnClick();
                    return;
                }
                return;
            case 6:
                gw1Var.finishFragment();
                return;
            case 10:
                gw1Var.getLocationController().k(gw1Var.l6);
                return;
            case 12:
                gw1Var.getClass();
                gw1Var.showDialog(new eu1(gw1Var, gw1Var.getParentActivity(), gw1Var));
                return;
            case 13:
                gw1Var.h6();
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    return;
                }
                return;
            case 14:
                eb7 eb7Var2 = gw1Var.x5;
                if (eb7Var2 != null && eb7Var2.d != null) {
                    gw1Var.oa(0);
                    return;
                }
                return;
            case 15:
                gw1Var.A7(true);
                return;
            case 23:
                ab7 ab7Var = (ab7) gw1Var.X4.get(Integer.valueOf(gw1Var.Z4));
                if (ab7Var == null) {
                    ab7Var = (ab7) gw1Var.G6[0].get(gw1Var.Z4);
                }
                gw1Var.Ic(ab7Var);
                return;
            default:
                w77 adapter = gw1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                b87 b87Var = adapter.W;
                if (b87Var != null) {
                    b87Var.a(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onComplete(Object obj) {
        boolean z;
        e24 e24Var = (e24) obj;
        gw1 gw1Var = this.b;
        ew1 ew1Var = gw1Var.Ga;
        TLRPC.WallPaper wallPaper = ew1Var.g;
        if (gw1Var.h6 != 0) {
            z = true;
        } else {
            z = false;
        }
        ew1Var.r(e24Var, wallPaper, z, null, false);
    }

    @Override
    public final void q(int i) {
        this.b.J7(i);
    }

    @Override
    public final boolean run() {
        gw1 gw1Var = this.b;
        if (gw1Var.h == null && !gw1Var.W7()) {
            long a = gw1Var.a();
            if (a != 777000 && a != 489000) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    @Override
    public final void e(TLRPC.User user) {
    }

    @Override
    public final void onError(Throwable th) {
    }
}
