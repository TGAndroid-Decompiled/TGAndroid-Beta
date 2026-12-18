package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
public final class jn1 implements wd, jr7, m26, q26, mj9, q3d, x85, x12, z61, a71, rn5, xx2, ResultCallback, rm9, fx1 {
    public final byte a;
    public final zw1 b;

    public jn1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void a(View view, RectF rectF) {
        zw1 zw1Var = this.b;
        zw1Var.l1.f0(rectF.top - zw1Var.p1.getBackgroundTranslationY(), rectF.left, 0.0f, zw1Var.p1.getBackgroundSizeY());
    }

    @Override
    public final void b() {
        zw1 zw1Var = this.b;
        if (zw1Var.Q3 == null && zw1Var.getParentActivity() != null) {
            zw1Var.o6();
            zw1Var.Q3.m(zw1Var.o6, zw1Var.f, 8);
        }
    }

    @Override
    public final void c(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                zw1 zw1Var = this.b;
                if (zw1Var.getParentActivity() != null && zw1Var.getParentActivity() != null) {
                    js1 js1Var = new js1(zw1Var, zw1Var, zw1Var.getParentActivity(), zw1Var.Ka, arrayList);
                    boolean b8 = zw1Var.b8();
                    js1Var.j0 = b8;
                    js1Var.h = b8;
                    js1Var.q0 = false;
                    zw1Var.S5(false);
                    zw1Var.showDialog(js1Var);
                    return;
                }
                return;
            default:
                zw1 zw1Var2 = this.b;
                if (zw1Var2.getParentActivity() != null && zw1Var2.getParentActivity() != null) {
                    rr1 rr1Var = new rr1(zw1Var2, zw1Var2, zw1Var2.getParentActivity(), zw1Var2.Ka, arrayList);
                    boolean b82 = zw1Var2.b8();
                    rr1Var.j0 = b82;
                    rr1Var.h = b82;
                    rr1Var.q0 = false;
                    zw1Var2.S5(false);
                    zw1Var2.showDialog(rr1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        zw1 zw1Var = this.b;
        boolean z = false;
        if (zw1Var.getParentActivity() != null) {
            pd7 adapter = zw1Var.a2.getAdapter();
            if ((adapter.M != null || adapter.N != null) && i != 0) {
                pd7 adapter2 = zw1Var.a2.getAdapter();
                if (adapter2.A0 != null && !adapter2.l0) {
                    return false;
                }
                Object J = zw1Var.a2.getAdapter().J(i - 1);
                if (J instanceof md7) {
                    md7 md7Var = (md7) J;
                    if (zw1Var.a2.getAdapter().N != null && arc.h) {
                        zw1Var.d0.setFieldText("");
                        ot1 ot1Var = zw1Var.d0;
                        String str = md7Var.a;
                        TLRPC.Chat chat = zw1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        ot1Var.N1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (zw1Var.a2.getAdapter().N != null) {
                        if (arc.h) {
                            zw1Var.d0.setFieldText("");
                            ot1 ot1Var2 = zw1Var.d0;
                            String str2 = (String) J;
                            TLRPC.Chat chat2 = zw1Var.e;
                            if (chat2 != null && chat2.megagroup) {
                                z = true;
                            }
                            ot1Var2.N1(null, str2, true, z);
                            return true;
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw1Var.Ka, zw1Var.getParentActivity());
                        String M0 = on6.M0(2131689472, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131752021, null);
                        alertDialog$Builder.j(on6.M0(2131752058, null), new jn1(zw1Var, (byte) 25));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        zw1Var.showDialog(eeVar);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void e(int i) {
        zw1 zw1Var = this.b;
        if (i == 1) {
            zw1Var.na();
        } else if (i == 2) {
            zw1Var.aa();
        } else if (i == 3) {
            zw1Var.U4 = true;
            zw1Var.getMessagesController().v1(zw1Var.o6, zw1Var.c(), zw1Var.D1, true, new vo1(zw1Var, (byte) 0));
        } else if (i == 4) {
            zw1Var.U4 = true;
            zw1Var.getMessagesController().v1(zw1Var.o6, zw1Var.c(), zw1Var.E1, false, new vo1(zw1Var, (byte) 1));
        } else if (i == 6) {
            zw1Var.B7(true);
        } else if (i == 5) {
            zw1Var.B7(false);
        } else if (i == 0) {
            f61 f61Var = zw1Var.b2;
            if (f61Var != null) {
                f61Var.U0(0, null);
            }
            zw1Var.qa();
        }
    }

    @Override
    public final void g(boolean z, boolean z2) {
        zw1 zw1Var = this.b;
        zw1Var.e1.j(zw1Var.La.b(), z, z2);
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        zw1 zw1Var = this.b;
        zw1Var.getMessagesController().l(zw1Var.e, zw1Var, arrayList, i, null, null, null);
        zw1Var.getMessagesController().f2(zw1Var.o6, zw1Var.f, zw1Var.e);
        zw1Var.Hd(true);
        zw1Var.ed(true);
    }

    @Override
    public final void m(boolean z) {
        zw1 zw1Var = this.b;
        v18 notificationCenter = zw1Var.getNotificationCenter();
        int i = v18.s;
        notificationCenter.n(zw1Var, i);
        zw1Var.getNotificationCenter().k(i, new Object[0]);
        zw1Var.finishFragment();
        zw1Var.getNotificationCenter().k(v18.L2, Long.valueOf(zw1Var.o6), zw1Var.f, zw1Var.e, Boolean.valueOf(z));
    }

    @Override
    public final void onComplete(Object obj) {
        boolean z;
        a54 a54Var = (a54) obj;
        zw1 zw1Var = this.b;
        xw1 xw1Var = zw1Var.Ka;
        TLRPC.WallPaper wallPaper = xw1Var.g;
        if (zw1Var.k6 != 0) {
            z = true;
        } else {
            z = false;
        }
        xw1Var.r(a54Var, wallPaper, z, null, false);
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                yg7 yg7Var = zw1Var.A5;
                if (yg7Var != null) {
                    yg7Var.d(null, zw1Var.o6);
                }
                zw1Var.J6();
                return;
            case 1:
                zw1Var.va(1);
                return;
            case 2:
                zw1Var.getMessagesController().u5(null, zw1Var.f.id);
                return;
            case 4:
                zw1Var.finishFragment();
                return;
            case 5:
                tt1 tt1Var = zw1Var.H0;
                if (tt1Var != null) {
                    tt1Var.callOnClick();
                    return;
                }
                return;
            case 6:
                zw1Var.finishFragment();
                return;
            case 11:
                zw1Var.getLocationController().k(zw1Var.o6);
                return;
            case 13:
                zw1Var.getClass();
                zw1Var.showDialog(new wu1(zw1Var, zw1Var.getParentActivity(), zw1Var));
                return;
            case 14:
                zw1Var.o6();
                UndoView undoView = zw1Var.Q3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    return;
                }
                return;
            case 15:
                yg7 yg7Var2 = zw1Var.A5;
                if (yg7Var2 != null && yg7Var2.d != null) {
                    zw1Var.va(0);
                    return;
                }
                return;
            case 16:
                zw1Var.H7(true);
                return;
            case 24:
                ug7 ug7Var = (ug7) zw1Var.a5.get(Integer.valueOf(zw1Var.c5));
                if (ug7Var == null) {
                    ug7Var = (ug7) zw1Var.J6[0].get(zw1Var.c5);
                }
                zw1Var.Pc(ug7Var);
                return;
            default:
                pd7 adapter = zw1Var.a2.getAdapter();
                adapter.x.c();
                adapter.M.clear();
                adapter.f();
                ud7 ud7Var = adapter.Z;
                if (ud7Var != null) {
                    ud7Var.a(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(int i) {
        this.b.Q7(i);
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
