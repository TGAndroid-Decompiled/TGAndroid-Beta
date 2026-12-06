package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
public final class nm1 implements td, xj7, gv5, kv5, ma9, p25, u02, a61, b61, ug5, cw2, ResultCallback, sd9, lw1, nn4 {
    public final byte a;
    public final gw1 b;

    public nm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void a() {
        gw1 gw1Var = this.b;
        if (gw1Var.N3 == null && gw1Var.getParentActivity() != null) {
            gw1Var.i6();
            gw1Var.N3.m(gw1Var.l6, gw1Var.f, 8);
        }
    }

    @Override
    public final void b(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                gw1 gw1Var = this.b;
                if (gw1Var.getParentActivity() != null && gw1Var.getParentActivity() != null) {
                    or1 or1Var = new or1(gw1Var, gw1Var, gw1Var.getParentActivity(), gw1Var.Da, arrayList);
                    boolean X7 = gw1Var.X7();
                    or1Var.g0 = X7;
                    or1Var.h = X7;
                    or1Var.n0 = false;
                    gw1Var.M5(false);
                    gw1Var.showDialog(or1Var);
                    return;
                }
                return;
            default:
                gw1 gw1Var2 = this.b;
                if (gw1Var2.getParentActivity() != null && gw1Var2.getParentActivity() != null) {
                    tq1 tq1Var = new tq1(gw1Var2, gw1Var2, gw1Var2.getParentActivity(), gw1Var2.Da, arrayList);
                    boolean X72 = gw1Var2.X7();
                    tq1Var.g0 = X72;
                    tq1Var.h = X72;
                    tq1Var.n0 = false;
                    gw1Var2.M5(false);
                    gw1Var2.showDialog(tq1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(int i) {
        gw1 gw1Var = this.b;
        if (i == 1) {
            gw1Var.ja();
        } else if (i == 2) {
            gw1Var.W9();
        } else if (i == 3) {
            gw1Var.R4 = true;
            gw1Var.getMessagesController().v1(gw1Var.l6, gw1Var.c(), gw1Var.A1, true, new zn1(gw1Var, (byte) 0));
        } else if (i == 4) {
            gw1Var.R4 = true;
            gw1Var.getMessagesController().v1(gw1Var.l6, gw1Var.c(), gw1Var.B1, false, new zn1(gw1Var, (byte) 1));
        } else if (i == 6) {
            gw1Var.x7(true);
        } else if (i == 5) {
            gw1Var.x7(false);
        } else if (i == 0) {
            j51 j51Var = gw1Var.Y1;
            if (j51Var != null) {
                j51Var.U0(0, null);
            }
            gw1Var.ma();
        }
    }

    @Override
    public final boolean d(int i, View view) {
        gw1 gw1Var = this.b;
        boolean z = false;
        if (gw1Var.getParentActivity() != null) {
            g67 adapter = gw1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                g67 adapter2 = gw1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = gw1Var.X1.getAdapter().J(i - 1);
                if (J instanceof d67) {
                    d67 d67Var = (d67) J;
                    if (gw1Var.X1.getAdapter().K != null && zfc.h) {
                        gw1Var.a0.setFieldText("");
                        ts1 ts1Var = gw1Var.a0;
                        String str = d67Var.a;
                        TLRPC.Chat chat = gw1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        ts1Var.K1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (gw1Var.X1.getAdapter().K != null) {
                        if (zfc.h) {
                            gw1Var.a0.setFieldText("");
                            ts1 ts1Var2 = gw1Var.a0;
                            String str2 = (String) J;
                            TLRPC.Chat chat2 = gw1Var.e;
                            if (chat2 != null && chat2.megagroup) {
                                z = true;
                            }
                            ts1Var2.K1(null, str2, true, z);
                            return true;
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.Da, gw1Var.getParentActivity());
                        String M0 = fg6.M0(2131689472, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        wdVar.U = fg6.M0(2131752020, null);
                        alertDialog$Builder.j(fg6.M0(2131752057, null), new nm1(gw1Var, (byte) 24));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        gw1Var.showDialog(wdVar);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        gw1 gw1Var = this.b;
        gw1Var.b1.j(gw1Var.Ea.b(), z, z2);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        gw1 gw1Var = this.b;
        gw1Var.getMessagesController().l(gw1Var.e, gw1Var, arrayList, i, null, null, null);
        gw1Var.getMessagesController().f2(gw1Var.l6, gw1Var.f, gw1Var.e);
        gw1Var.Bd(true);
        gw1Var.Yc(true);
    }

    @Override
    public final void i(boolean z) {
        gw1 gw1Var = this.b;
        yt7 notificationCenter = gw1Var.getNotificationCenter();
        int i = yt7.s;
        notificationCenter.n(gw1Var, i);
        gw1Var.getNotificationCenter().k(i, new Object[0]);
        gw1Var.finishFragment();
        gw1Var.getNotificationCenter().k(yt7.L2, Long.valueOf(gw1Var.l6), gw1Var.f, gw1Var.e, Boolean.valueOf(z));
    }

    @Override
    public final void j(int i) {
        this.b.M7(i);
    }

    @Override
    public final void onComplete(Object obj) {
        boolean z;
        m14 m14Var = (m14) obj;
        gw1 gw1Var = this.b;
        ew1 ew1Var = gw1Var.Da;
        TLRPC.WallPaper wallPaper = ew1Var.g;
        if (gw1Var.h6 != 0) {
            z = true;
        } else {
            z = false;
        }
        ew1Var.r(m14Var, wallPaper, z, null, false);
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                o97 o97Var = gw1Var.x5;
                if (o97Var != null) {
                    o97Var.d(null, gw1Var.l6);
                }
                gw1Var.D6();
                return;
            case 1:
                gw1Var.ra(1);
                return;
            case 2:
                gw1Var.getMessagesController().u5(null, gw1Var.f.id);
                return;
            case 4:
                gw1Var.finishFragment();
                return;
            case 5:
                ys1 ys1Var = gw1Var.E0;
                if (ys1Var != null) {
                    ys1Var.callOnClick();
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
                gw1Var.showDialog(new du1(gw1Var, gw1Var.getParentActivity(), gw1Var));
                return;
            case 13:
                gw1Var.i6();
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    return;
                }
                return;
            case 14:
                o97 o97Var2 = gw1Var.x5;
                if (o97Var2 != null && o97Var2.d != null) {
                    gw1Var.ra(0);
                    return;
                }
                return;
            case 15:
                gw1Var.D7(true);
                return;
            case 23:
                k97 k97Var = (k97) gw1Var.X4.get(Integer.valueOf(gw1Var.Z4));
                if (k97Var == null) {
                    k97Var = (k97) gw1Var.G6[0].get(gw1Var.Z4);
                }
                gw1Var.Kc(k97Var);
                return;
            default:
                g67 adapter = gw1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                l67 l67Var = adapter.W;
                if (l67Var != null) {
                    l67Var.a(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean run() {
        gw1 gw1Var = this.b;
        if (gw1Var.h == null && !gw1Var.Z7()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    @Override
    public final void f(TLRPC.User user) {
    }

    @Override
    public final void onError(Throwable th) {
    }
}
