package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
public final class gl1 implements fa2, fd, mh7, at5, et5, z69, j05, rz1, x41, y41, ResultCallback, ha9, ne5, lu2, hv1, ll4 {
    public final byte a;
    public final cv1 b;

    public gl1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void A(boolean z) {
        cv1 cv1Var = this.b;
        lq7 notificationCenter = cv1Var.getNotificationCenter();
        int i = lq7.s;
        notificationCenter.n(cv1Var, i);
        cv1Var.getNotificationCenter().k(i, new Object[0]);
        cv1Var.finishFragment();
        cv1Var.getNotificationCenter().k(lq7.J2, Long.valueOf(cv1Var.l6), cv1Var.f, cv1Var.e, Boolean.valueOf(z));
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
                cv1Var.q8(document);
                return;
            default:
                cv1Var.r8(document);
                return;
        }
    }

    @Override
    public final void c(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                cv1 cv1Var = this.b;
                if (cv1Var.getParentActivity() != null && cv1Var.getParentActivity() != null) {
                    jq1 jq1Var = new jq1(cv1Var, cv1Var, cv1Var.getParentActivity(), cv1Var.Da, arrayList);
                    boolean W7 = cv1Var.W7();
                    jq1Var.i0 = W7;
                    jq1Var.n = W7;
                    jq1Var.p0 = false;
                    cv1Var.L5(false);
                    cv1Var.showDialog(jq1Var);
                    return;
                }
                return;
            default:
                cv1 cv1Var2 = this.b;
                if (cv1Var2.getParentActivity() != null && cv1Var2.getParentActivity() != null) {
                    op1 op1Var = new op1(cv1Var2, cv1Var2, cv1Var2.getParentActivity(), cv1Var2.Da, arrayList);
                    boolean W72 = cv1Var2.W7();
                    op1Var.i0 = W72;
                    op1Var.n = W72;
                    op1Var.p0 = false;
                    cv1Var2.L5(false);
                    cv1Var2.showDialog(op1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        cv1 cv1Var = this.b;
        boolean z = false;
        if (cv1Var.getParentActivity() != null) {
            x37 adapter = cv1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                x37 adapter2 = cv1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = cv1Var.X1.getAdapter().J(i - 1);
                if (J instanceof u37) {
                    u37 u37Var = (u37) J;
                    if (cv1Var.X1.getAdapter().K != null && bcc.h) {
                        cv1Var.a0.setFieldText("");
                        pr1 pr1Var = cv1Var.a0;
                        String str = u37Var.a;
                        TLRPC.Chat chat = cv1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        pr1Var.L1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (cv1Var.X1.getAdapter().K != null) {
                        if (bcc.h) {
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
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var.Da, cv1Var.getParentActivity());
                        String M0 = xd6.M0(2131689472, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.S = M0;
                        idVar.U = xd6.M0(2131752019, null);
                        alertDialog$Builder.j(xd6.M0(2131752056, null), new gl1(cv1Var, (byte) 22));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        cv1Var.showDialog(idVar);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        cv1 cv1Var = this.b;
        cv1Var.b1.j(cv1Var.Ea.b(), z, z2);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        cv1 cv1Var = this.b;
        cv1Var.getMessagesController().l(cv1Var.e, cv1Var, arrayList, i, null, null, null);
        cv1Var.getMessagesController().f2(cv1Var.l6, cv1Var.f, cv1Var.e);
        cv1Var.yd(true);
        cv1Var.Vc(true);
    }

    @Override
    public final void h(int i) {
        cv1 cv1Var = this.b;
        if (i == 1) {
            cv1Var.ia();
        } else if (i == 2) {
            cv1Var.V9();
        } else if (i == 3) {
            cv1Var.R4 = true;
            cv1Var.getMessagesController().v1(cv1Var.l6, cv1Var.c(), cv1Var.A1, true, new vm1(cv1Var, (byte) 0));
        } else if (i == 4) {
            cv1Var.R4 = true;
            cv1Var.getMessagesController().v1(cv1Var.l6, cv1Var.c(), cv1Var.B1, false, new vm1(cv1Var, (byte) 1));
        } else if (i == 6) {
            cv1Var.w7(true);
        } else if (i == 5) {
            cv1Var.w7(false);
        } else if (i == 0) {
            g41 g41Var = cv1Var.Y1;
            if (g41Var != null) {
                g41Var.s1(0, null);
            }
            cv1Var.la();
        }
    }

    @Override
    public final void j(int i) {
        this.b.L7(i);
    }

    @Override
    public final void onComplete(Object obj) {
        boolean z;
        qz3 qz3Var = (qz3) obj;
        cv1 cv1Var = this.b;
        av1 av1Var = cv1Var.Da;
        TLRPC.WallPaper wallPaper = av1Var.g;
        if (cv1Var.h6 != 0) {
            z = true;
        } else {
            z = false;
        }
        av1Var.q(qz3Var, wallPaper, z, null, false);
    }

    @Override
    public final boolean run() {
        cv1 cv1Var = this.b;
        if (cv1Var.h == null && !cv1Var.Y7()) {
            return false;
        }
        return true;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 2:
                e77 e77Var = cv1Var.x5;
                if (e77Var != null) {
                    e77Var.d(null, cv1Var.l6);
                }
                cv1Var.C6();
                return;
            case 3:
                cv1Var.qa(1);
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
                x37 adapter = cv1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                c47 c47Var = adapter.W;
                if (c47Var != null) {
                    c47Var.a(false);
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
                e77 e77Var2 = cv1Var.x5;
                if (e77Var2 != null && e77Var2.d != null) {
                    cv1Var.qa(0);
                    return;
                }
                return;
            case 16:
                cv1Var.C7(true);
                return;
            case 19:
                a77 a77Var = (a77) cv1Var.X4.get(Integer.valueOf(cv1Var.Z4));
                if (a77Var == null) {
                    a77Var = (a77) cv1Var.G6[0].get(cv1Var.Z4);
                }
                cv1Var.Ic(a77Var);
                return;
        }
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
