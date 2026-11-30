package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
public final class gl1 implements ea2, ed, jg7, xr5, bs5, t59, oz4, rz1, x41, y41, ResultCallback, b99, jd5, ku2, hv1, gl4 {
    public final byte a;
    public final cv1 b;

    public gl1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void A(boolean z) {
        cv1 cv1Var = this.b;
        ep7 notificationCenter = cv1Var.getNotificationCenter();
        int i = ep7.s;
        notificationCenter.n(cv1Var, i);
        cv1Var.getNotificationCenter().k(i, new Object[0]);
        cv1Var.finishFragment();
        cv1Var.getNotificationCenter().k(ep7.K2, Long.valueOf(cv1Var.l6), cv1Var.f, cv1Var.e, Boolean.valueOf(z));
    }

    @Override
    public final void a() {
        cv1 cv1Var = this.b;
        if (cv1Var.N3 == null && cv1Var.getParentActivity() != null) {
            cv1Var.h6();
            cv1Var.N3.m(cv1Var.l6, cv1Var.f, 8);
        }
    }

    @Override
    public final void b(TLRPC.Document document) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.r8(document);
                return;
            default:
                cv1Var.s8(document);
                return;
        }
    }

    @Override
    public final void c(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                cv1 cv1Var = this.b;
                if (cv1Var.getParentActivity() != null && cv1Var.getParentActivity() != null) {
                    jq1 jq1Var = new jq1(cv1Var, cv1Var, cv1Var.getParentActivity(), cv1Var.Ca, arrayList);
                    boolean X7 = cv1Var.X7();
                    jq1Var.i0 = X7;
                    jq1Var.n = X7;
                    jq1Var.p0 = false;
                    cv1Var.L5(false);
                    cv1Var.showDialog(jq1Var);
                    return;
                }
                return;
            default:
                cv1 cv1Var2 = this.b;
                if (cv1Var2.getParentActivity() != null && cv1Var2.getParentActivity() != null) {
                    op1 op1Var = new op1(cv1Var2, cv1Var2, cv1Var2.getParentActivity(), cv1Var2.Ca, arrayList);
                    boolean X72 = cv1Var2.X7();
                    op1Var.i0 = X72;
                    op1Var.n = X72;
                    op1Var.p0 = false;
                    cv1Var2.L5(false);
                    cv1Var2.showDialog(op1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean e(int i, View view) {
        cv1 cv1Var = this.b;
        boolean z = false;
        if (cv1Var.getParentActivity() != null) {
            v27 adapter = cv1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                v27 adapter2 = cv1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = cv1Var.X1.getAdapter().J(i - 1);
                if (J instanceof s27) {
                    s27 s27Var = (s27) J;
                    if (cv1Var.X1.getAdapter().K != null && uac.h) {
                        cv1Var.a0.setFieldText("");
                        pr1 pr1Var = cv1Var.a0;
                        String str = s27Var.a;
                        TLRPC.Chat chat = cv1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        pr1Var.L1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (cv1Var.X1.getAdapter().K != null) {
                        if (uac.h) {
                            cv1Var.a0.setFieldText("");
                            pr1 pr1Var2 = cv1Var.a0;
                            String str2 = (String) J;
                            TLRPC.Chat chat2 = cv1Var.e;
                            if (chat2 != null && chat2.megagroup) {
                                z = true;
                            }
                            pr1Var2.L1(null, str2, true, z);
                            return true;
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var.Ca, cv1Var.getParentActivity());
                        String M0 = sc6.M0(2131689472, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = sc6.M0(2131752019, null);
                        alertDialog$Builder.j(sc6.M0(2131752056, null), new gl1(cv1Var, (byte) 22));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        cv1Var.showDialog(hdVar);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
        cv1 cv1Var = this.b;
        cv1Var.getMessagesController().l(cv1Var.e, cv1Var, arrayList, i, null, null, null);
        cv1Var.getMessagesController().f2(cv1Var.l6, cv1Var.f, cv1Var.e);
        cv1Var.yd(true);
        cv1Var.Vc(true);
    }

    @Override
    public final void g(boolean z, boolean z2) {
        cv1 cv1Var = this.b;
        cv1Var.b1.j(cv1Var.Da.b(), z, z2);
    }

    @Override
    public final void h(int i) {
        cv1 cv1Var = this.b;
        if (i == 1) {
            cv1Var.ja();
        } else if (i == 2) {
            cv1Var.W9();
        } else if (i == 3) {
            cv1Var.R4 = true;
            cv1Var.getMessagesController().v1(cv1Var.l6, cv1Var.c(), cv1Var.A1, true, new vm1(cv1Var, (byte) 0));
        } else if (i == 4) {
            cv1Var.R4 = true;
            cv1Var.getMessagesController().v1(cv1Var.l6, cv1Var.c(), cv1Var.B1, false, new vm1(cv1Var, (byte) 1));
        } else if (i == 6) {
            cv1Var.x7(true);
        } else if (i == 5) {
            cv1Var.x7(false);
        } else if (i == 0) {
            g41 g41Var = cv1Var.Y1;
            if (g41Var != null) {
                g41Var.s1(0, null);
            }
            cv1Var.ma();
        }
    }

    @Override
    public final void onComplete(Object obj) {
        boolean z;
        nz3 nz3Var = (nz3) obj;
        cv1 cv1Var = this.b;
        av1 av1Var = cv1Var.Ca;
        TLRPC.WallPaper wallPaper = av1Var.g;
        if (cv1Var.h6 != 0) {
            z = true;
        } else {
            z = false;
        }
        av1Var.q(nz3Var, wallPaper, z, null, false);
    }

    @Override
    public final void q(int i) {
        this.b.M7(i);
    }

    @Override
    public final boolean run() {
        cv1 cv1Var = this.b;
        if (cv1Var.h == null && !cv1Var.Z7()) {
            return false;
        }
        return true;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 2:
                c67 c67Var = cv1Var.x5;
                if (c67Var != null) {
                    c67Var.d(null, cv1Var.l6);
                }
                cv1Var.C6();
                return;
            case 3:
                cv1Var.ra(1);
                return;
            case 4:
                cv1Var.getMessagesController().t5(null, cv1Var.f.id);
                return;
            case 5:
            case 7:
            case 8:
            case 9:
            case 12:
            case 14:
            case 17:
            case 18:
            default:
                v27 adapter = cv1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                a37 a37Var = adapter.W;
                if (a37Var != null) {
                    a37Var.a(false);
                    return;
                }
                return;
            case 6:
                cv1Var.finishFragment();
                return;
            case 10:
                cv1Var.getClass();
                cv1Var.showDialog(new zs1(cv1Var, cv1Var.getParentActivity(), cv1Var));
                return;
            case 11:
                cv1Var.h6();
                UndoView undoView = cv1Var.N3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    return;
                }
                return;
            case 13:
                cv1Var.getLocationController().k(cv1Var.l6);
                return;
            case 15:
                c67 c67Var2 = cv1Var.x5;
                if (c67Var2 != null && c67Var2.d != null) {
                    cv1Var.ra(0);
                    return;
                }
                return;
            case 16:
                cv1Var.D7(true);
                return;
            case 19:
                y57 y57Var = (y57) cv1Var.X4.get(Integer.valueOf(cv1Var.Z4));
                if (y57Var == null) {
                    y57Var = (y57) cv1Var.G6[0].get(cv1Var.Z4);
                }
                cv1Var.Ic(y57Var);
                return;
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    @Override
    public final void d(TLRPC.User user) {
    }

    @Override
    public final void onError(Throwable th) {
    }
}
