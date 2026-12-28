package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class q implements e8f {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public q(Context context, wie wieVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = wieVar;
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
                final wie wieVar = (wie) obj3;
                Context context = (Context) obj4;
                y0 y0Var = (y0) obj;
                lpb lpbVar = y0Var.e;
                if (lpbVar instanceof npb) {
                    final npb npbVar = (npb) lpbVar;
                    g16 I = g16.I(a1Var.c, wieVar, y0Var);
                    I.Z(aje.Z(nm.M(12.0f), aje.u0(aje.X5, wieVar)));
                    I.l(2131232131, ki6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            npb npbVar2 = npbVar;
                            wie wieVar2 = wieVar;
                            a1 a1Var2 = a1Var;
                            switch (b2) {
                                case 0:
                                    r0 r0Var = new r0(a1Var2.getContext(), wieVar2);
                                    r0Var.d2 = npbVar2;
                                    r0Var.b2 = Long.valueOf(npbVar2.emoji_id);
                                    r0Var.W0();
                                    r0Var.U1.setText(r0Var.d2.title);
                                    r0Var.V1.setText(r0Var.d2.prompt);
                                    if (r0Var.d2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    r0Var.X1.a(z, false);
                                    r0Var.n1.setTitle(ki6.M0(2131754993, null));
                                    r0Var.a2.setText(ki6.M0(2131754976, null));
                                    r0Var.V0();
                                    r0Var.h2.O(false);
                                    r0Var.f2 = new g(a1Var2, (byte) 2);
                                    r0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, a1Var2.getContext());
                                    String M0 = ki6.M0(2131754995, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    zeVar.X = ki6.M0(2131754994, null);
                                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(ki6.M0(2131751521, null), new n(a1Var2, npbVar2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, npbVar.creator);
                    I.b(2131232378, ki6.M0(2131754980, null), new cf7(a1Var, npbVar, context, wieVar, (byte) 5), false);
                    I.m(2131232123, new og2(a1Var, npbVar, (byte) 15), ki6.M0(2131754982, null), !npbVar.creator, true);
                    I.m(2131232123, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            npb npbVar2 = npbVar;
                            wie wieVar2 = wieVar;
                            a1 a1Var2 = a1Var;
                            switch (b2) {
                                case 0:
                                    r0 r0Var = new r0(a1Var2.getContext(), wieVar2);
                                    r0Var.d2 = npbVar2;
                                    r0Var.b2 = Long.valueOf(npbVar2.emoji_id);
                                    r0Var.W0();
                                    r0Var.U1.setText(r0Var.d2.title);
                                    r0Var.V1.setText(r0Var.d2.prompt);
                                    if (r0Var.d2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    r0Var.X1.a(z, false);
                                    r0Var.n1.setTitle(ki6.M0(2131754993, null));
                                    r0Var.a2.setText(ki6.M0(2131754976, null));
                                    r0Var.V0();
                                    r0Var.h2.O(false);
                                    r0Var.f2 = new g(a1Var2, (byte) 2);
                                    r0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, a1Var2.getContext());
                                    String M0 = ki6.M0(2131754995, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    zeVar.X = ki6.M0(2131754994, null);
                                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(ki6.M0(2131751521, null), new n(a1Var2, npbVar2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, ki6.M0(2131754995, null), npbVar.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                xa7 xa7Var = ((tp8) obj4).b;
                return op8.d(view, (String) obj2, (String) obj3, xa7Var.I0(), xa7Var);
            case 2:
                y58 y58Var = (y58) obj2;
                boolean[] zArr = (boolean[]) obj3;
                o58 o58Var = (o58) obj4;
                uy0 uy0Var = o58Var.c;
                Integer num = (Integer) obj;
                u58 u58Var = y58Var.v0;
                hr5 hr5Var = y58Var.m1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    y58Var.F0(null, new iz4(y58Var, (byte) 27));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    nuh.c(2131624140, 2131746867, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ta(new ta(new aa5(y58Var, o58Var, (byte) 21), true, (byte) 10), true, (byte) 11));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    vd1 vd1Var = y58Var.Q1;
                    if (vd1Var != null) {
                        vd1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    o58Var.dismiss();
                    xjb xjbVar = ((bjb) y58Var).k2;
                    xjbVar.g1.P.b(true);
                    xjbVar.v();
                    xjbVar.s(true);
                    xjbVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    z9a z9aVar = new z9a(y58Var.getContext(), false, null, new gb7(y58Var, (byte) 9), new x73());
                    z9aVar.m(new a58(y58Var, (byte) 3));
                    z9aVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    y58Var.V1 = true;
                    y58Var.U(y58Var.c0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!b6f.h(y58Var.l1).p()) {
                        try {
                            uy0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new u41(uy0Var, hr5Var).Q(2131624228, 36, nm.S2(ki6.M0(2131744085, null), -1, 2, new a58(y58Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < u58Var.getChildCount(); i2++) {
                        if (u58Var.getChildAt(i2) instanceof nd6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new u41(uy0Var, hr5Var).I(2131624098, ki6.M0(2131744088, null), ki6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    y58Var.E0(null);
                    o58Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                kf9 kf9Var = (kf9) obj2;
                e8f e8fVar = (e8f) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != kf9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) e8fVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    kg9 W = kf9Var.W(view2);
                    if (W != null) {
                        sparseIntArray.put(W.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                wie wieVar2 = (wie) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(nm.o());
                int i3 = aje.xi;
                cke.X(textView, i3, wieVar2);
                ShapeDrawable Z = aje.Z(nm.M(13.0f), aje.q1(0.15f, aje.u0(i3, wieVar2)));
                yje K = cke.K(0.15f, i3);
                textView.setBackground(Z);
                cke.j(textView, Z, K, null, wieVar2);
                textView.setText(s7b.Z0(s7b.S0(l.longValue()) + " 💎", 0.75f));
                cxh.a(textView);
                textView.setOnClickListener(new zx8((EditTextBoldCursor) obj2, (Long) obj, (byte) 17));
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
