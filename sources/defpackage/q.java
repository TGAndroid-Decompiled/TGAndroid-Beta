package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class q implements zjf {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public q(Context context, wue wueVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = wueVar;
        this.b = editTextBoldCursor;
    }

    @Override
    public final Object a(Object obj) {
        Long l;
        byte b = this.a;
        Object obj2 = this.b;
        Object obj3 = this.c;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                final a1 a1Var = (a1) obj2;
                final wue wueVar = (wue) obj3;
                Context context = (Context) obj4;
                y0 y0Var = (y0) obj;
                ikb ikbVar = y0Var.e;
                if (ikbVar instanceof kkb) {
                    final kkb kkbVar = (kkb) ikbVar;
                    wx5 I = wx5.I(a1Var.c, wueVar, y0Var);
                    I.Z(ave.Z(pm.M(12.0f), ave.u0(ave.X5, wueVar)));
                    I.l(2131232131, rf6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            kkb kkbVar2 = kkbVar;
                            wue wueVar2 = wueVar;
                            a1 a1Var2 = a1Var;
                            switch (b2) {
                                case 0:
                                    r0 r0Var = new r0(a1Var2.getContext(), wueVar2);
                                    r0Var.d2 = kkbVar2;
                                    r0Var.b2 = Long.valueOf(kkbVar2.emoji_id);
                                    r0Var.W0();
                                    r0Var.U1.setText(r0Var.d2.title);
                                    r0Var.V1.setText(r0Var.d2.prompt);
                                    if (r0Var.d2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    r0Var.X1.a(z, false);
                                    r0Var.n1.setTitle(rf6.M0(2131754993, null));
                                    r0Var.a2.setText(rf6.M0(2131754976, null));
                                    r0Var.V0();
                                    r0Var.h2.O(false);
                                    r0Var.f2 = new g(a1Var2, (byte) 2);
                                    r0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, a1Var2.getContext());
                                    String M0 = rf6.M0(2131754995, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = rf6.M0(2131754994, null);
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(rf6.M0(2131751521, null), new n(a1Var2, kkbVar2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, kkbVar.creator);
                    I.b(2131232378, rf6.M0(2131754980, null), new ic7(a1Var, kkbVar, context, wueVar, (byte) 5), false);
                    I.m(2131232123, new cf2(a1Var, kkbVar, (byte) 15), rf6.M0(2131754982, null), !kkbVar.creator, true);
                    I.m(2131232123, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            kkb kkbVar2 = kkbVar;
                            wue wueVar2 = wueVar;
                            a1 a1Var2 = a1Var;
                            switch (b2) {
                                case 0:
                                    r0 r0Var = new r0(a1Var2.getContext(), wueVar2);
                                    r0Var.d2 = kkbVar2;
                                    r0Var.b2 = Long.valueOf(kkbVar2.emoji_id);
                                    r0Var.W0();
                                    r0Var.U1.setText(r0Var.d2.title);
                                    r0Var.V1.setText(r0Var.d2.prompt);
                                    if (r0Var.d2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    r0Var.X1.a(z, false);
                                    r0Var.n1.setTitle(rf6.M0(2131754993, null));
                                    r0Var.a2.setText(rf6.M0(2131754976, null));
                                    r0Var.V0();
                                    r0Var.h2.O(false);
                                    r0Var.f2 = new g(a1Var2, (byte) 2);
                                    r0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, a1Var2.getContext());
                                    String M0 = rf6.M0(2131754995, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = rf6.M0(2131754994, null);
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(rf6.M0(2131751521, null), new n(a1Var2, kkbVar2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, rf6.M0(2131754995, null), kkbVar.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                z77 z77Var = ((rm8) obj4).b;
                return mm8.d(view, (String) obj2, (String) obj3, z77Var.I0(), z77Var);
            case 2:
                g38 g38Var = (g38) obj2;
                boolean[] zArr = (boolean[]) obj3;
                w28 w28Var = (w28) obj4;
                jy0 jy0Var = w28Var.c;
                Integer num = (Integer) obj;
                c38 c38Var = g38Var.v0;
                do5 do5Var = g38Var.m1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    g38Var.F0(null, new tw4(g38Var, (byte) 27));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    l6i.c(2131624140, 2131746834, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va(new va(new i75(g38Var, w28Var, (byte) 20), true, (byte) 10), true, (byte) 11));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    hd1 hd1Var = g38Var.Q1;
                    if (hd1Var != null) {
                        hd1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    w28Var.dismiss();
                    neb nebVar = ((sdb) g38Var).k2;
                    nebVar.g1.P.b(true);
                    nebVar.v();
                    nebVar.s(true);
                    nebVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    u5a u5aVar = new u5a(g38Var.getContext(), false, null, new i87(g38Var, (byte) 9), new j63());
                    u5aVar.n(new j28(g38Var, (byte) 3));
                    u5aVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    g38Var.V1 = true;
                    g38Var.U(g38Var.c0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!zhf.h(g38Var.l1).p()) {
                        try {
                            jy0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new j41(jy0Var, do5Var).Q(2131624228, 36, pm.S2(rf6.M0(2131744049, null), -1, 2, new j28(g38Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < c38Var.getChildCount(); i2++) {
                        if (c38Var.getChildAt(i2) instanceof da6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new j41(jy0Var, do5Var).I(2131624098, rf6.M0(2131744052, null), rf6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    g38Var.E0(null);
                    w28Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                rb9 rb9Var = (rb9) obj2;
                zjf zjfVar = (zjf) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != rb9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) zjfVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    rc9 W = rb9Var.W(view2);
                    if (W != null) {
                        sparseIntArray.put(W.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                wue wueVar2 = (wue) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(pm.o());
                int i3 = ave.xi;
                bwe.X(textView, i3, wueVar2);
                ShapeDrawable Z = ave.Z(pm.M(13.0f), ave.q1(0.15f, ave.u0(i3, wueVar2)));
                xve K = bwe.K(0.15f, i3);
                textView.setBackground(Z);
                bwe.j(textView, Z, K, null, wueVar2);
                textView.setText(n2b.Z0(n2b.S0(l.longValue()) + " 💎", 0.75f));
                u8i.a(textView);
                textView.setOnClickListener(new su8((EditTextBoldCursor) obj2, (Long) obj, (byte) 16));
                return textView;
        }
    }

    public q(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
