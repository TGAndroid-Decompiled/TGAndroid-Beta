package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class v85 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    public static htc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        htc M = htc.M(v85.class);
        M.v = 1;
        M.A = i;
        M.H = starGift;
        M.e = z;
        M.I = Boolean.valueOf(z2);
        M.s = z4;
        M.r = z3;
        M.u = z5;
        return M;
    }

    public static htc j(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
        htc M = htc.M(v85.class);
        M.v = 1;
        M.A = 0;
        M.H = savedStarGift;
        M.r = true;
        M.f = z;
        M.s = z2;
        return M;
    }

    @Override
    public final void a(uo9 uo9Var, View view, htc htcVar) {
        ((w85) view).e(htcVar.h, false);
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        boolean z2;
        float f;
        int i;
        w85 w85Var = (w85) view;
        Object obj = htcVar.H;
        boolean z3 = false;
        if (obj instanceof v75) {
            v75 v75Var = (v75) obj;
            me meVar = w85Var.N;
            TextView textView = w85Var.M;
            TextView textView2 = w85Var.L;
            TextView textView3 = w85Var.Q;
            t85 t85Var = w85Var.e;
            yg0 yg0Var = w85Var.H;
            TextView textView4 = w85Var.P;
            int d = v75Var.d();
            if (w85Var.o0 != v75Var) {
                uhb o1 = djb.o1(yg0Var, yg0Var.getImageReceiver(), d);
                w85Var.R = o1;
                o1.run();
                w85Var.R = null;
            }
            t85Var.d(null);
            t85Var.e(null);
            t85Var.g(null);
            textView2.setText(xo6.G(d, "Gift2Months", new Object[0]));
            textView.setText(xo6.M0(2131743676, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            yg0Var.setTranslationY(-cn.M(8.0f));
            w85Var.n.setVisibility(8);
            w85Var.J.setVisibility(8);
            if (v75Var.c == null && v75Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (l8c.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.E(v75Var.g(), ','));
                spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
                pr2[] pr2VarArr = new pr2[1];
                textView3.setText(djb.j1(false, xo6.V(null, null, 2131746591, spannableStringBuilder), 0.48f, pr2VarArr));
                pr2VarArr[0].K = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = w85Var.I;
            layoutParams.gravity = 49;
            yg0Var.setLayoutParams(layoutParams);
            textView4.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(v75Var.c());
            w85Var.x0 = (byte) 0;
            w85Var.O.setBackground(l8c.Z(cn.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = cn.M(130.0f);
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            w85Var.o0 = v75Var;
            w85Var.p0 = null;
            w85Var.f0 = v75Var;
            w85Var.g0 = null;
            w85Var.i0 = false;
            w85Var.j0 = null;
            w85Var.k0 = false;
            w85Var.l0 = false;
            w85Var.m0 = false;
            w85Var.U = null;
            w85Var.V = null;
            w85Var.d(false, false);
            w85Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = htcVar.e;
            Object obj2 = htcVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            w85Var.h(starGift, z4, z2, htcVar.r, htcVar.s, htcVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = w85Var.i((TL_stars.SavedStarGift) obj, htcVar.r, htcVar.s);
        }
        if (htcVar.f) {
            w85Var.c(htcVar.e, z3);
        }
        w85Var.e(htcVar.h, z3);
        FrameLayout frameLayout = w85Var.d;
        float f2 = 1.0f;
        if (htcVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        x85 x85Var = w85Var.f;
        if (!htcVar.g) {
            f2 = 0.5f;
        }
        x85Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new w85(i, h8cVar, context);
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.r == htcVar2.r) {
            Object obj = htcVar.H;
            if (obj != null || htcVar2.H != null) {
                if (obj instanceof v75) {
                    if (obj == htcVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = htcVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = htcVar2.H;
                    if (obj3 instanceof TL_stars.SavedStarGift) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                        TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj3;
                        if (savedStarGift.gift.id == savedStarGift2.gift.id && savedStarGift.date == savedStarGift2.date && savedStarGift.saved_id == savedStarGift2.saved_id) {
                            return true;
                        }
                        return false;
                    }
                }
            }
            if (htcVar.A == htcVar2.A && htcVar.e == htcVar2.e && htcVar.C == htcVar2.C && TextUtils.equals(htcVar.m, htcVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
