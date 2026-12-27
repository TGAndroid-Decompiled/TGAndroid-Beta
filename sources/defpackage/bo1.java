package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
public final class bo1 implements ve, rs7, l36, p36, al9, gpe, aa5, n22, t71, u71, po5, sy2, ResultCallback, eo9, xx1 {
    public final byte a;
    public final rx1 b;

    public bo1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final void a(View view, RectF rectF) {
        rx1 rx1Var = this.b;
        rx1Var.m1.f0(rectF.top - rx1Var.q1.getBackgroundTranslationY(), rectF.left, 0.0f, rx1Var.q1.getBackgroundSizeY());
    }

    @Override
    public final void b() {
        rx1 rx1Var = this.b;
        if (rx1Var.R3 == null && rx1Var.getParentActivity() != null) {
            rx1Var.o6();
            rx1Var.R3.m(rx1Var.q6, rx1Var.f, 8);
        }
    }

    @Override
    public final void c(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                rx1 rx1Var = this.b;
                if (rx1Var.getParentActivity() != null && rx1Var.getParentActivity() != null) {
                    bt1 bt1Var = new bt1(rx1Var, rx1Var, rx1Var.getParentActivity(), rx1Var.Na, arrayList);
                    boolean g8 = rx1Var.g8();
                    bt1Var.j0 = g8;
                    bt1Var.h = g8;
                    bt1Var.q0 = false;
                    rx1Var.T5(false);
                    rx1Var.showDialog(bt1Var);
                    return;
                }
                return;
            default:
                rx1 rx1Var2 = this.b;
                if (rx1Var2.getParentActivity() != null && rx1Var2.getParentActivity() != null) {
                    ks1 ks1Var = new ks1(rx1Var2, rx1Var2, rx1Var2.getParentActivity(), rx1Var2.Na, arrayList);
                    boolean g82 = rx1Var2.g8();
                    ks1Var.j0 = g82;
                    ks1Var.h = g82;
                    ks1Var.q0 = false;
                    rx1Var2.T5(false);
                    rx1Var2.showDialog(ks1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(int i) {
        rx1 rx1Var = this.b;
        if (i == 1) {
            rx1Var.ua();
        } else if (i == 2) {
            rx1Var.ha();
        } else if (i == 3) {
            rx1Var.W4 = true;
            rx1Var.getMessagesController().z1(rx1Var.q6, rx1Var.c(), rx1Var.E1, true, new np1(rx1Var, (byte) 0));
        } else if (i == 4) {
            rx1Var.W4 = true;
            rx1Var.getMessagesController().z1(rx1Var.q6, rx1Var.c(), rx1Var.F1, false, new np1(rx1Var, (byte) 1));
        } else if (i == 6) {
            rx1Var.G7(true);
        } else if (i == 5) {
            rx1Var.G7(false);
        } else if (i == 0) {
            z61 z61Var = rx1Var.c2;
            if (z61Var != null) {
                z61Var.U0(0, null);
            }
            rx1Var.xa();
        }
    }

    @Override
    public final boolean e(int i, View view) {
        rx1 rx1Var = this.b;
        boolean z = false;
        if (rx1Var.getParentActivity() != null) {
            ue7 adapter = rx1Var.b2.getAdapter();
            if ((adapter.M != null || adapter.N != null) && i != 0) {
                ue7 adapter2 = rx1Var.b2.getAdapter();
                if (adapter2.A0 != null && !adapter2.l0) {
                    return false;
                }
                Object J = rx1Var.b2.getAdapter().J(i - 1);
                if (J instanceof re7) {
                    re7 re7Var = (re7) J;
                    if (rx1Var.b2.getAdapter().N != null && mce.h) {
                        rx1Var.e0.setFieldText("");
                        eu1 eu1Var = rx1Var.e0;
                        String str = re7Var.a;
                        TLRPC.Chat chat = rx1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        eu1Var.R1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (rx1Var.b2.getAdapter().N != null) {
                        if (mce.h) {
                            rx1Var.e0.setFieldText("");
                            eu1 eu1Var2 = rx1Var.e0;
                            String str2 = (String) J;
                            TLRPC.Chat chat2 = rx1Var.e;
                            if (chat2 != null && chat2.megagroup) {
                                z = true;
                            }
                            eu1Var2.R1(null, str2, true, z);
                            return true;
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var.Na, rx1Var.getParentActivity());
                        String M0 = qo6.M0(2131689472, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = qo6.M0(2131751985, null);
                        alertDialog$Builder.j(qo6.M0(2131752022, null), new bo1(rx1Var, (byte) 25));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        rx1Var.showDialog(dfVar);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void f(boolean z, boolean z2) {
        rx1 rx1Var = this.b;
        rx1Var.f1.j(rx1Var.Oa.b(), z, z2);
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        rx1 rx1Var = this.b;
        rx1Var.getMessagesController().l(rx1Var.e, rx1Var, arrayList, i, null, null, null);
        rx1Var.getMessagesController().j2(rx1Var.q6, rx1Var.f, rx1Var.e);
        rx1Var.Sd(true);
        rx1Var.pd(true);
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                zh7 zh7Var = rx1Var.C5;
                if (zh7Var != null) {
                    zh7Var.d(null, rx1Var.q6);
                }
                rx1Var.L6();
                return;
            case 1:
                rx1Var.Ca(1);
                return;
            case 2:
                rx1Var.getMessagesController().A5(null, rx1Var.f.id);
                return;
            case 4:
                rx1Var.finishFragment();
                return;
            case 5:
                ju1 ju1Var = rx1Var.I0;
                if (ju1Var != null) {
                    ju1Var.callOnClick();
                    return;
                }
                return;
            case 6:
                rx1Var.finishFragment();
                return;
            case 11:
                rx1Var.getLocationController().k(rx1Var.q6);
                return;
            case 13:
                rx1Var.getClass();
                rx1Var.showDialog(new nv1(rx1Var, rx1Var.getParentActivity(), rx1Var));
                return;
            case 14:
                rx1Var.o6();
                UndoView undoView = rx1Var.R3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    return;
                }
                return;
            case 15:
                zh7 zh7Var2 = rx1Var.C5;
                if (zh7Var2 != null && zh7Var2.d != null) {
                    rx1Var.Ca(0);
                    return;
                }
                return;
            case 16:
                rx1Var.M7(true);
                return;
            case 24:
                vh7 vh7Var = (vh7) rx1Var.c5.get(Integer.valueOf(rx1Var.e5));
                if (vh7Var == null) {
                    vh7Var = (vh7) rx1Var.L6[0].get(rx1Var.e5);
                }
                rx1Var.Zc(vh7Var);
                return;
            default:
                ue7 adapter = rx1Var.b2.getAdapter();
                adapter.x.c();
                adapter.M.clear();
                adapter.f();
                ze7 ze7Var = adapter.Z;
                if (ze7Var != null) {
                    ze7Var.a(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onComplete(Object obj) {
        boolean z;
        b64 b64Var = (b64) obj;
        rx1 rx1Var = this.b;
        px1 px1Var = rx1Var.Na;
        TLRPC.WallPaper wallPaper = px1Var.g;
        if (rx1Var.m6 != 0) {
            z = true;
        } else {
            z = false;
        }
        px1Var.s(b64Var, wallPaper, z, null, false);
    }

    @Override
    public final void p(boolean z) {
        rx1 rx1Var = this.b;
        e38 notificationCenter = rx1Var.getNotificationCenter();
        int i = e38.s;
        notificationCenter.n(rx1Var, i);
        rx1Var.getNotificationCenter().k(i, new Object[0]);
        rx1Var.finishFragment();
        rx1Var.getNotificationCenter().k(e38.L2, Long.valueOf(rx1Var.q6), rx1Var.f, rx1Var.e, Boolean.valueOf(z));
    }

    @Override
    public final void r(int i) {
        this.b.V7(i);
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
