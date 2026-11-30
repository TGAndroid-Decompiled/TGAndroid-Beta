package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r implements ogc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Context context, trb trbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = trbVar;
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
                final b1 b1Var = (b1) obj2;
                final trb trbVar = (trb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    jw5 I = jw5.I(b1Var.c, trbVar, z0Var);
                    I.Z(xrb.b0(hl.M(12.0f), xrb.v0(xrb.d6, trbVar)));
                    I.l(2131232124, xd6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            trb trbVar2 = trbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), trbVar2);
                                    s0Var.e2 = tL_aiComposeTone2;
                                    s0Var.c2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    s0Var.b1();
                                    s0Var.V1.setText(s0Var.e2.title);
                                    s0Var.W1.setText(s0Var.e2.prompt);
                                    if (s0Var.e2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    s0Var.Y1.a(z, false);
                                    s0Var.o1.setTitle(xd6.M0(2131754993, null));
                                    s0Var.b2.setText(xd6.M0(2131754976, null));
                                    s0Var.a1();
                                    s0Var.i2.O(false);
                                    s0Var.g2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar2, b1Var2.getContext());
                                    String M0 = xd6.M0(2131754995, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M0;
                                    idVar.U = xd6.M0(2131754994, null);
                                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(xd6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232371, xd6.M0(2131754980, null), new xb7(b1Var, tL_aiComposeTone, context, trbVar, (byte) 5), false);
                    I.m(2131232116, new ff2(b1Var, tL_aiComposeTone, (byte) 15), xd6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232116, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            trb trbVar2 = trbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), trbVar2);
                                    s0Var.e2 = tL_aiComposeTone2;
                                    s0Var.c2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    s0Var.b1();
                                    s0Var.V1.setText(s0Var.e2.title);
                                    s0Var.W1.setText(s0Var.e2.prompt);
                                    if (s0Var.e2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    s0Var.Y1.a(z, false);
                                    s0Var.o1.setTitle(xd6.M0(2131754993, null));
                                    s0Var.b2.setText(xd6.M0(2131754976, null));
                                    s0Var.a1();
                                    s0Var.i2.O(false);
                                    s0Var.g2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar2, b1Var2.getContext());
                                    String M0 = xd6.M0(2131754995, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M0;
                                    idVar.U = xd6.M0(2131754994, null);
                                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(xd6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, xd6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                a77 a77Var = ((sk8) obj4).b;
                return nk8.d(view, (String) obj2, (String) obj3, a77Var.F0(), a77Var);
            case 2:
                h08 h08Var = (h08) obj2;
                boolean[] zArr = (boolean[]) obj3;
                wz7 wz7Var = (wz7) obj4;
                ex0 ex0Var = wz7Var.c;
                Integer num = (Integer) obj;
                c08 c08Var = h08Var.H0;
                xm5 xm5Var = h08Var.w1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    h08Var.K0(null, new iv4(h08Var, (byte) 26));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    e0f.c(2131624122, 2131747021, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new sa((byte) 10, new sa((byte) 9, new c55(h08Var, wz7Var, (byte) 17), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    ic1 ic1Var = h08Var.a2;
                    if (ic1Var != null) {
                        ic1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    wz7Var.dismiss();
                    qfb qfbVar = ((ueb) h08Var).u2;
                    qfbVar.d1.M.b(true);
                    qfbVar.v();
                    qfbVar.s(true);
                    qfbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    j5a j5aVar = new j5a(h08Var.getContext(), false, null, new uk7(h08Var, (byte) 8), new j63());
                    j5aVar.n(new kz7(h08Var, (byte) 3));
                    j5aVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    h08Var.f2 = true;
                    h08Var.a0(h08Var.i0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!wec.h(h08Var.v1).p()) {
                        try {
                            ex0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new e31(ex0Var, xm5Var).Q(2131624213, 36, hl.O2(xd6.M0(2131744281, null), -1, 2, new kz7(h08Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < c08Var.getChildCount(); i2++) {
                        if (c08Var.getChildAt(i2) instanceof y86) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new e31(ex0Var, xm5Var).I(2131624080, xd6.M0(2131744284, null), xd6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    h08Var.J0(null);
                    wz7Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                ra9 ra9Var = (ra9) obj2;
                ogc ogcVar = (ogc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != ra9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) ogcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    ub9 U = ra9Var.U(view2);
                    if (U != null) {
                        sparseIntArray.put(U.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                trb trbVar2 = (trb) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(hl.o());
                int i3 = xrb.Fi;
                vsb.X(textView, i3, trbVar2);
                ShapeDrawable b0 = xrb.b0(hl.M(13.0f), xrb.p1(0.15f, xrb.v0(i3, trbVar2)));
                rsb K = vsb.K(0.15f, i3);
                textView.setBackground(b0);
                vsb.j(textView, b0, K, null, trbVar2);
                textView.setText(h3b.Q0(h3b.J0(l.longValue()) + " 💎", 0.75f));
                c3f.a(textView);
                textView.setOnClickListener(new b19((EditTextBoldCursor) obj2, (Long) obj, (byte) 14));
                return textView;
        }
    }

    public r(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
