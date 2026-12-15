package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r implements ymc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Context context, yxb yxbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = yxbVar;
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
                final yxb yxbVar = (yxb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    s06 I = s06.I(b1Var.c, yxbVar, z0Var);
                    I.Z(cyb.Y(bm.M(12.0f), cyb.u0(cyb.X5, yxbVar)));
                    I.l(2131232126, hi6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            yxb yxbVar2 = yxbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), yxbVar2);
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
                                    s0Var.k1.setTitle(hi6.M0(2131754993, null));
                                    s0Var.X1.setText(hi6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar2, b1Var2.getContext());
                                    String M0 = hi6.M0(2131754995, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = hi6.M0(2131754994, null);
                                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(hi6.M0(2131751557, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232373, hi6.M0(2131754980, null), new bg7(b1Var, tL_aiComposeTone, context, yxbVar, (byte) 5), false);
                    I.m(2131232118, new ch2(b1Var, tL_aiComposeTone, (byte) 15), hi6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232118, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            yxb yxbVar2 = yxbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), yxbVar2);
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
                                    s0Var.k1.setTitle(hi6.M0(2131754993, null));
                                    s0Var.X1.setText(hi6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar2, b1Var2.getContext());
                                    String M0 = hi6.M0(2131754995, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = hi6.M0(2131754994, null);
                                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(hi6.M0(2131751557, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, hi6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                ab7 ab7Var = ((bq8) obj4).b;
                return wp8.d(view, (String) obj2, (String) obj3, ab7Var.F0(), ab7Var);
            case 2:
                r58 r58Var = (r58) obj2;
                boolean[] zArr = (boolean[]) obj3;
                g58 g58Var = (g58) obj4;
                my0 my0Var = g58Var.c;
                Integer num = (Integer) obj;
                m58 m58Var = r58Var.s0;
                dr5 dr5Var = r58Var.h1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    r58Var.F0(null, new gy4(r58Var, (byte) 27));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    x6f.c(2131624123, 2131746944, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new l85(r58Var, g58Var, (byte) 19), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    td1 td1Var = r58Var.L1;
                    if (td1Var != null) {
                        td1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    g58Var.dismiss();
                    ulb ulbVar = ((ykb) r58Var).f2;
                    ulbVar.d1.M.b(true);
                    ulbVar.v();
                    ulbVar.s(true);
                    ulbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    qaa qaaVar = new qaa(r58Var.getContext(), false, null, new lb7(r58Var, (byte) 9), new s83());
                    qaaVar.n(new u48(r58Var, (byte) 3));
                    qaaVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    r58Var.Q1 = true;
                    r58Var.U(r58Var.c0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!dlc.h(r58Var.g1).p()) {
                        try {
                            my0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new m41(my0Var, dr5Var).Q(2131624214, 36, bm.Q2(hi6.M0(2131744192, null), -1, 2, new u48(r58Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < m58Var.getChildCount(); i2++) {
                        if (m58Var.getChildAt(i2) instanceof id6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new m41(my0Var, dr5Var).I(2131624081, hi6.M0(2131744195, null), hi6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    r58Var.E0(null);
                    g58Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                dg9 dg9Var = (dg9) obj2;
                ymc ymcVar = (ymc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != dg9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) ymcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    eh9 V = dg9Var.V(view2);
                    if (V != null) {
                        sparseIntArray.put(V.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                yxb yxbVar2 = (yxb) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(bm.o());
                int i3 = cyb.xi;
                ezb.X(textView, i3, yxbVar2);
                ShapeDrawable Y = cyb.Y(bm.M(13.0f), cyb.p1(0.15f, cyb.u0(i3, yxbVar2)));
                azb K = ezb.K(0.15f, i3);
                textView.setBackground(Y);
                ezb.j(textView, Y, K, null, yxbVar2);
                textView.setText(j9b.S0(j9b.L0(l.longValue()) + " 💎", 0.75f));
                r9f.a(textView);
                textView.setOnClickListener(new ky8((EditTextBoldCursor) obj2, (Long) obj, (byte) 17));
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
