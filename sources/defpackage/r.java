package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r implements hlc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Context context, iwb iwbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = iwbVar;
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
                final iwb iwbVar = (iwb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    wz5 I = wz5.I(b1Var.c, iwbVar, z0Var);
                    I.Z(nwb.b0(bm.M(12.0f), nwb.w0(nwb.d6, iwbVar)));
                    I.l(2131232126, kh6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            iwb iwbVar2 = iwbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), iwbVar2);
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
                                    s0Var.k1.setTitle(kh6.M0(2131754993, null));
                                    s0Var.X1.setText(kh6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar2, b1Var2.getContext());
                                    String M0 = kh6.M0(2131754995, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = kh6.M0(2131754994, null);
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    alertDialog$Builder.j(kh6.M0(2131751556, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232373, kh6.M0(2131754980, null), new nf7(b1Var, tL_aiComposeTone, context, iwbVar, (byte) 5), false);
                    I.m(2131232118, new ug2(b1Var, tL_aiComposeTone, (byte) 15), kh6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232118, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            iwb iwbVar2 = iwbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), iwbVar2);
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
                                    s0Var.k1.setTitle(kh6.M0(2131754993, null));
                                    s0Var.X1.setText(kh6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar2, b1Var2.getContext());
                                    String M0 = kh6.M0(2131754995, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = kh6.M0(2131754994, null);
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    alertDialog$Builder.j(kh6.M0(2131751556, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, kh6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                pa7 pa7Var = ((ip8) obj4).b;
                return dp8.d(view, (String) obj2, (String) obj3, pa7Var.F0(), pa7Var);
            case 2:
                y48 y48Var = (y48) obj2;
                boolean[] zArr = (boolean[]) obj3;
                m48 m48Var = (m48) obj4;
                my0 my0Var = m48Var.c;
                Integer num = (Integer) obj;
                s48 s48Var = y48Var.r0;
                hq5 hq5Var = y48Var.g1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    y48Var.F0(null, new sx4(y48Var, (byte) 27));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    c5f.c(2131624123, 2131746968, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new u75(y48Var, m48Var, (byte) 18), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    qd1 qd1Var = y48Var.K1;
                    if (qd1Var != null) {
                        qd1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    m48Var.dismiss();
                    gkb gkbVar = ((kjb) y48Var).e2;
                    gkbVar.d1.M.b(true);
                    gkbVar.v();
                    gkbVar.s(true);
                    gkbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    q9a q9aVar = new q9a(y48Var.getContext(), false, null, new io7(y48Var, (byte) 7), new g83());
                    q9aVar.n(new a48(y48Var, (byte) 3));
                    q9aVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    y48Var.P1 = true;
                    y48Var.U(y48Var.c0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!njc.h(y48Var.f1).p()) {
                        try {
                            my0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new m41(my0Var, hq5Var).Q(2131624214, 36, bm.Q2(kh6.M0(2131744222, null), -1, 2, new a48(y48Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < s48Var.getChildCount(); i2++) {
                        if (s48Var.getChildAt(i2) instanceof lc6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new m41(my0Var, hq5Var).I(2131624081, kh6.M0(2131744225, null), kh6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    y48Var.E0(null);
                    m48Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                hf9 hf9Var = (hf9) obj2;
                hlc hlcVar = (hlc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != hf9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) hlcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    ig9 U = hf9Var.U(view2);
                    if (U != null) {
                        sparseIntArray.put(U.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                iwb iwbVar2 = (iwb) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(bm.o());
                int i3 = nwb.Di;
                lxb.X(textView, i3, iwbVar2);
                ShapeDrawable b0 = nwb.b0(bm.M(13.0f), nwb.r1(0.15f, nwb.w0(i3, iwbVar2)));
                hxb K = lxb.K(0.15f, i3);
                textView.setBackground(b0);
                lxb.j(textView, b0, K, null, iwbVar2);
                textView.setText(y7b.R0(y7b.K0(l.longValue()) + " 💎", 0.75f));
                w7f.a(textView);
                textView.setOnClickListener(new px8((EditTextBoldCursor) obj2, (Long) obj, (byte) 18));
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
