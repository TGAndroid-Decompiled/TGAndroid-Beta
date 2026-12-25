package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
public final class fo1 implements we, hs7, q36, u36, gk9, p4d, ea5, s22, x71, y71, uo5, yy2, ResultCallback, kn9, cy1 {
    public final byte a;
    public final wx1 b;

    public fo1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void a(View view, RectF rectF) {
        wx1 wx1Var = this.b;
        wx1Var.m1.e0(rectF.top - wx1Var.q1.getBackgroundTranslationY(), rectF.left, 0.0f, wx1Var.q1.getBackgroundSizeY());
    }

    @Override
    public final void b() {
        wx1 wx1Var = this.b;
        if (wx1Var.R3 == null && wx1Var.getParentActivity() != null) {
            wx1Var.o6();
            wx1Var.R3.m(wx1Var.p6, wx1Var.f, 8);
        }
    }

    @Override
    public final void c(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                wx1 wx1Var = this.b;
                if (wx1Var.getParentActivity() != null && wx1Var.getParentActivity() != null) {
                    ft1 ft1Var = new ft1(wx1Var, wx1Var, wx1Var.getParentActivity(), wx1Var.Ma, arrayList);
                    boolean d8 = wx1Var.d8();
                    ft1Var.j0 = d8;
                    ft1Var.h = d8;
                    ft1Var.q0 = false;
                    wx1Var.S5(false);
                    wx1Var.showDialog(ft1Var);
                    return;
                }
                return;
            default:
                wx1 wx1Var2 = this.b;
                if (wx1Var2.getParentActivity() != null && wx1Var2.getParentActivity() != null) {
                    os1 os1Var = new os1(wx1Var2, wx1Var2, wx1Var2.getParentActivity(), wx1Var2.Ma, arrayList);
                    boolean d82 = wx1Var2.d8();
                    os1Var.j0 = d82;
                    os1Var.h = d82;
                    os1Var.q0 = false;
                    wx1Var2.S5(false);
                    wx1Var2.showDialog(os1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        wx1 wx1Var = this.b;
        boolean z = false;
        if (wx1Var.getParentActivity() != null) {
            ne7 adapter = wx1Var.b2.getAdapter();
            if ((adapter.M != null || adapter.N != null) && i != 0) {
                ne7 adapter2 = wx1Var.b2.getAdapter();
                if (adapter2.A0 != null && !adapter2.l0) {
                    return false;
                }
                Object J = wx1Var.b2.getAdapter().J(i - 1);
                if (J instanceof ke7) {
                    ke7 ke7Var = (ke7) J;
                    if (wx1Var.b2.getAdapter().N != null && zrc.h) {
                        wx1Var.e0.setFieldText("");
                        ju1 ju1Var = wx1Var.e0;
                        String str = ke7Var.a;
                        TLRPC.Chat chat = wx1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        ju1Var.R1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (wx1Var.b2.getAdapter().N != null) {
                        if (zrc.h) {
                            wx1Var.e0.setFieldText("");
                            ju1 ju1Var2 = wx1Var.e0;
                            String str2 = (String) J;
                            TLRPC.Chat chat2 = wx1Var.e;
                            if (chat2 != null && chat2.megagroup) {
                                z = true;
                            }
                            ju1Var2.R1(null, str2, true, z);
                            return true;
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var.Ma, wx1Var.getParentActivity());
                        String M0 = uo6.M0(2131689472, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = uo6.M0(2131751985, null);
                        alertDialog$Builder.j(uo6.M0(2131752022, null), new fo1(wx1Var, (byte) 25));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        wx1Var.showDialog(efVar);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
        wx1 wx1Var = this.b;
        wx1Var.getMessagesController().l(wx1Var.e, wx1Var, arrayList, i, null, null, null);
        wx1Var.getMessagesController().j2(wx1Var.p6, wx1Var.f, wx1Var.e);
        wx1Var.Od(true);
        wx1Var.ld(true);
    }

    @Override
    public final void g(boolean z, boolean z2) {
        wx1 wx1Var = this.b;
        wx1Var.f1.j(wx1Var.Na.b(), z, z2);
    }

    @Override
    public final void h(int i) {
        wx1 wx1Var = this.b;
        if (i == 1) {
            wx1Var.ra();
        } else if (i == 2) {
            wx1Var.ea();
        } else if (i == 3) {
            wx1Var.V4 = true;
            wx1Var.getMessagesController().z1(wx1Var.p6, wx1Var.c(), wx1Var.E1, true, new rp1(wx1Var, (byte) 0));
        } else if (i == 4) {
            wx1Var.V4 = true;
            wx1Var.getMessagesController().z1(wx1Var.p6, wx1Var.c(), wx1Var.F1, false, new rp1(wx1Var, (byte) 1));
        } else if (i == 6) {
            wx1Var.D7(true);
        } else if (i == 5) {
            wx1Var.D7(false);
        } else if (i == 0) {
            d71 d71Var = wx1Var.c2;
            if (d71Var != null) {
                d71Var.U0(0, null);
            }
            wx1Var.ua();
        }
    }

    @Override
    public final void l(int i) {
        this.b.S7(i);
    }

    @Override
    public final void onComplete(Object obj) {
        boolean z;
        f64 f64Var = (f64) obj;
        wx1 wx1Var = this.b;
        ux1 ux1Var = wx1Var.Ma;
        TLRPC.WallPaper wallPaper = ux1Var.g;
        if (wx1Var.l6 != 0) {
            z = true;
        } else {
            z = false;
        }
        ux1Var.s(f64Var, wallPaper, z, null, false);
    }

    @Override
    public final void p(boolean z) {
        wx1 wx1Var = this.b;
        v28 notificationCenter = wx1Var.getNotificationCenter();
        int i = v28.s;
        notificationCenter.n(wx1Var, i);
        wx1Var.getNotificationCenter().k(i, new Object[0]);
        wx1Var.finishFragment();
        wx1Var.getNotificationCenter().k(v28.L2, Long.valueOf(wx1Var.p6), wx1Var.f, wx1Var.e, Boolean.valueOf(z));
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                uh7 uh7Var = wx1Var.B5;
                if (uh7Var != null) {
                    uh7Var.d(null, wx1Var.p6);
                }
                wx1Var.K6();
                return;
            case 1:
                wx1Var.za(1);
                return;
            case 2:
                wx1Var.getMessagesController().z5(null, wx1Var.f.id);
                return;
            case 4:
                wx1Var.finishFragment();
                return;
            case 5:
                ou1 ou1Var = wx1Var.I0;
                if (ou1Var != null) {
                    ou1Var.callOnClick();
                    return;
                }
                return;
            case 6:
                wx1Var.finishFragment();
                return;
            case 11:
                wx1Var.getLocationController().k(wx1Var.p6);
                return;
            case 13:
                wx1Var.getClass();
                wx1Var.showDialog(new sv1(wx1Var, wx1Var.getParentActivity(), wx1Var));
                return;
            case 14:
                wx1Var.o6();
                UndoView undoView = wx1Var.R3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    return;
                }
                return;
            case 15:
                uh7 uh7Var2 = wx1Var.B5;
                if (uh7Var2 != null && uh7Var2.d != null) {
                    wx1Var.za(0);
                    return;
                }
                return;
            case 16:
                wx1Var.J7(true);
                return;
            case 24:
                qh7 qh7Var = (qh7) wx1Var.b5.get(Integer.valueOf(wx1Var.d5));
                if (qh7Var == null) {
                    qh7Var = (qh7) wx1Var.K6[0].get(wx1Var.d5);
                }
                wx1Var.Wc(qh7Var);
                return;
            default:
                ne7 adapter = wx1Var.b2.getAdapter();
                adapter.x.c();
                adapter.M.clear();
                adapter.f();
                se7 se7Var = adapter.Z;
                if (se7Var != null) {
                    se7Var.a(false);
                    return;
                }
                return;
        }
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
