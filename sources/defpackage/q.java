package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class q implements dxc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public q(Context context, z6c z6cVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = z6cVar;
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
                final z6c z6cVar = (z6c) obj3;
                Context context = (Context) obj4;
                y0 y0Var = (y0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = y0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    d76 I = d76.I(a1Var.c, z6cVar, y0Var);
                    I.Z(d7c.Z(cn.M(12.0f), d7c.u0(d7c.X5, z6cVar)));
                    I.l(2131232131, uo6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            z6c z6cVar2 = z6cVar;
                            a1 a1Var2 = a1Var;
                            switch (b2) {
                                case 0:
                                    r0 r0Var = new r0(a1Var2.getContext(), z6cVar2);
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
                                    r0Var.n1.setTitle(uo6.M0(2131754993, null));
                                    r0Var.a2.setText(uo6.M0(2131754976, null));
                                    r0Var.V0();
                                    r0Var.h2.O(false);
                                    r0Var.f2 = new g(a1Var2, (byte) 2);
                                    r0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, a1Var2.getContext());
                                    String M0 = uo6.M0(2131754995, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = uo6.M0(2131754994, null);
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(uo6.M0(2131751521, null), new n(a1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    I.b(2131232378, uo6.M0(2131754980, null), new xl7(a1Var, tL_aiComposeTone, context, z6cVar, (byte) 5), false);
                    I.m(2131232123, new hj2(a1Var, tL_aiComposeTone, (byte) 15), uo6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    I.m(2131232123, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            z6c z6cVar2 = z6cVar;
                            a1 a1Var2 = a1Var;
                            switch (b2) {
                                case 0:
                                    r0 r0Var = new r0(a1Var2.getContext(), z6cVar2);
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
                                    r0Var.n1.setTitle(uo6.M0(2131754993, null));
                                    r0Var.a2.setText(uo6.M0(2131754976, null));
                                    r0Var.V0();
                                    r0Var.h2.O(false);
                                    r0Var.f2 = new g(a1Var2, (byte) 2);
                                    r0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, a1Var2.getContext());
                                    String M0 = uo6.M0(2131754995, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = uo6.M0(2131754994, null);
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(uo6.M0(2131751521, null), new n(a1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, uo6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    I.c0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                qh7 qh7Var = ((ix8) obj4).b;
                return dx8.d(view, (String) obj2, (String) obj3, qh7Var.I0(), qh7Var);
            case 2:
                xc8 xc8Var = (xc8) obj2;
                boolean[] zArr = (boolean[]) obj3;
                nc8 nc8Var = (nc8) obj4;
                yz0 yz0Var = nc8Var.c;
                Integer num = (Integer) obj;
                tc8 tc8Var = xc8Var.v0;
                bx5 bx5Var = xc8Var.m1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    xc8Var.F0(null, new m35(xc8Var, (byte) 27));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    zif.c(2131624140, 2131746867, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new fe5(xc8Var, nc8Var, (byte) 21), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    if1 if1Var = xc8Var.Q1;
                    if (if1Var != null) {
                        if1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    nc8Var.dismiss();
                    uub uubVar = ((ytb) xc8Var).k2;
                    uubVar.g1.P.b(true);
                    uubVar.v();
                    uubVar.s(true);
                    uubVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    cja cjaVar = new cja(xc8Var.getContext(), false, null, new bi7(xc8Var, (byte) 9), new ab3());
                    cjaVar.m(new zb8(xc8Var, (byte) 3));
                    cjaVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    xc8Var.V1 = true;
                    xc8Var.U(xc8Var.c0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!yuc.h(xc8Var.l1).p()) {
                        try {
                            yz0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new b61(yz0Var, bx5Var).Q(2131624228, 36, cn.R2(uo6.M0(2131744085, null), -1, 2, new zb8(xc8Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < tc8Var.getChildCount(); i2++) {
                        if (tc8Var.getChildAt(i2) instanceof wj6) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new b61(yz0Var, bx5Var).I(2131624098, uo6.M0(2131744088, null), uo6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    xc8Var.E0(null);
                    nc8Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                un9 un9Var = (un9) obj2;
                dxc dxcVar = (dxc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != un9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) dxcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    vo9 W = un9Var.W(view2);
                    if (W != null) {
                        sparseIntArray.put(W.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                z6c z6cVar2 = (z6c) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(cn.o());
                int i3 = d7c.xi;
                f8c.X(textView, i3, z6cVar2);
                ShapeDrawable Z = d7c.Z(cn.M(13.0f), d7c.q1(0.15f, d7c.u0(i3, z6cVar2)));
                b8c K = f8c.K(0.15f, i3);
                textView.setBackground(Z);
                f8c.j(textView, Z, K, null, z6cVar2);
                textView.setText(eib.Z0(eib.S0(l.longValue()) + " 💎", 0.75f));
                slf.a(textView);
                textView.setOnClickListener(new t59((EditTextBoldCursor) obj2, (Long) obj, (byte) 17));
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
