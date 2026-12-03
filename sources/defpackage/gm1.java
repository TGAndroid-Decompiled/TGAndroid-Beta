package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
public final class gm1 implements nb2, nd, gj7, tu5, xu5, v89, b25, q02, v51, w51, hg5, yv2, ResultCallback, cc9, hw1, cn4 {
    public final byte a;
    public final cw1 b;

    public gm1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void a() {
        cw1 cw1Var = this.b;
        if (cw1Var.N3 == null && cw1Var.getParentActivity() != null) {
            cw1Var.i6();
            cw1Var.N3.m(cw1Var.l6, cw1Var.f, 8);
        }
    }

    @Override
    public final void b(TLRPC.Document document) {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.r8(document);
                return;
            default:
                cw1Var.s8(document);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        cw1 cw1Var = this.b;
        boolean z = false;
        if (cw1Var.getParentActivity() != null) {
            q57 adapter = cw1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                q57 adapter2 = cw1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = cw1Var.X1.getAdapter().J(i - 1);
                if (J instanceof n57) {
                    n57 n57Var = (n57) J;
                    if (cw1Var.X1.getAdapter().K != null && dec.h) {
                        cw1Var.a0.setFieldText("");
                        os1 os1Var = cw1Var.a0;
                        String str = n57Var.a;
                        TLRPC.Chat chat = cw1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        os1Var.K1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (cw1Var.X1.getAdapter().K != null) {
                        if (dec.h) {
                            cw1Var.a0.setFieldText("");
                            os1 os1Var2 = cw1Var.a0;
                            String str2 = (String) J;
                            TLRPC.Chat chat2 = cw1Var.e;
                            if (chat2 != null && chat2.megagroup) {
                                z = true;
                            }
                            os1Var2.K1(null, str2, true, z);
                            return true;
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw1Var.Da, cw1Var.getParentActivity());
                        String M0 = qf6.M0(2131689472, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = qf6.M0(2131752019, null);
                        alertDialog$Builder.j(qf6.M0(2131752056, null), new gm1(cw1Var, (byte) 24));
                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                        cw1Var.showDialog(qdVar);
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
                cw1 cw1Var = this.b;
                if (cw1Var.getParentActivity() != null && cw1Var.getParentActivity() != null) {
                    jr1 jr1Var = new jr1(cw1Var, cw1Var, cw1Var.getParentActivity(), cw1Var.Da, arrayList);
                    boolean X7 = cw1Var.X7();
                    jr1Var.g0 = X7;
                    jr1Var.h = X7;
                    jr1Var.n0 = false;
                    cw1Var.M5(false);
                    cw1Var.showDialog(jr1Var);
                    return;
                }
                return;
            default:
                cw1 cw1Var2 = this.b;
                if (cw1Var2.getParentActivity() != null && cw1Var2.getParentActivity() != null) {
                    oq1 oq1Var = new oq1(cw1Var2, cw1Var2, cw1Var2.getParentActivity(), cw1Var2.Da, arrayList);
                    boolean X72 = cw1Var2.X7();
                    oq1Var.g0 = X72;
                    oq1Var.h = X72;
                    oq1Var.n0 = false;
                    cw1Var2.M5(false);
                    cw1Var2.showDialog(oq1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(boolean z, boolean z2) {
        cw1 cw1Var = this.b;
        cw1Var.b1.j(cw1Var.Ea.b(), z, z2);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        cw1 cw1Var = this.b;
        cw1Var.getMessagesController().l(cw1Var.e, cw1Var, arrayList, i, null, null, null);
        cw1Var.getMessagesController().f2(cw1Var.l6, cw1Var.f, cw1Var.e);
        cw1Var.zd(true);
        cw1Var.Wc(true);
    }

    @Override
    public final void h(int i) {
        cw1 cw1Var = this.b;
        if (i == 1) {
            cw1Var.ja();
        } else if (i == 2) {
            cw1Var.W9();
        } else if (i == 3) {
            cw1Var.R4 = true;
            cw1Var.getMessagesController().v1(cw1Var.l6, cw1Var.c(), cw1Var.A1, true, new vn1(cw1Var, (byte) 0));
        } else if (i == 4) {
            cw1Var.R4 = true;
            cw1Var.getMessagesController().v1(cw1Var.l6, cw1Var.c(), cw1Var.B1, false, new vn1(cw1Var, (byte) 1));
        } else if (i == 6) {
            cw1Var.x7(true);
        } else if (i == 5) {
            cw1Var.x7(false);
        } else if (i == 0) {
            e51 e51Var = cw1Var.Y1;
            if (e51Var != null) {
                e51Var.U0(0, null);
            }
            cw1Var.ma();
        }
    }

    @Override
    public final void i(boolean z) {
        cw1 cw1Var = this.b;
        es7 notificationCenter = cw1Var.getNotificationCenter();
        int i = es7.s;
        notificationCenter.n(cw1Var, i);
        cw1Var.getNotificationCenter().k(i, new Object[0]);
        cw1Var.finishFragment();
        cw1Var.getNotificationCenter().k(es7.J2, Long.valueOf(cw1Var.l6), cw1Var.f, cw1Var.e, Boolean.valueOf(z));
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 2:
                y87 y87Var = cw1Var.x5;
                if (y87Var != null) {
                    y87Var.d(null, cw1Var.l6);
                }
                cw1Var.D6();
                return;
            case 3:
                cw1Var.ra(1);
                return;
            case 4:
                cw1Var.getMessagesController().u5(null, cw1Var.f.id);
                return;
            case 6:
                cw1Var.finishFragment();
                return;
            case 11:
                cw1Var.getLocationController().k(cw1Var.l6);
                return;
            case 12:
                cw1Var.getClass();
                cw1Var.showDialog(new zt1(cw1Var, cw1Var.getParentActivity(), cw1Var));
                return;
            case 13:
                cw1Var.i6();
                UndoView undoView = cw1Var.N3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    return;
                }
                return;
            case 15:
                y87 y87Var2 = cw1Var.x5;
                if (y87Var2 != null && y87Var2.d != null) {
                    cw1Var.ra(0);
                    return;
                }
                return;
            case 16:
                cw1Var.D7(true);
                return;
            case 21:
                u87 u87Var = (u87) cw1Var.X4.get(Integer.valueOf(cw1Var.Z4));
                if (u87Var == null) {
                    u87Var = (u87) cw1Var.G6[0].get(cw1Var.Z4);
                }
                cw1Var.Ic(u87Var);
                return;
            default:
                q57 adapter = cw1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                v57 v57Var = adapter.W;
                if (v57Var != null) {
                    v57Var.a(false);
                    return;
                }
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
        i14 i14Var = (i14) obj;
        cw1 cw1Var = this.b;
        aw1 aw1Var = cw1Var.Da;
        TLRPC.WallPaper wallPaper = aw1Var.g;
        if (cw1Var.h6 != 0) {
            z = true;
        } else {
            z = false;
        }
        aw1Var.q(i14Var, wallPaper, z, null, false);
    }

    @Override
    public final boolean run() {
        cw1 cw1Var = this.b;
        if (cw1Var.h == null && !cw1Var.Z7()) {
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
