package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class q implements lyc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public q(Context context, h8c h8cVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = h8cVar;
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
                final h8c h8cVar = (h8c) obj3;
                Context context = (Context) obj4;
                y0 y0Var = (y0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = y0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    g76 I = g76.I(a1Var.c, h8cVar, y0Var);
                    I.Z(l8c.Z(cn.M(12.0f), l8c.u0(l8c.X5, h8cVar)));
                    I.l(2131232131, xo6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            h8c h8cVar2 = h8cVar;
                            a1 a1Var2 = a1Var;
                            switch (b2) {
                                case 0:
                                    r0 r0Var = new r0(a1Var2.getContext(), h8cVar2);
                                    r0Var.d2 = tL_aiComposeTone2;
                                    r0Var.b2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    r0Var.W0();
                                    r0Var.U1.setText(r0Var.d2.title);
                                    r0Var.V1.setText(r0Var.d2.prompt);
                                    if (r0Var.d2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    r0Var.X1.a(z, false);
                                    r0Var.n1.setTitle(xo6.M0(2131754993, null));
                                    r0Var.a2.setText(xo6.M0(2131754976, null));
                                    r0Var.V0();
                                    r0Var.h2.O(false);
                                    r0Var.f2 = new g(a1Var2, (byte) 2);
                                    r0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, a1Var2.getContext());
                                    String M0 = xo6.M0(2131754995, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = xo6.M0(2131754994, null);
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(xo6.M0(2131751521, null), new n(a1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232378, xo6.M0(2131754980, null), new om7(a1Var, tL_aiComposeTone, context, h8cVar, (byte) 5), false);
                    I.m(2131232123, new jj2(a1Var, tL_aiComposeTone, (byte) 15), xo6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232123, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            h8c h8cVar2 = h8cVar;
                            a1 a1Var2 = a1Var;
                            switch (b2) {
                                case 0:
                                    r0 r0Var = new r0(a1Var2.getContext(), h8cVar2);
                                    r0Var.d2 = tL_aiComposeTone2;
                                    r0Var.b2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    r0Var.W0();
                                    r0Var.U1.setText(r0Var.d2.title);
                                    r0Var.V1.setText(r0Var.d2.prompt);
                                    if (r0Var.d2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    r0Var.X1.a(z, false);
                                    r0Var.n1.setTitle(xo6.M0(2131754993, null));
                                    r0Var.a2.setText(xo6.M0(2131754976, null));
                                    r0Var.V0();
                                    r0Var.h2.O(false);
                                    r0Var.f2 = new g(a1Var2, (byte) 2);
                                    r0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, a1Var2.getContext());
                                    String M0 = xo6.M0(2131754995, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = xo6.M0(2131754994, null);
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(xo6.M0(2131751521, null), new n(a1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, xo6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                fi7 fi7Var = ((iy8) obj4).b;
                return dy8.d(view, (String) obj2, (String) obj3, fi7Var.I0(), fi7Var);
            case 2:
                xd8 xd8Var = (xd8) obj2;
                boolean[] zArr = (boolean[]) obj3;
                nd8 nd8Var = (nd8) obj4;
                zz0 zz0Var = nd8Var.c;
                Integer num = (Integer) obj;
                td8 td8Var = xd8Var.v0;
                fx5 fx5Var = xd8Var.m1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    xd8Var.F0(null, new o35(xd8Var, (byte) 27));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    hkf.c(2131624140, 2131746864, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new je5(xd8Var, nd8Var, (byte) 22), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    kf1 kf1Var = xd8Var.Q1;
                    if (kf1Var != null) {
                        kf1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    nd8Var.dismiss();
                    svb svbVar = ((xub) xd8Var).k2;
                    svbVar.g1.P.b(true);
                    svbVar.v();
                    svbVar.s(true);
                    svbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    cka ckaVar = new cka(xd8Var.getContext(), false, null, new sj7(xd8Var, (byte) 8), new cb3());
                    ckaVar.m(new zc8(xd8Var, (byte) 3));
                    ckaVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    xd8Var.V1 = true;
                    xd8Var.U(xd8Var.c0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!hwc.h(xd8Var.l1).p()) {
                        try {
                            zz0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new d61(zz0Var, fx5Var).Q(2131624228, 36, cn.R2(xo6.M0(2131744082, null), -1, 2, new zc8(xd8Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < td8Var.getChildCount(); i2++) {
                        if (td8Var.getChildAt(i2) instanceof yj6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new d61(zz0Var, fx5Var).I(2131624098, xo6.M0(2131744085, null), xo6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    xd8Var.E0(null);
                    nd8Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                uo9 uo9Var = (uo9) obj2;
                lyc lycVar = (lyc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != uo9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) lycVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    vp9 W = uo9Var.W(view2);
                    if (W != null) {
                        sparseIntArray.put(W.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                h8c h8cVar2 = (h8c) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(cn.o());
                int i3 = l8c.xi;
                n9c.X(textView, i3, h8cVar2);
                ShapeDrawable Z = l8c.Z(cn.M(13.0f), l8c.q1(0.15f, l8c.u0(i3, h8cVar2)));
                j9c K = n9c.K(0.15f, i3);
                textView.setBackground(Z);
                n9c.j(textView, Z, K, null, h8cVar2);
                textView.setText(djb.Z0(djb.S0(l.longValue()) + " 💎", 0.75f));
                anf.a(textView);
                textView.setOnClickListener(new s69((EditTextBoldCursor) obj2, (Long) obj, (byte) 17));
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
