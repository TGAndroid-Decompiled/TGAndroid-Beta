package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r implements qic {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Context context, rtb rtbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = rtbVar;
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
                final rtb rtbVar = (rtb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    by5 I = by5.I(b1Var.c, rtbVar, z0Var);
                    I.Z(wtb.b0(ol.M(12.0f), wtb.v0(wtb.d6, rtbVar)));
                    I.l(2131232124, of6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            rtb rtbVar2 = rtbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), rtbVar2);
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
                                    s0Var.k1.setTitle(of6.M0(2131754993, null));
                                    s0Var.X1.setText(of6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar2, b1Var2.getContext());
                                    String M0 = of6.M0(2131754995, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M0;
                                    pdVar.U = of6.M0(2131754994, null);
                                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(of6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232371, of6.M0(2131754980, null), new qd7(b1Var, tL_aiComposeTone, context, rtbVar, (byte) 5), false);
                    I.m(2131232116, new lg2(b1Var, tL_aiComposeTone, (byte) 15), of6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232116, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            rtb rtbVar2 = rtbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), rtbVar2);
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
                                    s0Var.k1.setTitle(of6.M0(2131754993, null));
                                    s0Var.X1.setText(of6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar2, b1Var2.getContext());
                                    String M0 = of6.M0(2131754995, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M0;
                                    pdVar.U = of6.M0(2131754994, null);
                                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(of6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, of6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                s87 s87Var = ((mm8) obj4).b;
                return hm8.d(view, (String) obj2, (String) obj3, s87Var.F0(), s87Var);
            case 2:
                b28 b28Var = (b28) obj2;
                boolean[] zArr = (boolean[]) obj3;
                q18 q18Var = (q18) obj4;
                by0 by0Var = q18Var.c;
                Integer num = (Integer) obj;
                w18 w18Var = b28Var.L0;
                oo5 oo5Var = b28Var.A1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    b28Var.M0(null, new yw4(b28Var, (byte) 26));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    h2f.c(2131624122, 2131747016, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new sa((byte) 10, new sa((byte) 9, new t65(b28Var, q18Var, (byte) 17), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    fd1 fd1Var = b28Var.e2;
                    if (fd1Var != null) {
                        fd1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    q18Var.dismiss();
                    nhb nhbVar = ((rgb) b28Var).y2;
                    nhbVar.d1.M.b(true);
                    nhbVar.v();
                    nhbVar.s(true);
                    nhbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    b7a b7aVar = new b7a(b28Var.getContext(), false, null, new km7(b28Var, (byte) 8), new w73());
                    b7aVar.n(new e18(b28Var, (byte) 3));
                    b7aVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    b28Var.j2 = true;
                    b28Var.c0(b28Var.k0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!xgc.h(b28Var.z1).p()) {
                        try {
                            by0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new b41(by0Var, oo5Var).Q(2131624213, 36, ol.O2(of6.M0(2131744275, null), -1, 2, new e18(b28Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < w18Var.getChildCount(); i2++) {
                        if (w18Var.getChildAt(i2) instanceof pa6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new b41(by0Var, oo5Var).I(2131624080, of6.M0(2131744278, null), of6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    b28Var.L0(null);
                    q18Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                lc9 lc9Var = (lc9) obj2;
                qic qicVar = (qic) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != lc9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) qicVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    od9 U = lc9Var.U(view2);
                    if (U != null) {
                        sparseIntArray.put(U.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                rtb rtbVar2 = (rtb) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(ol.o());
                int i3 = wtb.Fi;
                uub.X(textView, i3, rtbVar2);
                ShapeDrawable b0 = wtb.b0(ol.M(13.0f), wtb.p1(0.15f, wtb.v0(i3, rtbVar2)));
                qub K = uub.K(0.15f, i3);
                textView.setBackground(b0);
                uub.j(textView, b0, K, null, rtbVar2);
                textView.setText(e5b.R0(e5b.K0(l.longValue()) + " 💎", 0.75f));
                d5f.a(textView);
                textView.setOnClickListener(new v29((EditTextBoldCursor) obj2, (Long) obj, (byte) 15));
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
