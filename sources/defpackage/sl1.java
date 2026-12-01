package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
public final class sl1 implements za2, ed, ni7, yt5, cu5, c89, g15, c02, i51, j51, ResultCallback, jb9, mf5, ev2, tv1, jm4 {
    public final byte a;
    public final ov1 b;

    public sl1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void a() {
        ov1 ov1Var = this.b;
        if (ov1Var.N3 == null && ov1Var.getParentActivity() != null) {
            ov1Var.h6();
            ov1Var.N3.m(ov1Var.l6, ov1Var.f, 8);
        }
    }

    @Override
    public final void b(TLRPC.Document document) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.q8(document);
                return;
            default:
                ov1Var.r8(document);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        ov1 ov1Var = this.b;
        boolean z = false;
        if (ov1Var.getParentActivity() != null) {
            w47 adapter = ov1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                w47 adapter2 = ov1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = ov1Var.X1.getAdapter().J(i - 1);
                if (J instanceof t47) {
                    t47 t47Var = (t47) J;
                    if (ov1Var.X1.getAdapter().K != null && gdc.h) {
                        ov1Var.a0.setFieldText("");
                        as1 as1Var = ov1Var.a0;
                        String str = t47Var.a;
                        TLRPC.Chat chat = ov1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        as1Var.L1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (ov1Var.X1.getAdapter().K != null) {
                        if (gdc.h) {
                            ov1Var.a0.setFieldText("");
                            as1 as1Var2 = ov1Var.a0;
                            String str2 = (String) J;
                            TLRPC.Chat chat2 = ov1Var.e;
                            if (chat2 != null && chat2.megagroup) {
                                z = true;
                            }
                            as1Var2.L1(null, str2, true, z);
                            return true;
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var.Da, ov1Var.getParentActivity());
                        String M0 = ve6.M0(2131689472, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ve6.M0(2131752019, null);
                        alertDialog$Builder.j(ve6.M0(2131752056, null), new sl1(ov1Var, (byte) 22));
                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                        ov1Var.showDialog(hdVar);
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
                ov1 ov1Var = this.b;
                if (ov1Var.getParentActivity() != null && ov1Var.getParentActivity() != null) {
                    vq1 vq1Var = new vq1(ov1Var, ov1Var, ov1Var.getParentActivity(), ov1Var.Da, arrayList);
                    boolean W7 = ov1Var.W7();
                    vq1Var.g0 = W7;
                    vq1Var.h = W7;
                    vq1Var.n0 = false;
                    ov1Var.L5(false);
                    ov1Var.showDialog(vq1Var);
                    return;
                }
                return;
            default:
                ov1 ov1Var2 = this.b;
                if (ov1Var2.getParentActivity() != null && ov1Var2.getParentActivity() != null) {
                    aq1 aq1Var = new aq1(ov1Var2, ov1Var2, ov1Var2.getParentActivity(), ov1Var2.Da, arrayList);
                    boolean W72 = ov1Var2.W7();
                    aq1Var.g0 = W72;
                    aq1Var.h = W72;
                    aq1Var.n0 = false;
                    ov1Var2.L5(false);
                    ov1Var2.showDialog(aq1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(boolean z, boolean z2) {
        ov1 ov1Var = this.b;
        ov1Var.b1.j(ov1Var.Ea.b(), z, z2);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        ov1 ov1Var = this.b;
        ov1Var.getMessagesController().l(ov1Var.e, ov1Var, arrayList, i, null, null, null);
        ov1Var.getMessagesController().f2(ov1Var.l6, ov1Var.f, ov1Var.e);
        ov1Var.xd(true);
        ov1Var.Uc(true);
    }

    @Override
    public final void h(int i) {
        ov1 ov1Var = this.b;
        if (i == 1) {
            ov1Var.ia();
        } else if (i == 2) {
            ov1Var.V9();
        } else if (i == 3) {
            ov1Var.R4 = true;
            ov1Var.getMessagesController().v1(ov1Var.l6, ov1Var.c(), ov1Var.A1, true, new hn1(ov1Var, (byte) 0));
        } else if (i == 4) {
            ov1Var.R4 = true;
            ov1Var.getMessagesController().v1(ov1Var.l6, ov1Var.c(), ov1Var.B1, false, new hn1(ov1Var, (byte) 1));
        } else if (i == 6) {
            ov1Var.w7(true);
        } else if (i == 5) {
            ov1Var.w7(false);
        } else if (i == 0) {
            r41 r41Var = ov1Var.Y1;
            if (r41Var != null) {
                r41Var.U0(0, null);
            }
            ov1Var.la();
        }
    }

    @Override
    public final void i(boolean z) {
        ov1 ov1Var = this.b;
        nr7 notificationCenter = ov1Var.getNotificationCenter();
        int i = nr7.s;
        notificationCenter.n(ov1Var, i);
        ov1Var.getNotificationCenter().k(i, new Object[0]);
        ov1Var.finishFragment();
        ov1Var.getNotificationCenter().k(nr7.J2, Long.valueOf(ov1Var.l6), ov1Var.f, ov1Var.e, Boolean.valueOf(z));
    }

    @Override
    public final void o(int i) {
        this.b.L7(i);
    }

    @Override
    public final void onComplete(Object obj) {
        boolean z;
        n04 n04Var = (n04) obj;
        ov1 ov1Var = this.b;
        mv1 mv1Var = ov1Var.Da;
        TLRPC.WallPaper wallPaper = mv1Var.g;
        if (ov1Var.h6 != 0) {
            z = true;
        } else {
            z = false;
        }
        mv1Var.q(n04Var, wallPaper, z, null, false);
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 2:
                e87 e87Var = ov1Var.x5;
                if (e87Var != null) {
                    e87Var.d(null, ov1Var.l6);
                }
                ov1Var.C6();
                return;
            case 3:
                ov1Var.qa(1);
                return;
            case 4:
                ov1Var.getMessagesController().t5(null, ov1Var.f.id);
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
                w47 adapter = ov1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                b57 b57Var = adapter.W;
                if (b57Var != null) {
                    b57Var.a(false);
                    return;
                }
                return;
            case 6:
                ov1Var.finishFragment();
                return;
            case 10:
                ov1Var.getClass();
                ov1Var.showDialog(new lt1(ov1Var, ov1Var.getParentActivity(), ov1Var));
                return;
            case 11:
                ov1Var.h6();
                UndoView undoView = ov1Var.N3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    return;
                }
                return;
            case 13:
                ov1Var.getLocationController().k(ov1Var.l6);
                return;
            case 15:
                e87 e87Var2 = ov1Var.x5;
                if (e87Var2 != null && e87Var2.d != null) {
                    ov1Var.qa(0);
                    return;
                }
                return;
            case 16:
                ov1Var.C7(true);
                return;
            case 19:
                a87 a87Var = (a87) ov1Var.X4.get(Integer.valueOf(ov1Var.Z4));
                if (a87Var == null) {
                    a87Var = (a87) ov1Var.G6[0].get(ov1Var.Z4);
                }
                ov1Var.Hc(a87Var);
                return;
        }
    }

    @Override
    public final boolean run() {
        ov1 ov1Var = this.b;
        if (ov1Var.h == null && !ov1Var.Y7()) {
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
