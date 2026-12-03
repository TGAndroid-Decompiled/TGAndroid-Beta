package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r implements ric {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Context context, stb stbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = stbVar;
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
                final stb stbVar = (stb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    dy5 I = dy5.I(b1Var.c, stbVar, z0Var);
                    I.Z(wtb.b0(pl.M(12.0f), wtb.v0(wtb.d6, stbVar)));
                    I.l(2131232124, qf6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            stb stbVar2 = stbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), stbVar2);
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
                                    s0Var.k1.setTitle(qf6.M0(2131754993, null));
                                    s0Var.X1.setText(qf6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, b1Var2.getContext());
                                    String M0 = qf6.M0(2131754995, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M0;
                                    qdVar.U = qf6.M0(2131754994, null);
                                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(qf6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232371, qf6.M0(2131754980, null), new dd7(b1Var, tL_aiComposeTone, context, stbVar, (byte) 5), false);
                    I.m(2131232116, new mg2(b1Var, tL_aiComposeTone, (byte) 15), qf6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232116, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            stb stbVar2 = stbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), stbVar2);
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
                                    s0Var.k1.setTitle(qf6.M0(2131754993, null));
                                    s0Var.X1.setText(qf6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, b1Var2.getContext());
                                    String M0 = qf6.M0(2131754995, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M0;
                                    qdVar.U = qf6.M0(2131754994, null);
                                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(qf6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, qf6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                u87 u87Var = ((nm8) obj4).b;
                return im8.d(view, (String) obj2, (String) obj3, u87Var.F0(), u87Var);
            case 2:
                c28 c28Var = (c28) obj2;
                boolean[] zArr = (boolean[]) obj3;
                r18 r18Var = (r18) obj4;
                cy0 cy0Var = r18Var.c;
                Integer num = (Integer) obj;
                x18 x18Var = c28Var.L0;
                qo5 qo5Var = c28Var.A1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    c28Var.M0(null, new ax4(c28Var, (byte) 26));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    h2f.c(2131624122, 2131747016, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new sa((byte) 10, new sa((byte) 9, new v65(c28Var, r18Var, (byte) 17), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    gd1 gd1Var = c28Var.e2;
                    if (gd1Var != null) {
                        gd1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    r18Var.dismiss();
                    ohb ohbVar = ((sgb) c28Var).y2;
                    ohbVar.d1.M.b(true);
                    ohbVar.v();
                    ohbVar.s(true);
                    ohbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    c7a c7aVar = new c7a(c28Var.getContext(), false, null, new lm7(c28Var, (byte) 8), new x73());
                    c7aVar.n(new f18(c28Var, (byte) 3));
                    c7aVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    c28Var.j2 = true;
                    c28Var.c0(c28Var.k0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!ygc.h(c28Var.z1).p()) {
                        try {
                            cy0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new c41(cy0Var, qo5Var).Q(2131624213, 36, pl.P2(qf6.M0(2131744273, null), -1, 2, new f18(c28Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < x18Var.getChildCount(); i2++) {
                        if (x18Var.getChildAt(i2) instanceof ra6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new c41(cy0Var, qo5Var).I(2131624080, qf6.M0(2131744276, null), qf6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    c28Var.L0(null);
                    r18Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                mc9 mc9Var = (mc9) obj2;
                ric ricVar = (ric) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != mc9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) ricVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    pd9 U = mc9Var.U(view2);
                    if (U != null) {
                        sparseIntArray.put(U.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                stb stbVar2 = (stb) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(pl.o());
                int i3 = wtb.Fi;
                uub.X(textView, i3, stbVar2);
                ShapeDrawable b0 = wtb.b0(pl.M(13.0f), wtb.p1(0.15f, wtb.v0(i3, stbVar2)));
                qub K = uub.K(0.15f, i3);
                textView.setBackground(b0);
                uub.j(textView, b0, K, null, stbVar2);
                textView.setText(f5b.R0(f5b.K0(l.longValue()) + " 💎", 0.75f));
                d5f.a(textView);
                textView.setOnClickListener(new w29((EditTextBoldCursor) obj2, (Long) obj, (byte) 15));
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
