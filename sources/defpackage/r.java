package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r implements sfc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Context context, wqb wqbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = wqbVar;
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
                final wqb wqbVar = (wqb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    bw5 G = bw5.G(b1Var.c, wqbVar, z0Var);
                    G.X(brb.b0(hm.L(12.0f), brb.v0(brb.d6, wqbVar)));
                    G.k(2131232122, nd6.M0(2131754993, null), new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            wqb wqbVar2 = wqbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), wqbVar2);
                                    s0Var.e2 = tL_aiComposeTone2;
                                    s0Var.c2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    s0Var.b1();
                                    s0Var.V1.setText(s0Var.e2.title);
                                    s0Var.W1.setText(s0Var.e2.prompt);
                                    if (s0Var.e2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    s0Var.Y1.a(z, false);
                                    s0Var.o1.setTitle(nd6.M0(2131754993, null));
                                    s0Var.b2.setText(nd6.M0(2131754976, null));
                                    s0Var.a1();
                                    s0Var.i2.O(false);
                                    s0Var.g2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, b1Var2.getContext());
                                    String M0 = nd6.M0(2131754995, null);
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.S = M0;
                                    ieVar.U = nd6.M0(2131754994, null);
                                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                    alertDialog$Builder.j(nd6.M0(2131751531, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, tL_aiComposeTone.creator);
                    G.b(2131232369, nd6.M0(2131754980, null), new rb7(b1Var, tL_aiComposeTone, context, wqbVar, (byte) 5), false);
                    G.l(2131232114, new bg2(b1Var, tL_aiComposeTone, (byte) 15), nd6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                    G.l(2131232114, new Runnable() {
                        @Override
                        public final void run() {
                            boolean z;
                            byte b2 = r4;
                            TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                            wqb wqbVar2 = wqbVar;
                            b1 b1Var2 = b1Var;
                            switch (b2) {
                                case 0:
                                    s0 s0Var = new s0(b1Var2.getContext(), wqbVar2);
                                    s0Var.e2 = tL_aiComposeTone2;
                                    s0Var.c2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                    s0Var.b1();
                                    s0Var.V1.setText(s0Var.e2.title);
                                    s0Var.W1.setText(s0Var.e2.prompt);
                                    if (s0Var.e2.author_id != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    s0Var.Y1.a(z, false);
                                    s0Var.o1.setTitle(nd6.M0(2131754993, null));
                                    s0Var.b2.setText(nd6.M0(2131754976, null));
                                    s0Var.a1();
                                    s0Var.i2.O(false);
                                    s0Var.g2 = new h(b1Var2, (byte) 2);
                                    s0Var.show();
                                    return;
                                default:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, b1Var2.getContext());
                                    String M0 = nd6.M0(2131754995, null);
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.S = M0;
                                    ieVar.U = nd6.M0(2131754994, null);
                                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                    alertDialog$Builder.j(nd6.M0(2131751531, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                    alertDialog$Builder.c(-1);
                                    alertDialog$Builder.o();
                                    return;
                            }
                        }
                    }, nd6.M0(2131754995, null), tL_aiComposeTone.creator, true);
                    G.a0();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) obj;
                s67 s67Var = ((tj8) obj4).b;
                return oj8.d(view, (String) obj2, (String) obj3, s67Var.F0(), s67Var);
            case 2:
                mz7 mz7Var = (mz7) obj2;
                boolean[] zArr = (boolean[]) obj3;
                az7 az7Var = (az7) obj4;
                dy0 dy0Var = az7Var.c;
                Integer num = (Integer) obj;
                hz7 hz7Var = mz7Var.H0;
                om5 om5Var = mz7Var.w1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    mz7Var.K0(null, new iv4(mz7Var, (byte) 25));
                    return Boolean.TRUE;
                } else if (num.intValue() == 5) {
                    zArr[0] = false;
                    wye.c(2131624120, 2131746997, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new sa((byte) 10, new sa((byte) 9, new i45(mz7Var, az7Var, (byte) 17), true), true));
                    return Boolean.FALSE;
                } else if (num.intValue() == 6) {
                    id1 id1Var = mz7Var.a2;
                    if (id1Var != null) {
                        id1Var.a();
                    }
                    return Boolean.TRUE;
                } else if (num.intValue() == 2) {
                    az7Var.dismiss();
                    seb sebVar = ((wdb) mz7Var).u2;
                    sebVar.d1.M.b(true);
                    sebVar.v();
                    sebVar.s(true);
                    sebVar.d(true);
                    return Boolean.TRUE;
                } else if (num.intValue() == 1) {
                    zArr[0] = false;
                    k4a k4aVar = new k4a(mz7Var.getContext(), false, null, new nk7(mz7Var, (byte) 8), new f73());
                    k4aVar.n(new oy7(mz7Var, (byte) 3));
                    k4aVar.show();
                    return Boolean.TRUE;
                } else if (num.intValue() == 3) {
                    mz7Var.f2 = true;
                    mz7Var.a0(mz7Var.i0(true));
                    return Boolean.TRUE;
                } else if (num.intValue() == 4) {
                    if (!aec.h(mz7Var.v1).p()) {
                        try {
                            dy0Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                        new d41(dy0Var, om5Var).Q(2131624211, 36, hm.N2(nd6.M0(2131744257, null), -1, 2, new oy7(mz7Var, (byte) 1), null)).k(true);
                        return Boolean.FALSE;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < hz7Var.getChildCount(); i2++) {
                        if (hz7Var.getChildAt(i2) instanceof q86) {
                            i++;
                        }
                    }
                    if (i >= 3) {
                        new d41(dy0Var, om5Var).I(2131624080, nd6.M0(2131744260, null), nd6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                        return Boolean.FALSE;
                    }
                    zArr[0] = false;
                    mz7Var.J0(null);
                    az7Var.dismiss();
                    return Boolean.TRUE;
                } else {
                    return Boolean.FALSE;
                }
            case 3:
                u99 u99Var = (u99) obj2;
                sfc sfcVar = (sfc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != u99Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) sfcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    xa9 U = u99Var.U(view2);
                    if (U != null) {
                        sparseIntArray.put(U.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                wqb wqbVar2 = (wqb) obj3;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(hm.o());
                int i3 = brb.Fi;
                asb.X(textView, i3, wqbVar2);
                ShapeDrawable b0 = brb.b0(hm.L(13.0f), brb.p1(0.15f, brb.v0(i3, wqbVar2)));
                wrb K = asb.K(0.15f, i3);
                textView.setBackground(b0);
                asb.j(textView, b0, K, null, wqbVar2);
                textView.setText(h2b.R0(h2b.K0(l.longValue()) + " 💎", 0.75f));
                s1f.a(textView);
                textView.setOnClickListener(new y09((EditTextBoldCursor) obj2, (Long) obj, (byte) 13));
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
