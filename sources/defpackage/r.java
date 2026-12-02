package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r implements whc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Context context, atb atbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = atbVar;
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
                final atb atbVar = (atb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    hx5 I = hx5.I(b1Var.c, atbVar, z0Var);
                    I.Z(etb.b0(gl.M(12.0f), etb.v0(etb.d6, atbVar)));
                    I.l(2131232124, ue6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            atb atbVar2 = atbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), atbVar2);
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
                                    s0Var.k1.setTitle(ue6.M0(2131754993, null));
                                    s0Var.X1.setText(ue6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar2, b1Var2.getContext());
                                    String M0 = ue6.M0(2131754995, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    hdVar.U = ue6.M0(2131754994, null);
                                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(ue6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232371, ue6.M0(2131754980, null), new yc7(b1Var, tL_aiComposeTone, context, atbVar, (byte) 5), false);
                    I.m(2131232116, new yf2(b1Var, tL_aiComposeTone, (byte) 15), ue6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232116, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            atb atbVar2 = atbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), atbVar2);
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
                                    s0Var.k1.setTitle(ue6.M0(2131754993, null));
                                    s0Var.X1.setText(ue6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar2, b1Var2.getContext());
                                    String M0 = ue6.M0(2131754995, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    hdVar.U = ue6.M0(2131754994, null);
                                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(ue6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, ue6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                z77 z77Var = ((xl8) obj4).b;
                return sl8.d(view, (String) obj2, (String) obj3, z77Var.F0(), z77Var);
            case 2:
                m18 m18Var = (m18) obj2;
                boolean[] zArr = (boolean[]) obj3;
                b18 b18Var = (b18) obj4;
                px0 px0Var = b18Var.c;
                Integer num = (Integer) obj;
                h18 h18Var = m18Var.H0;
                un5 un5Var = m18Var.w1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    m18Var.K0(null, new ew4(m18Var, (byte) 26));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    k1f.c(2131624122, 2131747016, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ra((byte) 10, new ra((byte) 9, new z55(m18Var, b18Var, (byte) 17), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    tc1 tc1Var = m18Var.a2;
                    if (tc1Var != null) {
                        tc1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    b18Var.dismiss();
                    vgb vgbVar = ((zfb) m18Var).u2;
                    vgbVar.d1.M.b(true);
                    vgbVar.v();
                    vgbVar.s(true);
                    vgbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    m6a m6aVar = new m6a(m18Var.getContext(), false, null, new vl7(m18Var, (byte) 8), new d73());
                    m6aVar.n(new p08(m18Var, (byte) 3));
                    m6aVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    m18Var.f2 = true;
                    m18Var.a0(m18Var.i0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!dgc.h(m18Var.v1).p()) {
                        try {
                            px0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new p31(px0Var, un5Var).Q(2131624213, 36, gl.O2(ue6.M0(2131744276, null), -1, 2, new p08(m18Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < h18Var.getChildCount(); i2++) {
                        if (h18Var.getChildAt(i2) instanceof w96) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new p31(px0Var, un5Var).I(2131624080, ue6.M0(2131744279, null), ue6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    m18Var.J0(null);
                    b18Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                ub9 ub9Var = (ub9) obj2;
                whc whcVar = (whc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != ub9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) whcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    zc9 U = ub9Var.U(view2);
                    if (U != null) {
                        sparseIntArray.put(U.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                atb atbVar2 = (atb) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(gl.o());
                int i3 = etb.Fi;
                cub.X(textView, i3, atbVar2);
                ShapeDrawable b0 = etb.b0(gl.M(13.0f), etb.p1(0.15f, etb.v0(i3, atbVar2)));
                ytb K = cub.K(0.15f, i3);
                textView.setBackground(b0);
                cub.j(textView, b0, K, null, atbVar2);
                textView.setText(m4b.R0(m4b.K0(l.longValue()) + " 💎", 0.75f));
                g4f.a(textView);
                textView.setOnClickListener(new f29((EditTextBoldCursor) obj2, (Long) obj, (byte) 15));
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
