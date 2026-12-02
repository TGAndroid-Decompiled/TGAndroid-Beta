package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
public final class fm1 implements mb2, md, gj7, su5, wu5, v89, a25, p02, u51, v51, ResultCallback, cc9, gg5, xv2, gw1, cn4 {
    public final byte a;
    public final bw1 b;

    public fm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void a() {
        bw1 bw1Var = this.b;
        if (bw1Var.N3 == null && bw1Var.getParentActivity() != null) {
            bw1Var.i6();
            bw1Var.N3.m(bw1Var.l6, bw1Var.f, 8);
        }
    }

    @Override
    public final void b(TLRPC.Document document) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.r8(document);
                return;
            default:
                bw1Var.s8(document);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        bw1 bw1Var = this.b;
        boolean z = false;
        if (bw1Var.getParentActivity() != null) {
            p57 adapter = bw1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                p57 adapter2 = bw1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = bw1Var.X1.getAdapter().J(i - 1);
                if (J instanceof m57) {
                    m57 m57Var = (m57) J;
                    if (bw1Var.X1.getAdapter().K != null && dec.h) {
                        bw1Var.a0.setFieldText("");
                        ns1 ns1Var = bw1Var.a0;
                        String str = m57Var.a;
                        TLRPC.Chat chat = bw1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        ns1Var.L1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (bw1Var.X1.getAdapter().K != null) {
                        if (dec.h) {
                            bw1Var.a0.setFieldText("");
                            ns1 ns1Var2 = bw1Var.a0;
                            String str2 = (String) J;
                            TLRPC.Chat chat2 = bw1Var.e;
                            if (chat2 != null && chat2.megagroup) {
                                z = true;
                            }
                            ns1Var2.L1(null, str2, true, z);
                            return true;
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.Da, bw1Var.getParentActivity());
                        String M0 = pf6.M0(2131689472, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = pf6.M0(2131752019, null);
                        alertDialog$Builder.j(pf6.M0(2131752056, null), new fm1(bw1Var, (byte) 22));
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        bw1Var.showDialog(pdVar);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void d(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                bw1 bw1Var = this.b;
                if (bw1Var.getParentActivity() != null && bw1Var.getParentActivity() != null) {
                    ir1 ir1Var = new ir1(bw1Var, bw1Var, bw1Var.getParentActivity(), bw1Var.Da, arrayList);
                    boolean X7 = bw1Var.X7();
                    ir1Var.g0 = X7;
                    ir1Var.h = X7;
                    ir1Var.n0 = false;
                    bw1Var.M5(false);
                    bw1Var.showDialog(ir1Var);
                    return;
                }
                return;
            default:
                bw1 bw1Var2 = this.b;
                if (bw1Var2.getParentActivity() != null && bw1Var2.getParentActivity() != null) {
                    nq1 nq1Var = new nq1(bw1Var2, bw1Var2, bw1Var2.getParentActivity(), bw1Var2.Da, arrayList);
                    boolean X72 = bw1Var2.X7();
                    nq1Var.g0 = X72;
                    nq1Var.h = X72;
                    nq1Var.n0 = false;
                    bw1Var2.M5(false);
                    bw1Var2.showDialog(nq1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(boolean z, boolean z2) {
        bw1 bw1Var = this.b;
        bw1Var.b1.j(bw1Var.Ea.b(), z, z2);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        bw1 bw1Var = this.b;
        bw1Var.getMessagesController().l(bw1Var.e, bw1Var, arrayList, i, null, null, null);
        bw1Var.getMessagesController().f2(bw1Var.l6, bw1Var.f, bw1Var.e);
        bw1Var.zd(true);
        bw1Var.Wc(true);
    }

    @Override
    public final void h(int i) {
        bw1 bw1Var = this.b;
        if (i == 1) {
            bw1Var.ja();
        } else if (i == 2) {
            bw1Var.W9();
        } else if (i == 3) {
            bw1Var.R4 = true;
            bw1Var.getMessagesController().v1(bw1Var.l6, bw1Var.c(), bw1Var.A1, true, new un1(bw1Var, (byte) 0));
        } else if (i == 4) {
            bw1Var.R4 = true;
            bw1Var.getMessagesController().v1(bw1Var.l6, bw1Var.c(), bw1Var.B1, false, new un1(bw1Var, (byte) 1));
        } else if (i == 6) {
            bw1Var.x7(true);
        } else if (i == 5) {
            bw1Var.x7(false);
        } else if (i == 0) {
            d51 d51Var = bw1Var.Y1;
            if (d51Var != null) {
                d51Var.U0(0, null);
            }
            bw1Var.ma();
        }
    }

    @Override
    public final void i(boolean z) {
        bw1 bw1Var = this.b;
        es7 notificationCenter = bw1Var.getNotificationCenter();
        int i = es7.s;
        notificationCenter.n(bw1Var, i);
        bw1Var.getNotificationCenter().k(i, new Object[0]);
        bw1Var.finishFragment();
        bw1Var.getNotificationCenter().k(es7.J2, Long.valueOf(bw1Var.l6), bw1Var.f, bw1Var.e, Boolean.valueOf(z));
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 2:
                x87 x87Var = bw1Var.x5;
                if (x87Var != null) {
                    x87Var.d(null, bw1Var.l6);
                }
                bw1Var.D6();
                return;
            case 3:
                bw1Var.ra(1);
                return;
            case 4:
                bw1Var.getMessagesController().s5(null, bw1Var.f.id);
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
                p57 adapter = bw1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                u57 u57Var = adapter.W;
                if (u57Var != null) {
                    u57Var.a(false);
                    return;
                }
                return;
            case 6:
                bw1Var.finishFragment();
                return;
            case 10:
                bw1Var.getClass();
                bw1Var.showDialog(new yt1(bw1Var, bw1Var.getParentActivity(), bw1Var));
                return;
            case 11:
                bw1Var.i6();
                UndoView undoView = bw1Var.N3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    return;
                }
                return;
            case 13:
                bw1Var.getLocationController().k(bw1Var.l6);
                return;
            case 15:
                x87 x87Var2 = bw1Var.x5;
                if (x87Var2 != null && x87Var2.d != null) {
                    bw1Var.ra(0);
                    return;
                }
                return;
            case 16:
                bw1Var.D7(true);
                return;
            case 19:
                t87 t87Var = (t87) bw1Var.X4.get(Integer.valueOf(bw1Var.Z4));
                if (t87Var == null) {
                    t87Var = (t87) bw1Var.G6[0].get(bw1Var.Z4);
                }
                bw1Var.Jc(t87Var);
                return;
        }
    }

    @Override
    public final void o(int i) {
        this.b.M7(i);
    }

    @Override
    public final void onComplete(Object obj) {
        boolean z;
        h14 h14Var = (h14) obj;
        bw1 bw1Var = this.b;
        zv1 zv1Var = bw1Var.Da;
        TLRPC.WallPaper wallPaper = zv1Var.g;
        if (bw1Var.h6 != 0) {
            z = true;
        } else {
            z = false;
        }
        zv1Var.q(h14Var, wallPaper, z, null, false);
    }

    @Override
    public final boolean run() {
        bw1 bw1Var = this.b;
        if (bw1Var.h == null && !bw1Var.Z7()) {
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
