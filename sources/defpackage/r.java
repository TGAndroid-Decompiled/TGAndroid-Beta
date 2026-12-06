package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r implements nkc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Context context, nvb nvbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = nvbVar;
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
                final nvb nvbVar = (nvb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    sy5 I = sy5.I(b1Var.c, nvbVar, z0Var);
                    I.Z(svb.b0(ul.M(12.0f), svb.w0(svb.d6, nvbVar)));
                    I.l(2131232124, fg6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            nvb nvbVar2 = nvbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), nvbVar2);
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
                                    s0Var.k1.setTitle(fg6.M0(2131754993, null));
                                    s0Var.X1.setText(fg6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar2, b1Var2.getContext());
                                    String M0 = fg6.M0(2131754995, null);
                                    wd wdVar = alertDialog$Builder.a;
                                    wdVar.S = M0;
                                    wdVar.U = fg6.M0(2131754994, null);
                                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                    alertDialog$Builder.j(fg6.M0(2131751556, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232371, fg6.M0(2131754980, null), new ie7(b1Var, tL_aiComposeTone, context, nvbVar, (byte) 5), false);
                    I.m(2131232116, new qg2(b1Var, tL_aiComposeTone, (byte) 15), fg6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232116, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            nvb nvbVar2 = nvbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), nvbVar2);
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
                                    s0Var.k1.setTitle(fg6.M0(2131754993, null));
                                    s0Var.X1.setText(fg6.M0(2131754976, null));
                                    s0Var.U0();
                                    s0Var.e2.O(false);
                                    s0Var.c2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar2, b1Var2.getContext());
                                    String M0 = fg6.M0(2131754995, null);
                                    wd wdVar = alertDialog$Builder.a;
                                    wdVar.S = M0;
                                    wdVar.U = fg6.M0(2131754994, null);
                                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                    alertDialog$Builder.j(fg6.M0(2131751556, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, fg6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                k97 k97Var = ((bo8) obj4).b;
                return wn8.d(view, (String) obj2, (String) obj3, k97Var.F0(), k97Var);
            case 2:
                q38 q38Var = (q38) obj2;
                boolean[] zArr = (boolean[]) obj3;
                f38 f38Var = (f38) obj4;
                hy0 hy0Var = f38Var.c;
                Integer num = (Integer) obj;
                l38 l38Var = q38Var.r0;
                dp5 dp5Var = q38Var.g1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    q38Var.F0(null, new ox4(q38Var, (byte) 27));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    h4f.c(2131624123, 2131746977, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ua((byte) 10, new ua((byte) 9, new j75(q38Var, f38Var, (byte) 17), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    ld1 ld1Var = q38Var.K1;
                    if (ld1Var != null) {
                        ld1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    f38Var.dismiss();
                    kjb kjbVar = ((oib) q38Var).e2;
                    kjbVar.d1.M.b(true);
                    kjbVar.v();
                    kjbVar.s(true);
                    kjbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    v8a v8aVar = new v8a(q38Var.getContext(), false, null, new cn7(q38Var, (byte) 7), new b83());
                    v8aVar.n(new t28(q38Var, (byte) 3));
                    v8aVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    q38Var.P1 = true;
                    q38Var.U(q38Var.c0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!uic.h(q38Var.f1).p()) {
                        try {
                            hy0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new h41(hy0Var, dp5Var).Q(2131624214, 36, ul.P2(fg6.M0(2131744231, null), -1, 2, new t28(q38Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < l38Var.getChildCount(); i2++) {
                        if (l38Var.getChildAt(i2) instanceof gb6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new h41(hy0Var, dp5Var).I(2131624081, fg6.M0(2131744234, null), fg6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    q38Var.E0(null);
                    f38Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                ce9 ce9Var = (ce9) obj2;
                nkc nkcVar = (nkc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != ce9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) nkcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    ef9 U = ce9Var.U(view2);
                    if (U != null) {
                        sparseIntArray.put(U.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                nvb nvbVar2 = (nvb) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(ul.o());
                int i3 = svb.Di;
                qwb.X(textView, i3, nvbVar2);
                ShapeDrawable b0 = svb.b0(ul.M(13.0f), svb.r1(0.15f, svb.w0(i3, nvbVar2)));
                mwb K = qwb.K(0.15f, i3);
                textView.setBackground(b0);
                qwb.j(textView, b0, K, null, nvbVar2);
                textView.setText(c7b.R0(c7b.K0(l.longValue()) + " 💎", 0.75f));
                b7f.a(textView);
                textView.setOnClickListener(new x39((EditTextBoldCursor) obj2, (Long) obj, (byte) 16));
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
