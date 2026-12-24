package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
public final class km1 implements vd, vm7, ux5, yx5, me9, pwc, t45, o02, f61, g61, rh9, jj5, pw2, ResultCallback, fw1 {
    public final byte a;
    public final zv1 b;

    public km1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void a(View view, RectF rectF) {
        zv1 zv1Var = this.b;
        zv1Var.j1.f0(rectF.top - zv1Var.n1.getBackgroundTranslationY(), rectF.left, 0.0f, zv1Var.n1.getBackgroundSizeY());
    }

    @Override
    public final void b() {
        zv1 zv1Var = this.b;
        if (zv1Var.O3 == null && zv1Var.getParentActivity() != null) {
            zv1Var.h6();
            zv1Var.O3.m(zv1Var.m6, zv1Var.f, 8);
        }
    }

    @Override
    public final void c(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                zv1 zv1Var = this.b;
                if (zv1Var.getParentActivity() != null && zv1Var.getParentActivity() != null) {
                    jr1 jr1Var = new jr1(zv1Var, zv1Var, zv1Var.getParentActivity(), zv1Var.Ia, arrayList);
                    boolean V7 = zv1Var.V7();
                    jr1Var.g0 = V7;
                    jr1Var.h = V7;
                    jr1Var.n0 = false;
                    zv1Var.L5(false);
                    zv1Var.showDialog(jr1Var);
                    return;
                }
                return;
            default:
                zv1 zv1Var2 = this.b;
                if (zv1Var2.getParentActivity() != null && zv1Var2.getParentActivity() != null) {
                    sq1 sq1Var = new sq1(zv1Var2, zv1Var2, zv1Var2.getParentActivity(), zv1Var2.Ia, arrayList);
                    boolean V72 = zv1Var2.V7();
                    sq1Var.g0 = V72;
                    sq1Var.h = V72;
                    sq1Var.n0 = false;
                    zv1Var2.L5(false);
                    zv1Var2.showDialog(sq1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(boolean z, boolean z2) {
        zv1 zv1Var = this.b;
        zv1Var.c1.j(zv1Var.Ja.b(), z, z2);
    }

    @Override
    public final boolean e(int i, View view) {
        zv1 zv1Var = this.b;
        boolean z = false;
        if (zv1Var.getParentActivity() != null) {
            b97 adapter = zv1Var.Y1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                b97 adapter2 = zv1Var.Y1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = zv1Var.Y1.getAdapter().J(i - 1);
                if (J instanceof y87) {
                    y87 y87Var = (y87) J;
                    if (zv1Var.Y1.getAdapter().K != null && zkc.h) {
                        zv1Var.b0.setFieldText("");
                        ps1 ps1Var = zv1Var.b0;
                        String str = y87Var.a;
                        TLRPC.Chat chat = zv1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        ps1Var.L1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (zv1Var.Y1.getAdapter().K != null) {
                        if (zkc.h) {
                            zv1Var.b0.setFieldText("");
                            ps1 ps1Var2 = zv1Var.b0;
                            String str2 = (String) J;
                            TLRPC.Chat chat2 = zv1Var.e;
                            if (chat2 != null && chat2.megagroup) {
                                z = true;
                            }
                            ps1Var2.L1(null, str2, true, z);
                            return true;
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.Ia, zv1Var.getParentActivity());
                        String M0 = wi6.M0(2131689472, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = wi6.M0(2131752018, null);
                        alertDialog$Builder.j(wi6.M0(2131752055, null), new km1(zv1Var, (byte) 25));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        zv1Var.showDialog(deVar);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void f(int i) {
        zv1 zv1Var = this.b;
        if (i == 1) {
            zv1Var.ia();
        } else if (i == 2) {
            zv1Var.V9();
        } else if (i == 3) {
            zv1Var.S4 = true;
            zv1Var.getMessagesController().x1(zv1Var.m6, zv1Var.c(), zv1Var.B1, true, new wn1(zv1Var, (byte) 0));
        } else if (i == 4) {
            zv1Var.S4 = true;
            zv1Var.getMessagesController().x1(zv1Var.m6, zv1Var.c(), zv1Var.C1, false, new wn1(zv1Var, (byte) 1));
        } else if (i == 6) {
            zv1Var.v7(true);
        } else if (i == 5) {
            zv1Var.v7(false);
        } else if (i == 0) {
            l51 l51Var = zv1Var.Z1;
            if (l51Var != null) {
                l51Var.U0(0, null);
            }
            zv1Var.la();
        }
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        zv1 zv1Var = this.b;
        zv1Var.getMessagesController().l(zv1Var.e, zv1Var, arrayList, i, null, null, null);
        zv1Var.getMessagesController().h2(zv1Var.m6, zv1Var.f, zv1Var.e);
        zv1Var.Ed(true);
        zv1Var.bd(true);
    }

    @Override
    public final void o(int i) {
        this.b.K7(i);
    }

    @Override
    public final void onComplete(Object obj) {
        boolean z;
        e24 e24Var = (e24) obj;
        zv1 zv1Var = this.b;
        xv1 xv1Var = zv1Var.Ia;
        TLRPC.WallPaper wallPaper = xv1Var.g;
        if (zv1Var.i6 != 0) {
            z = true;
        } else {
            z = false;
        }
        xv1Var.q(e24Var, wallPaper, z, null, false);
    }

    @Override
    public final void p(boolean z) {
        zv1 zv1Var = this.b;
        xw7 notificationCenter = zv1Var.getNotificationCenter();
        int i = xw7.s;
        notificationCenter.n(zv1Var, i);
        zv1Var.getNotificationCenter().k(i, new Object[0]);
        zv1Var.finishFragment();
        zv1Var.getNotificationCenter().k(xw7.L2, Long.valueOf(zv1Var.m6), zv1Var.f, zv1Var.e, Boolean.valueOf(z));
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                jc7 jc7Var = zv1Var.y5;
                if (jc7Var != null) {
                    jc7Var.d(null, zv1Var.m6);
                }
                zv1Var.C6();
                return;
            case 1:
                zv1Var.qa(1);
                return;
            case 2:
                zv1Var.getMessagesController().w5(null, zv1Var.f.id);
                return;
            case 4:
                zv1Var.finishFragment();
                return;
            case 5:
                us1 us1Var = zv1Var.F0;
                if (us1Var != null) {
                    us1Var.callOnClick();
                    return;
                }
                return;
            case 6:
                zv1Var.finishFragment();
                return;
            case 11:
                zv1Var.getLocationController().k(zv1Var.m6);
                return;
            case 13:
                zv1Var.getClass();
                zv1Var.showDialog(new xt1(zv1Var, zv1Var.getParentActivity(), zv1Var));
                return;
            case 14:
                zv1Var.h6();
                UndoView undoView = zv1Var.O3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    return;
                }
                return;
            case 15:
                jc7 jc7Var2 = zv1Var.y5;
                if (jc7Var2 != null && jc7Var2.d != null) {
                    zv1Var.qa(0);
                    return;
                }
                return;
            case 16:
                zv1Var.B7(true);
                return;
            case 24:
                fc7 fc7Var = (fc7) zv1Var.Y4.get(Integer.valueOf(zv1Var.a5));
                if (fc7Var == null) {
                    fc7Var = (fc7) zv1Var.H6[0].get(zv1Var.a5);
                }
                zv1Var.Mc(fc7Var);
                return;
            default:
                b97 adapter = zv1Var.Y1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                g97 g97Var = adapter.W;
                if (g97Var != null) {
                    g97Var.a(false);
                    return;
                }
                return;
        }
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
