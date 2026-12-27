package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class q implements rhe {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public q(Context context, krd krdVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = krdVar;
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
                final a1 a1Var = (a1) obj2;
                final krd krdVar = (krd) obj3;
                Context context = (Context) obj4;
                y0 y0Var = (y0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = y0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    y66 I = y66.I(a1Var.c, krdVar, y0Var);
                    I.Z(ord.Z(an.M(12.0f), ord.u0(ord.X5, krdVar)));
                    I.l(2131232131, qo6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            krd krdVar2 = krdVar;
                            a1 a1Var2 = a1Var;
                            switch (b2) {
                                case 0:
                                    r0 r0Var = new r0(a1Var2.getContext(), krdVar2);
                                    r0Var.d2 = tL_aiComposeTone2;
                                    r0Var.b2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    r0Var.W0();
                                    r0Var.U1.setText(r0Var.d2.title);
                                    r0Var.V1.setText(r0Var.d2.prompt);
                                    if (r0Var.d2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    r0Var.X1.a(z, false);
                                    r0Var.n1.setTitle(qo6.M0(2131754993, null));
                                    r0Var.a2.setText(qo6.M0(2131754976, null));
                                    r0Var.V0();
                                    r0Var.h2.O(false);
                                    r0Var.f2 = new g(a1Var2, (byte) 2);
                                    r0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, a1Var2.getContext());
                                    String M0 = qo6.M0(2131754995, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    dfVar.X = qo6.M0(2131754994, null);
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(qo6.M0(2131751521, null), new n(a1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232378, qo6.M0(2131754980, null), new dm7(a1Var, tL_aiComposeTone, context, krdVar, (byte) 5), false);
                    I.m(2131232123, new aj2(a1Var, tL_aiComposeTone, (byte) 15), qo6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232123, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            krd krdVar2 = krdVar;
                            a1 a1Var2 = a1Var;
                            switch (b2) {
                                case 0:
                                    r0 r0Var = new r0(a1Var2.getContext(), krdVar2);
                                    r0Var.d2 = tL_aiComposeTone2;
                                    r0Var.b2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    r0Var.W0();
                                    r0Var.U1.setText(r0Var.d2.title);
                                    r0Var.V1.setText(r0Var.d2.prompt);
                                    if (r0Var.d2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    r0Var.X1.a(z, false);
                                    r0Var.n1.setTitle(qo6.M0(2131754993, null));
                                    r0Var.a2.setText(qo6.M0(2131754976, null));
                                    r0Var.V0();
                                    r0Var.h2.O(false);
                                    r0Var.f2 = new g(a1Var2, (byte) 2);
                                    r0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, a1Var2.getContext());
                                    String M0 = qo6.M0(2131754995, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    dfVar.X = qo6.M0(2131754994, null);
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(qo6.M0(2131751521, null), new n(a1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, qo6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                vh7 vh7Var = ((dy8) obj4).b;
                return yx8.d(view, (String) obj2, (String) obj3, vh7Var.I0(), vh7Var);
            case 2:
                sd8 sd8Var = (sd8) obj2;
                boolean[] zArr = (boolean[]) obj3;
                id8 id8Var = (id8) obj4;
                uz0 uz0Var = id8Var.c;
                Integer num = (Integer) obj;
                od8 od8Var = sd8Var.v0;
                ww5 ww5Var = sd8Var.m1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    sd8Var.F0(null, new j35(sd8Var, (byte) 27));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    o3h.c(2131624140, 2131746867, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new ee5(sd8Var, id8Var, (byte) 21), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    ef1 ef1Var = sd8Var.Q1;
                    if (ef1Var != null) {
                        ef1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    id8Var.dismiss();
                    lvb lvbVar = ((qub) sd8Var).k2;
                    lvbVar.g1.P.b(true);
                    lvbVar.v();
                    lvbVar.s(true);
                    lvbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    vja vjaVar = new vja(sd8Var.getContext(), false, null, new gi7(sd8Var, (byte) 9), new ua3());
                    vjaVar.m(new uc8(sd8Var, (byte) 3));
                    vjaVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    sd8Var.V1 = true;
                    sd8Var.U(sd8Var.c0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!mfe.h(sd8Var.l1).p()) {
                        try {
                            uz0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new x51(uz0Var, ww5Var).Q(2131624228, 36, an.S2(qo6.M0(2131744085, null), -1, 2, new uc8(sd8Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < od8Var.getChildCount(); i2++) {
                        if (od8Var.getChildAt(i2) instanceof sj6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new x51(uz0Var, ww5Var).I(2131624098, qo6.M0(2131744088, null), qo6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    sd8Var.E0(null);
                    id8Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                oo9 oo9Var = (oo9) obj2;
                rhe rheVar = (rhe) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != oo9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) rheVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    pp9 W = oo9Var.W(view2);
                    if (W != null) {
                        sparseIntArray.put(W.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                krd krdVar2 = (krd) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(an.o());
                int i3 = ord.xi;
                qsd.X(textView, i3, krdVar2);
                ShapeDrawable Z = ord.Z(an.M(13.0f), ord.q1(0.15f, ord.u0(i3, krdVar2)));
                msd K = qsd.K(0.15f, i3);
                textView.setBackground(Z);
                qsd.j(textView, Z, K, null, krdVar2);
                textView.setText(wib.Z0(wib.S0(l.longValue()) + " 💎", 0.75f));
                m6h.a(textView);
                textView.setOnClickListener(new n69((EditTextBoldCursor) obj2, (Long) obj, (byte) 17));
                return textView;
        }
    }

    public q(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
