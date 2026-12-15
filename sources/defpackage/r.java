package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r implements rmc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Context context, rxb rxbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = rxbVar;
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
                final rxb rxbVar = (rxb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    q06 I = q06.I(b1Var.c, rxbVar, z0Var);
                    I.Z(vxb.Y(bm.M(12.0f), vxb.u0(vxb.X5, rxbVar)));
                    I.l(2131232126, fi6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            rxb rxbVar2 = rxbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), rxbVar2);
                                    s0Var.a2 = tL_aiComposeTone2;
                                    s0Var.Y1 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    s0Var.V0();
                                    s0Var.R1.setText(s0Var.a2.title);
                                    s0Var.S1.setText(s0Var.a2.prompt);
                                    if (s0Var.a2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    s0Var.U1.a(z, false);
                                    s0Var.k1.setTitle(fi6.M0(2131754993, null));
                                    s0Var.X1.setText(fi6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar2, b1Var2.getContext());
                                    String M0 = fi6.M0(2131754995, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = fi6.M0(2131754994, null);
                                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(fi6.M0(2131751557, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232373, fi6.M0(2131754980, null), new yf7(b1Var, tL_aiComposeTone, context, rxbVar, (byte) 5), false);
                    I.m(2131232118, new ch2(b1Var, tL_aiComposeTone, (byte) 15), fi6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232118, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            rxb rxbVar2 = rxbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), rxbVar2);
                                    s0Var.a2 = tL_aiComposeTone2;
                                    s0Var.Y1 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    s0Var.V0();
                                    s0Var.R1.setText(s0Var.a2.title);
                                    s0Var.S1.setText(s0Var.a2.prompt);
                                    if (s0Var.a2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    s0Var.U1.a(z, false);
                                    s0Var.k1.setTitle(fi6.M0(2131754993, null));
                                    s0Var.X1.setText(fi6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar2, b1Var2.getContext());
                                    String M0 = fi6.M0(2131754995, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = fi6.M0(2131754994, null);
                                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(fi6.M0(2131751557, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, fi6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                xa7 xa7Var = ((yp8) obj4).b;
                return tp8.d(view, (String) obj2, (String) obj3, xa7Var.F0(), xa7Var);
            case 2:
                o58 o58Var = (o58) obj2;
                boolean[] zArr = (boolean[]) obj3;
                d58 d58Var = (d58) obj4;
                my0 my0Var = d58Var.c;
                Integer num = (Integer) obj;
                j58 j58Var = o58Var.s0;
                br5 br5Var = o58Var.h1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    o58Var.F0(null, new ey4(o58Var, (byte) 27));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    n6f.c(2131624123, 2131746944, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new j85(o58Var, d58Var, (byte) 19), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    td1 td1Var = o58Var.L1;
                    if (td1Var != null) {
                        td1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    d58Var.dismiss();
                    nlb nlbVar = ((rkb) o58Var).f2;
                    nlbVar.d1.M.b(true);
                    nlbVar.v();
                    nlbVar.s(true);
                    nlbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    naa naaVar = new naa(o58Var.getContext(), false, null, new lc7(o58Var, (byte) 8), new s83());
                    naaVar.n(new r48(o58Var, (byte) 3));
                    naaVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    o58Var.Q1 = true;
                    o58Var.U(o58Var.c0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!wkc.h(o58Var.g1).p()) {
                        try {
                            my0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new m41(my0Var, br5Var).Q(2131624214, 36, bm.Q2(fi6.M0(2131744192, null), -1, 2, new r48(o58Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < j58Var.getChildCount(); i2++) {
                        if (j58Var.getChildAt(i2) instanceof gd6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new m41(my0Var, br5Var).I(2131624081, fi6.M0(2131744195, null), fi6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    o58Var.E0(null);
                    d58Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                ag9 ag9Var = (ag9) obj2;
                rmc rmcVar = (rmc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != ag9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) rmcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    bh9 V = ag9Var.V(view2);
                    if (V != null) {
                        sparseIntArray.put(V.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                rxb rxbVar2 = (rxb) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(bm.o());
                int i3 = vxb.xi;
                xyb.X(textView, i3, rxbVar2);
                ShapeDrawable Y = vxb.Y(bm.M(13.0f), vxb.p1(0.15f, vxb.u0(i3, rxbVar2)));
                tyb K = xyb.K(0.15f, i3);
                textView.setBackground(Y);
                xyb.j(textView, Y, K, null, rxbVar2);
                textView.setText(g9b.S0(g9b.L0(l.longValue()) + " 💎", 0.75f));
                h9f.a(textView);
                textView.setOnClickListener(new gy8((EditTextBoldCursor) obj2, (Long) obj, (byte) 17));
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
