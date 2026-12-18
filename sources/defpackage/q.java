package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class q implements zvc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public q(Context context, f6c f6cVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = f6cVar;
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
                final f6c f6cVar = (f6c) obj3;
                Context context = (Context) obj4;
                y0 y0Var = (y0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = y0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    y56 I = y56.I(a1Var.c, f6cVar, y0Var);
                    I.Z(j6c.Y(cm.M(12.0f), j6c.u0(j6c.X5, f6cVar)));
                    I.l(2131232130, on6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            f6c f6cVar2 = f6cVar;
                            a1 a1Var2 = a1Var;
                            switch (b2) {
                                case 0:
                                    r0 r0Var = new r0(a1Var2.getContext(), f6cVar2);
                                    r0Var.d2 = tL_aiComposeTone2;
                                    r0Var.b2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    r0Var.V0();
                                    r0Var.U1.setText(r0Var.d2.title);
                                    r0Var.V1.setText(r0Var.d2.prompt);
                                    if (r0Var.d2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    r0Var.X1.a(z, false);
                                    r0Var.n1.setTitle(on6.M0(2131754993, null));
                                    r0Var.a2.setText(on6.M0(2131754976, null));
                                    r0Var.U0();
                                    r0Var.h2.O(false);
                                    r0Var.f2 = new g(a1Var2, (byte) 2);
                                    r0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, a1Var2.getContext());
                                    String M0 = on6.M0(2131754995, null);
                                    ee eeVar = alertDialog$Builder.a;
                                    eeVar.V = M0;
                                    eeVar.X = on6.M0(2131754994, null);
                                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(on6.M0(2131751557, null), new n(a1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232377, on6.M0(2131754980, null), new tl7(a1Var, tL_aiComposeTone, context, f6cVar, (byte) 5), false);
                    I.m(2131232122, new fi2(a1Var, tL_aiComposeTone, (byte) 15), on6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232122, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            f6c f6cVar2 = f6cVar;
                            a1 a1Var2 = a1Var;
                            switch (b2) {
                                case 0:
                                    r0 r0Var = new r0(a1Var2.getContext(), f6cVar2);
                                    r0Var.d2 = tL_aiComposeTone2;
                                    r0Var.b2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    r0Var.V0();
                                    r0Var.U1.setText(r0Var.d2.title);
                                    r0Var.V1.setText(r0Var.d2.prompt);
                                    if (r0Var.d2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    r0Var.X1.a(z, false);
                                    r0Var.n1.setTitle(on6.M0(2131754993, null));
                                    r0Var.a2.setText(on6.M0(2131754976, null));
                                    r0Var.U0();
                                    r0Var.h2.O(false);
                                    r0Var.f2 = new g(a1Var2, (byte) 2);
                                    r0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, a1Var2.getContext());
                                    String M0 = on6.M0(2131754995, null);
                                    ee eeVar = alertDialog$Builder.a;
                                    eeVar.V = M0;
                                    eeVar.X = on6.M0(2131754994, null);
                                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(on6.M0(2131751557, null), new n(a1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, on6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                ug7 ug7Var = ((vw8) obj4).b;
                return qw8.d(view, (String) obj2, (String) obj3, ug7Var.F0(), ug7Var);
            case 2:
                ic8 ic8Var = (ic8) obj2;
                boolean[] zArr = (boolean[]) obj3;
                xb8 xb8Var = (xb8) obj4;
                az0 az0Var = xb8Var.c;
                Integer num = (Integer) obj;
                dc8 dc8Var = ic8Var.v0;
                yv5 yv5Var = ic8Var.k1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    ic8Var.F0(null, new k25(ic8Var, (byte) 27));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    uhf.c(2131624139, 2131746908, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new cd5(ic8Var, xb8Var, (byte) 19), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    ke1 ke1Var = ic8Var.O1;
                    if (ke1Var != null) {
                        ke1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    xb8Var.dismiss();
                    qtb qtbVar = ((vsb) ic8Var).i2;
                    qtbVar.g1.P.b(true);
                    qtbVar.v();
                    qtbVar.s(true);
                    qtbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    mia miaVar = new mia(ic8Var.getContext(), false, null, new hi7(ic8Var, (byte) 8), new y93());
                    miaVar.m(new kb8(ic8Var, (byte) 3));
                    miaVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    ic8Var.T1 = true;
                    ic8Var.U(ic8Var.c0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!ztc.h(ic8Var.j1).p()) {
                        try {
                            az0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new d51(az0Var, yv5Var).Q(2131624227, 36, cm.Q2(on6.M0(2131744156, null), -1, 2, new kb8(ic8Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < dc8Var.getChildCount(); i2++) {
                        if (dc8Var.getChildAt(i2) instanceof pi6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new d51(az0Var, yv5Var).I(2131624097, on6.M0(2131744159, null), on6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    ic8Var.E0(null);
                    xb8Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                bn9 bn9Var = (bn9) obj2;
                zvc zvcVar = (zvc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != bn9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) zvcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    co9 W = bn9Var.W(view2);
                    if (W != null) {
                        sparseIntArray.put(W.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                f6c f6cVar2 = (f6c) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(cm.o());
                int i3 = j6c.xi;
                m7c.X(textView, i3, f6cVar2);
                ShapeDrawable Y = j6c.Y(cm.M(13.0f), j6c.p1(0.15f, j6c.u0(i3, f6cVar2)));
                i7c K = m7c.K(0.15f, i3);
                textView.setBackground(Y);
                m7c.j(textView, Y, K, null, f6cVar2);
                textView.setText(fhb.Z0(fhb.S0(l.longValue()) + " 💎", 0.75f));
                nkf.a(textView);
                textView.setOnClickListener(new g59((EditTextBoldCursor) obj2, (Long) obj, (byte) 17));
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
