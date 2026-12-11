package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
public final class pm1 implements ud, qk7, iw5, mw5, jb9, u35, v02, f61, g61, yh5, fw2, ResultCallback, oe9, mw1, rn4 {
    public final byte a;
    public final hw1 b;

    public pm1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void a() {
        hw1 hw1Var = this.b;
        if (hw1Var.N3 == null && hw1Var.getParentActivity() != null) {
            hw1Var.j6();
            hw1Var.N3.m(hw1Var.l6, hw1Var.f, 8);
        }
    }

    @Override
    public final void b(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                hw1 hw1Var = this.b;
                if (hw1Var.getParentActivity() != null && hw1Var.getParentActivity() != null) {
                    rr1 rr1Var = new rr1(hw1Var, hw1Var, hw1Var.getParentActivity(), hw1Var.Ha, arrayList);
                    boolean Y7 = hw1Var.Y7();
                    rr1Var.g0 = Y7;
                    rr1Var.h = Y7;
                    rr1Var.n0 = false;
                    hw1Var.N5(false);
                    hw1Var.showDialog(rr1Var);
                    return;
                }
                return;
            default:
                hw1 hw1Var2 = this.b;
                if (hw1Var2.getParentActivity() != null && hw1Var2.getParentActivity() != null) {
                    wq1 wq1Var = new wq1(hw1Var2, hw1Var2, hw1Var2.getParentActivity(), hw1Var2.Ha, arrayList);
                    boolean Y72 = hw1Var2.Y7();
                    wq1Var.g0 = Y72;
                    wq1Var.h = Y72;
                    wq1Var.n0 = false;
                    hw1Var2.N5(false);
                    hw1Var2.showDialog(wq1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(int i) {
        hw1 hw1Var = this.b;
        if (i == 1) {
            hw1Var.ka();
        } else if (i == 2) {
            hw1Var.X9();
        } else if (i == 3) {
            hw1Var.R4 = true;
            hw1Var.getMessagesController().v1(hw1Var.l6, hw1Var.c(), hw1Var.A1, true, new bo1(hw1Var, (byte) 0));
        } else if (i == 4) {
            hw1Var.R4 = true;
            hw1Var.getMessagesController().v1(hw1Var.l6, hw1Var.c(), hw1Var.B1, false, new bo1(hw1Var, (byte) 1));
        } else if (i == 6) {
            hw1Var.y7(true);
        } else if (i == 5) {
            hw1Var.y7(false);
        } else if (i == 0) {
            o51 o51Var = hw1Var.Y1;
            if (o51Var != null) {
                o51Var.U0(0, null);
            }
            hw1Var.na();
        }
    }

    @Override
    public final boolean d(int i, View view) {
        hw1 hw1Var = this.b;
        boolean z = false;
        if (hw1Var.getParentActivity() != null) {
            y67 adapter = hw1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                y67 adapter2 = hw1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = hw1Var.X1.getAdapter().J(i - 1);
                if (J instanceof v67) {
                    v67 v67Var = (v67) J;
                    if (hw1Var.X1.getAdapter().K != null && hgc.h) {
                        hw1Var.a0.setFieldText("");
                        ws1 ws1Var = hw1Var.a0;
                        String str = v67Var.a;
                        TLRPC.Chat chat = hw1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        ws1Var.K1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (hw1Var.X1.getAdapter().K != null) {
                        if (hgc.h) {
                            hw1Var.a0.setFieldText("");
                            ws1 ws1Var2 = hw1Var.a0;
                            String str2 = (String) J;
                            TLRPC.Chat chat2 = hw1Var.e;
                            if (chat2 != null && chat2.megagroup) {
                                z = true;
                            }
                            ws1Var2.K1(null, str2, true, z);
                            return true;
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hw1Var.Ha, hw1Var.getParentActivity());
                        String M0 = jh6.M0(2131689472, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M0;
                        ceVar.U = jh6.M0(2131752021, null);
                        alertDialog$Builder.j(jh6.M0(2131752058, null), new pm1(hw1Var, (byte) 24));
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        hw1Var.showDialog(ceVar);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        hw1 hw1Var = this.b;
        hw1Var.b1.j(hw1Var.Ia.b(), z, z2);
    }

    @Override
    public final void f(boolean z) {
        hw1 hw1Var = this.b;
        ru7 notificationCenter = hw1Var.getNotificationCenter();
        int i = ru7.s;
        notificationCenter.n(hw1Var, i);
        hw1Var.getNotificationCenter().k(i, new Object[0]);
        hw1Var.finishFragment();
        hw1Var.getNotificationCenter().k(ru7.L2, Long.valueOf(hw1Var.l6), hw1Var.f, hw1Var.e, Boolean.valueOf(z));
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        hw1 hw1Var = this.b;
        hw1Var.getMessagesController().l(hw1Var.e, hw1Var, arrayList, i, null, null, null);
        hw1Var.getMessagesController().f2(hw1Var.l6, hw1Var.f, hw1Var.e);
        hw1Var.Cd(true);
        hw1Var.Zc(true);
    }

    @Override
    public final void o(int i) {
        this.b.N7(i);
    }

    @Override
    public final void onComplete(Object obj) {
        boolean z;
        p14 p14Var = (p14) obj;
        hw1 hw1Var = this.b;
        fw1 fw1Var = hw1Var.Ha;
        TLRPC.WallPaper wallPaper = fw1Var.g;
        if (hw1Var.h6 != 0) {
            z = true;
        } else {
            z = false;
        }
        fw1Var.r(p14Var, wallPaper, z, null, false);
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                ga7 ga7Var = hw1Var.x5;
                if (ga7Var != null) {
                    ga7Var.d(null, hw1Var.l6);
                }
                hw1Var.E6();
                return;
            case 1:
                hw1Var.sa(1);
                return;
            case 2:
                hw1Var.getMessagesController().u5(null, hw1Var.f.id);
                return;
            case 4:
                hw1Var.finishFragment();
                return;
            case 5:
                bt1 bt1Var = hw1Var.E0;
                if (bt1Var != null) {
                    bt1Var.callOnClick();
                    return;
                }
                return;
            case 6:
                hw1Var.finishFragment();
                return;
            case 10:
                hw1Var.getLocationController().k(hw1Var.l6);
                return;
            case 12:
                hw1Var.getClass();
                hw1Var.showDialog(new eu1(hw1Var, hw1Var.getParentActivity(), hw1Var));
                return;
            case 13:
                hw1Var.j6();
                UndoView undoView = hw1Var.N3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    return;
                }
                return;
            case 14:
                ga7 ga7Var2 = hw1Var.x5;
                if (ga7Var2 != null && ga7Var2.d != null) {
                    hw1Var.sa(0);
                    return;
                }
                return;
            case 15:
                hw1Var.E7(true);
                return;
            case 23:
                ca7 ca7Var = (ca7) hw1Var.X4.get(Integer.valueOf(hw1Var.Z4));
                if (ca7Var == null) {
                    ca7Var = (ca7) hw1Var.G6[0].get(hw1Var.Z4);
                }
                hw1Var.Lc(ca7Var);
                return;
            default:
                y67 adapter = hw1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                d77 d77Var = adapter.W;
                if (d77Var != null) {
                    d77Var.a(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean run() {
        hw1 hw1Var = this.b;
        if (hw1Var.h == null && !hw1Var.a8()) {
            long a = hw1Var.a();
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
    public final void g(TLRPC.User user) {
    }

    @Override
    public final void onError(Throwable th) {
    }
}
