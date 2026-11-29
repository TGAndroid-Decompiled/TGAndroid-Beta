package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
public final class em1 implements bb2, fe, fh7, ss5, ws5, b69, k05, n02, w51, x51, ResultCallback, k99, fe5, gv2, ew1, ol4 {
    public final byte a;
    public final zv1 b;

    public em1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void A(boolean z) {
        zv1 zv1Var = this.b;
        op7 notificationCenter = zv1Var.getNotificationCenter();
        int i = op7.s;
        notificationCenter.n(zv1Var, i);
        zv1Var.getNotificationCenter().k(i, new Object[0]);
        zv1Var.finishFragment();
        zv1Var.getNotificationCenter().k(op7.J2, Long.valueOf(zv1Var.l6), zv1Var.f, zv1Var.e, Boolean.valueOf(z));
    }

    @Override
    public final void a() {
        zv1 zv1Var = this.b;
        if (zv1Var.N3 == null && zv1Var.getParentActivity() != null) {
            zv1Var.i6();
            zv1Var.N3.m(zv1Var.l6, zv1Var.f, 8);
        }
    }

    @Override
    public final void b(TLRPC.Document document) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.s8(document);
                return;
            default:
                zv1Var.t8(document);
                return;
        }
    }

    @Override
    public final void c(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                zv1 zv1Var = this.b;
                if (zv1Var.getParentActivity() != null && zv1Var.getParentActivity() != null) {
                    hr1 hr1Var = new hr1(zv1Var, zv1Var, zv1Var.getParentActivity(), zv1Var.Ca, arrayList);
                    boolean Y7 = zv1Var.Y7();
                    hr1Var.i0 = Y7;
                    hr1Var.n = Y7;
                    hr1Var.p0 = false;
                    zv1Var.M5(false);
                    zv1Var.showDialog(hr1Var);
                    return;
                }
                return;
            default:
                zv1 zv1Var2 = this.b;
                if (zv1Var2.getParentActivity() != null && zv1Var2.getParentActivity() != null) {
                    mq1 mq1Var = new mq1(zv1Var2, zv1Var2, zv1Var2.getParentActivity(), zv1Var2.Ca, arrayList);
                    boolean Y72 = zv1Var2.Y7();
                    mq1Var.i0 = Y72;
                    mq1Var.n = Y72;
                    mq1Var.p0 = false;
                    zv1Var2.M5(false);
                    zv1Var2.showDialog(mq1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        zv1 zv1Var = this.b;
        boolean z = false;
        if (zv1Var.getParentActivity() != null) {
            p37 adapter = zv1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                p37 adapter2 = zv1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = zv1Var.X1.getAdapter().J(i - 1);
                if (J instanceof m37) {
                    m37 m37Var = (m37) J;
                    if (zv1Var.X1.getAdapter().K != null && fbc.h) {
                        zv1Var.a0.setFieldText("");
                        ns1 ns1Var = zv1Var.a0;
                        String str = m37Var.a;
                        TLRPC.Chat chat = zv1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        ns1Var.N1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (zv1Var.X1.getAdapter().K != null) {
                        if (fbc.h) {
                            zv1Var.a0.setFieldText("");
                            ns1 ns1Var2 = zv1Var.a0;
                            String str2 = (String) J;
                            TLRPC.Chat chat2 = zv1Var.e;
                            if (chat2 != null && chat2.megagroup) {
                                z = true;
                            }
                            ns1Var2.N1(null, str2, true, z);
                            return true;
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.Ca, zv1Var.getParentActivity());
                        String M0 = nd6.M0(2131689472, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.M0(2131751995, null);
                        alertDialog$Builder.j(nd6.M0(2131752032, null), new em1(zv1Var, (byte) 22));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        zv1Var.showDialog(ieVar);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void e(boolean z, boolean z2) {
        zv1 zv1Var = this.b;
        zv1Var.b1.j(zv1Var.Da.b(), z, z2);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        zv1 zv1Var = this.b;
        zv1Var.getMessagesController().l(zv1Var.e, zv1Var, arrayList, i, null, null, null);
        zv1Var.getMessagesController().g2(zv1Var.l6, zv1Var.f, zv1Var.e);
        zv1Var.Ad(true);
        zv1Var.Xc(true);
    }

    @Override
    public final void h(int i) {
        zv1 zv1Var = this.b;
        if (i == 1) {
            zv1Var.ka();
        } else if (i == 2) {
            zv1Var.X9();
        } else if (i == 3) {
            zv1Var.R4 = true;
            zv1Var.getMessagesController().w1(zv1Var.l6, zv1Var.c(), zv1Var.A1, true, new tn1(zv1Var, (byte) 0));
        } else if (i == 4) {
            zv1Var.R4 = true;
            zv1Var.getMessagesController().w1(zv1Var.l6, zv1Var.c(), zv1Var.B1, false, new tn1(zv1Var, (byte) 1));
        } else if (i == 6) {
            zv1Var.y7(true);
        } else if (i == 5) {
            zv1Var.y7(false);
        } else if (i == 0) {
            f51 f51Var = zv1Var.Y1;
            if (f51Var != null) {
                f51Var.s1(0, null);
            }
            zv1Var.na();
        }
    }

    @Override
    public final void onComplete(Object obj) {
        boolean z;
        j04 j04Var = (j04) obj;
        zv1 zv1Var = this.b;
        xv1 xv1Var = zv1Var.Ca;
        TLRPC.WallPaper wallPaper = xv1Var.g;
        if (zv1Var.h6 != 0) {
            z = true;
        } else {
            z = false;
        }
        xv1Var.q(j04Var, wallPaper, z, null, false);
    }

    @Override
    public final void p(int i) {
        this.b.N7(i);
    }

    @Override
    public final boolean run() {
        zv1 zv1Var = this.b;
        if (zv1Var.h == null && !zv1Var.a8()) {
            return false;
        }
        return true;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 2:
                w67 w67Var = zv1Var.x5;
                if (w67Var != null) {
                    w67Var.d(null, zv1Var.l6);
                }
                zv1Var.D6();
                return;
            case 3:
                zv1Var.sa(1);
                return;
            case 4:
                zv1Var.getMessagesController().u5(null, zv1Var.f.id);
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
                p37 adapter = zv1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                u37 u37Var = adapter.W;
                if (u37Var != null) {
                    u37Var.a(false);
                    return;
                }
                return;
            case 6:
                zv1Var.finishFragment();
                return;
            case 10:
                zv1Var.getClass();
                zv1Var.showDialog(new xt1(zv1Var, zv1Var.getParentActivity(), zv1Var));
                return;
            case 11:
                zv1Var.i6();
                UndoView undoView = zv1Var.N3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    return;
                }
                return;
            case 13:
                zv1Var.getLocationController().k(zv1Var.l6);
                return;
            case 15:
                w67 w67Var2 = zv1Var.x5;
                if (w67Var2 != null && w67Var2.d != null) {
                    zv1Var.sa(0);
                    return;
                }
                return;
            case 16:
                zv1Var.E7(true);
                return;
            case 19:
                s67 s67Var = (s67) zv1Var.X4.get(Integer.valueOf(zv1Var.Z4));
                if (s67Var == null) {
                    s67Var = (s67) zv1Var.G6[0].get(zv1Var.Z4);
                }
                zv1Var.Kc(s67Var);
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
