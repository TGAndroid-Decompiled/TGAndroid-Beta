package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r implements dqc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Context context, k0c k0cVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = k0cVar;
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
                final k0c k0cVar = (k0c) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    g16 I = g16.I(b1Var.c, k0cVar, z0Var);
                    I.Z(p0c.Z(bm.M(12.0f), p0c.u0(p0c.X5, k0cVar)));
                    I.l(2131232130, wi6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            k0c k0cVar2 = k0cVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), k0cVar2);
                                    s0Var.a2 = tL_aiComposeTone2;
                                    s0Var.Y1 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    s0Var.W0();
                                    s0Var.R1.setText(s0Var.a2.title);
                                    s0Var.S1.setText(s0Var.a2.prompt);
                                    if (s0Var.a2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    s0Var.U1.a(z, false);
                                    s0Var.k1.setTitle(wi6.M0(2131754993, null));
                                    s0Var.X1.setText(wi6.M0(2131754976, null));
                                    s0Var.V0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar2, b1Var2.getContext());
                                    String M0 = wi6.M0(2131754995, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = wi6.M0(2131754994, null);
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(wi6.M0(2131751554, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232377, wi6.M0(2131754980, null), new og7(b1Var, tL_aiComposeTone, context, k0cVar, (byte) 5), false);
                    I.m(2131232122, new ch2(b1Var, tL_aiComposeTone, (byte) 15), wi6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232122, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            k0c k0cVar2 = k0cVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), k0cVar2);
                                    s0Var.a2 = tL_aiComposeTone2;
                                    s0Var.Y1 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    s0Var.W0();
                                    s0Var.R1.setText(s0Var.a2.title);
                                    s0Var.S1.setText(s0Var.a2.prompt);
                                    if (s0Var.a2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    s0Var.U1.a(z, false);
                                    s0Var.k1.setTitle(wi6.M0(2131754993, null));
                                    s0Var.X1.setText(wi6.M0(2131754976, null));
                                    s0Var.V0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar2, b1Var2.getContext());
                                    String M0 = wi6.M0(2131754995, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = wi6.M0(2131754994, null);
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(wi6.M0(2131751554, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, wi6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                fc7 fc7Var = ((ur8) obj4).b;
                return pr8.d(view, (String) obj2, (String) obj3, fc7Var.I0(), fc7Var);
            case 2:
                l78 l78Var = (l78) obj2;
                boolean[] zArr = (boolean[]) obj3;
                a78 a78Var = (a78) obj4;
                iy0 iy0Var = a78Var.c;
                Integer num = (Integer) obj;
                h78 h78Var = l78Var.s0;
                rr5 rr5Var = l78Var.j1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    l78Var.F0(null, new ny4(l78Var, (byte) 27));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    iaf.c(2131624124, 2131746895, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new w85(l78Var, a78Var, (byte) 21), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    qd1 qd1Var = l78Var.N1;
                    if (qd1Var != null) {
                        qd1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    a78Var.dismiss();
                    xnb xnbVar = ((bnb) l78Var).h2;
                    xnbVar.d1.M.b(true);
                    xnbVar.v();
                    xnbVar.s(true);
                    xnbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    oca ocaVar = new oca(l78Var.getContext(), false, null, new qc7(l78Var, (byte) 9), new n83());
                    ocaVar.n(new m68(l78Var, (byte) 3));
                    ocaVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    l78Var.S1 = true;
                    l78Var.U(l78Var.c0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!znc.h(l78Var.i1).p()) {
                        try {
                            iy0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new j41(iy0Var, rr5Var).Q(2131624215, 36, bm.R2(wi6.M0(2131744113, null), -1, 2, new m68(l78Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < h78Var.getChildCount(); i2++) {
                        if (h78Var.getChildAt(i2) instanceof xd6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new j41(iy0Var, rr5Var).I(2131624082, wi6.M0(2131744116, null), wi6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    l78Var.E0(null);
                    a78Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                bi9 bi9Var = (bi9) obj2;
                dqc dqcVar = (dqc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != bi9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) dqcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    cj9 W = bi9Var.W(view2);
                    if (W != null) {
                        sparseIntArray.put(W.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                k0c k0cVar2 = (k0c) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(bm.o());
                int i3 = p0c.xi;
                r1c.X(textView, i3, k0cVar2);
                ShapeDrawable Z = p0c.Z(bm.M(13.0f), p0c.p1(0.15f, p0c.u0(i3, k0cVar2)));
                n1c K = r1c.K(0.15f, i3);
                textView.setBackground(Z);
                r1c.j(textView, Z, K, null, k0cVar2);
                textView.setText(fbb.S0(fbb.L0(l.longValue()) + " 💎", 0.75f));
                cdf.a(textView);
                textView.setOnClickListener(new b09((EditTextBoldCursor) obj2, (Long) obj, (byte) 17));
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
