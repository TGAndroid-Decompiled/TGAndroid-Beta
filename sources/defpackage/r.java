package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r implements thc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Context context, ysb ysbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = ysbVar;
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
                final ysb ysbVar = (ysb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    ix5 I = ix5.I(b1Var.c, ysbVar, z0Var);
                    I.Z(ctb.b0(gl.M(12.0f), ctb.v0(ctb.d6, ysbVar)));
                    I.l(2131232124, ve6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            ysb ysbVar2 = ysbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), ysbVar2);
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
                                    s0Var.k1.setTitle(ve6.M0(2131754993, null));
                                    s0Var.X1.setText(ve6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar2, b1Var2.getContext());
                                    String M0 = ve6.M0(2131754995, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    hdVar.U = ve6.M0(2131754994, null);
                                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(ve6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232371, ve6.M0(2131754980, null), new yc7(b1Var, tL_aiComposeTone, context, ysbVar, (byte) 5), false);
                    I.m(2131232116, new yf2(b1Var, tL_aiComposeTone, (byte) 15), ve6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232116, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            ysb ysbVar2 = ysbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), ysbVar2);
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
                                    s0Var.k1.setTitle(ve6.M0(2131754993, null));
                                    s0Var.X1.setText(ve6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar2, b1Var2.getContext());
                                    String M0 = ve6.M0(2131754995, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    hdVar.U = ve6.M0(2131754994, null);
                                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(ve6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, ve6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                a87 a87Var = ((wl8) obj4).b;
                return rl8.d(view, (String) obj2, (String) obj3, a87Var.F0(), a87Var);
            case 2:
                l18 l18Var = (l18) obj2;
                boolean[] zArr = (boolean[]) obj3;
                a18 a18Var = (a18) obj4;
                px0 px0Var = a18Var.c;
                Integer num = (Integer) obj;
                g18 g18Var = l18Var.H0;
                vn5 vn5Var = l18Var.w1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    l18Var.K0(null, new fw4(l18Var, (byte) 26));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    j1f.c(2131624122, 2131747021, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ra((byte) 10, new ra((byte) 9, new a65(l18Var, a18Var, (byte) 17), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    tc1 tc1Var = l18Var.a2;
                    if (tc1Var != null) {
                        tc1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    a18Var.dismiss();
                    ugb ugbVar = ((yfb) l18Var).u2;
                    ugbVar.d1.M.b(true);
                    ugbVar.v();
                    ugbVar.s(true);
                    ugbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    l6a l6aVar = new l6a(l18Var.getContext(), false, null, new vl7(l18Var, (byte) 8), new d73());
                    l6aVar.n(new o08(l18Var, (byte) 3));
                    l6aVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    l18Var.f2 = true;
                    l18Var.a0(l18Var.i0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!bgc.h(l18Var.v1).p()) {
                        try {
                            px0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new p31(px0Var, vn5Var).Q(2131624213, 36, gl.O2(ve6.M0(2131744281, null), -1, 2, new o08(l18Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < g18Var.getChildCount(); i2++) {
                        if (g18Var.getChildAt(i2) instanceof w96) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new p31(px0Var, vn5Var).I(2131624080, ve6.M0(2131744284, null), ve6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    l18Var.J0(null);
                    a18Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                tb9 tb9Var = (tb9) obj2;
                thc thcVar = (thc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != tb9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) thcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    yc9 U = tb9Var.U(view2);
                    if (U != null) {
                        sparseIntArray.put(U.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                ysb ysbVar2 = (ysb) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(gl.o());
                int i3 = ctb.Fi;
                aub.X(textView, i3, ysbVar2);
                ShapeDrawable b0 = ctb.b0(gl.M(13.0f), ctb.p1(0.15f, ctb.v0(i3, ysbVar2)));
                wtb K = aub.K(0.15f, i3);
                textView.setBackground(b0);
                aub.j(textView, b0, K, null, ysbVar2);
                textView.setText(l4b.Q0(l4b.J0(l.longValue()) + " 💎", 0.75f));
                f4f.a(textView);
                textView.setOnClickListener(new e29((EditTextBoldCursor) obj2, (Long) obj, (byte) 15));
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
