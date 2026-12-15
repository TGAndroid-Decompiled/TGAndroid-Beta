package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class i35 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    public static gic i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        gic M = gic.M(i35.class);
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

    @Override
    public final void a(dg9 dg9Var, View view, gic gicVar) {
        ((j35) view).e(gicVar.h, false);
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        boolean z2;
        float f;
        int i;
        j35 j35Var = (j35) view;
        Object obj = gicVar.H;
        boolean z3 = false;
        if (obj instanceof h25) {
            h25 h25Var = (h25) obj;
            kd kdVar = j35Var.K;
            TextView textView = j35Var.J;
            TextView textView2 = j35Var.I;
            TextView textView3 = j35Var.N;
            g35 g35Var = j35Var.e;
            mf0 mf0Var = j35Var.E;
            TextView textView4 = j35Var.M;
            int d = h25Var.d();
            if (j35Var.l0 != h25Var) {
                z7b h1 = j9b.h1(mf0Var, mf0Var.getImageReceiver(), d);
                j35Var.O = h1;
                h1.run();
                j35Var.O = null;
            }
            g35Var.e(null);
            g35Var.f(null);
            g35Var.h(null);
            textView2.setText(hi6.G(d, "Gift2Months", new Object[0]));
            textView.setText(hi6.M0(2131743786, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            mf0Var.setTranslationY(-bm.M(8.0f));
            j35Var.n.setVisibility(8);
            j35Var.G.setVisibility(8);
            if (h25Var.c == null && h25Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (cyb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.E(h25Var.g(), ','));
                spannableStringBuilder.setSpan(new dic(bm.o()), 0, spannableStringBuilder.length(), 33);
                ip2[] ip2VarArr = new ip2[1];
                textView3.setText(j9b.c1(false, hi6.V(null, null, 2131746672, spannableStringBuilder), 0.48f, ip2VarArr));
                ip2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = j35Var.F;
            layoutParams.gravity = 49;
            mf0Var.setLayoutParams(layoutParams);
            textView4.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(h25Var.c());
            j35Var.u0 = (byte) 0;
            j35Var.L.setBackground(cyb.Y(bm.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) kdVar.getLayoutParams()).topMargin = bm.M(130.0f);
            ((FrameLayout.LayoutParams) kdVar.getLayoutParams()).gravity = 49;
            j35Var.l0 = h25Var;
            j35Var.m0 = null;
            j35Var.c0 = h25Var;
            j35Var.d0 = null;
            j35Var.f0 = false;
            j35Var.g0 = null;
            j35Var.h0 = false;
            j35Var.i0 = false;
            j35Var.j0 = false;
            j35Var.R = null;
            j35Var.S = null;
            j35Var.d(false, false);
            j35Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = gicVar.e;
            Object obj2 = gicVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            j35Var.h(starGift, z4, z2, gicVar.r, gicVar.s, gicVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = j35Var.i((TL_stars.SavedStarGift) obj, gicVar.r, gicVar.s);
        }
        if (gicVar.f) {
            j35Var.c(gicVar.e, z3);
        }
        j35Var.e(gicVar.h, z3);
        FrameLayout frameLayout = j35Var.d;
        float f2 = 1.0f;
        if (gicVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        k35 k35Var = j35Var.f;
        if (!gicVar.g) {
            f2 = 0.5f;
        }
        k35Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new j35(i, yxbVar, context);
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.r == gicVar2.r) {
            Object obj = gicVar.H;
            if (obj != null || gicVar2.H != null) {
                if (obj instanceof h25) {
                    if (obj == gicVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = gicVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = gicVar2.H;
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
            if (gicVar.A == gicVar2.A && gicVar.e == gicVar2.e && gicVar.C == gicVar2.C && TextUtils.equals(gicVar.m, gicVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
