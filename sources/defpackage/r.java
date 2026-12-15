package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r implements dnc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Context context, cyb cybVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = cybVar;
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
                final cyb cybVar = (cyb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    v06 I = v06.I(b1Var.c, cybVar, z0Var);
                    I.Z(gyb.Y(bm.M(12.0f), gyb.u0(gyb.X5, cybVar)));
                    I.l(2131232126, ki6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            cyb cybVar2 = cybVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), cybVar2);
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
                                    s0Var.k1.setTitle(ki6.M0(2131754993, null));
                                    s0Var.X1.setText(ki6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar2, b1Var2.getContext());
                                    String M0 = ki6.M0(2131754995, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = ki6.M0(2131754994, null);
                                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(ki6.M0(2131751557, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232373, ki6.M0(2131754980, null), new eg7(b1Var, tL_aiComposeTone, context, cybVar, (byte) 5), false);
                    I.m(2131232118, new ch2(b1Var, tL_aiComposeTone, (byte) 15), ki6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232118, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            cyb cybVar2 = cybVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), cybVar2);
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
                                    s0Var.k1.setTitle(ki6.M0(2131754993, null));
                                    s0Var.X1.setText(ki6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar2, b1Var2.getContext());
                                    String M0 = ki6.M0(2131754995, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = ki6.M0(2131754994, null);
                                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(ki6.M0(2131751557, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, ki6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                db7 db7Var = ((eq8) obj4).b;
                return zp8.d(view, (String) obj2, (String) obj3, db7Var.F0(), db7Var);
            case 2:
                u58 u58Var = (u58) obj2;
                boolean[] zArr = (boolean[]) obj3;
                j58 j58Var = (j58) obj4;
                my0 my0Var = j58Var.c;
                Integer num = (Integer) obj;
                p58 p58Var = u58Var.s0;
                gr5 gr5Var = u58Var.h1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    u58Var.F0(null, new jy4(u58Var, (byte) 27));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    b7f.c(2131624123, 2131746944, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new o85(u58Var, j58Var, (byte) 19), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    td1 td1Var = u58Var.L1;
                    if (td1Var != null) {
                        td1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    j58Var.dismiss();
                    zlb zlbVar = ((dlb) u58Var).f2;
                    zlbVar.d1.M.b(true);
                    zlbVar.v();
                    zlbVar.s(true);
                    zlbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    taa taaVar = new taa(u58Var.getContext(), false, null, new ob7(u58Var, (byte) 9), new s83());
                    taaVar.n(new x48(u58Var, (byte) 3));
                    taaVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    u58Var.Q1 = true;
                    u58Var.U(u58Var.c0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!ilc.h(u58Var.g1).p()) {
                        try {
                            my0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new m41(my0Var, gr5Var).Q(2131624214, 36, bm.Q2(ki6.M0(2131744192, null), -1, 2, new x48(u58Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < p58Var.getChildCount(); i2++) {
                        if (p58Var.getChildAt(i2) instanceof ld6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new m41(my0Var, gr5Var).I(2131624081, ki6.M0(2131744195, null), ki6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    u58Var.E0(null);
                    j58Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                gg9 gg9Var = (gg9) obj2;
                dnc dncVar = (dnc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != gg9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) dncVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    hh9 V = gg9Var.V(view2);
                    if (V != null) {
                        sparseIntArray.put(V.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                cyb cybVar2 = (cyb) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(bm.o());
                int i3 = gyb.xi;
                izb.X(textView, i3, cybVar2);
                ShapeDrawable Y = gyb.Y(bm.M(13.0f), gyb.p1(0.15f, gyb.u0(i3, cybVar2)));
                ezb K = izb.K(0.15f, i3);
                textView.setBackground(Y);
                izb.j(textView, Y, K, null, cybVar2);
                textView.setText(m9b.S0(m9b.L0(l.longValue()) + " 💎", 0.75f));
                v9f.a(textView);
                textView.setOnClickListener(new ny8((EditTextBoldCursor) obj2, (Long) obj, (byte) 17));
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
