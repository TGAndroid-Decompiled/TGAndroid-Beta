package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r implements gkc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Context context, hvb hvbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = hvbVar;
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
                final hvb hvbVar = (hvb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    ny5 I = ny5.I(b1Var.c, hvbVar, z0Var);
                    I.Z(lvb.b0(pl.M(12.0f), lvb.v0(lvb.d6, hvbVar)));
                    I.l(2131232124, ag6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            hvb hvbVar2 = hvbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), hvbVar2);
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
                                    s0Var.k1.setTitle(ag6.M0(2131754993, null));
                                    s0Var.X1.setText(ag6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, b1Var2.getContext());
                                    String M0 = ag6.M0(2131754995, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M0;
                                    qdVar.U = ag6.M0(2131754994, null);
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(ag6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232371, ag6.M0(2131754980, null), new ed7(b1Var, tL_aiComposeTone, context, hvbVar, (byte) 5), false);
                    I.m(2131232116, new lg2(b1Var, tL_aiComposeTone, (byte) 15), ag6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232116, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            hvb hvbVar2 = hvbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), hvbVar2);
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
                                    s0Var.k1.setTitle(ag6.M0(2131754993, null));
                                    s0Var.X1.setText(ag6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, b1Var2.getContext());
                                    String M0 = ag6.M0(2131754995, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M0;
                                    qdVar.U = ag6.M0(2131754994, null);
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(ag6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, ag6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                e97 e97Var = ((un8) obj4).b;
                return pn8.d(view, (String) obj2, (String) obj3, e97Var.F0(), e97Var);
            case 2:
                j38 j38Var = (j38) obj2;
                boolean[] zArr = (boolean[]) obj3;
                y28 y28Var = (y28) obj4;
                cy0 cy0Var = y28Var.c;
                Integer num = (Integer) obj;
                e38 e38Var = j38Var.L0;
                xo5 xo5Var = j38Var.A1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    j38Var.M0(null, new ix4(j38Var, (byte) 27));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    d4f.c(2131624122, 2131746976, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new sa((byte) 10, new sa((byte) 9, new d75(j38Var, y28Var, (byte) 17), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    gd1 gd1Var = j38Var.e2;
                    if (gd1Var != null) {
                        gd1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    y28Var.dismiss();
                    bjb bjbVar = ((fib) j38Var).y2;
                    bjbVar.d1.M.b(true);
                    bjbVar.v();
                    bjbVar.s(true);
                    bjbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    k8a k8aVar = new k8a(j38Var.getContext(), false, null, new wm7(j38Var, (byte) 7), new w73());
                    k8aVar.n(new m28(j38Var, (byte) 3));
                    k8aVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    j38Var.j2 = true;
                    j38Var.c0(j38Var.k0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!nic.h(j38Var.z1).p()) {
                        try {
                            cy0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new c41(cy0Var, xo5Var).Q(2131624213, 36, pl.P2(ag6.M0(2131744230, null), -1, 2, new m28(j38Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < e38Var.getChildCount(); i2++) {
                        if (e38Var.getChildAt(i2) instanceof bb6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new c41(cy0Var, xo5Var).I(2131624080, ag6.M0(2131744233, null), ag6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    j38Var.L0(null);
                    y28Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                td9 td9Var = (td9) obj2;
                gkc gkcVar = (gkc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != td9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) gkcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    ue9 U = td9Var.U(view2);
                    if (U != null) {
                        sparseIntArray.put(U.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                hvb hvbVar2 = (hvb) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(pl.o());
                int i3 = lvb.Fi;
                jwb.X(textView, i3, hvbVar2);
                ShapeDrawable b0 = lvb.b0(pl.M(13.0f), lvb.p1(0.15f, lvb.v0(i3, hvbVar2)));
                fwb K = jwb.K(0.15f, i3);
                textView.setBackground(b0);
                jwb.j(textView, b0, K, null, hvbVar2);
                textView.setText(t6b.R0(t6b.K0(l.longValue()) + " 💎", 0.75f));
                x6f.a(textView);
                textView.setOnClickListener(new o39((EditTextBoldCursor) obj2, (Long) obj, (byte) 16));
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
