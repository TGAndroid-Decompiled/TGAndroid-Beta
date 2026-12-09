package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class t25 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    public static sgc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        sgc L = sgc.L(t25.class);
        L.v = 1;
        L.A = i;
        L.H = starGift;
        L.e = z;
        L.I = Boolean.valueOf(z2);
        L.s = z4;
        L.r = z3;
        L.u = z5;
        return L;
    }

    @Override
    public final void a(hf9 hf9Var, View view, sgc sgcVar) {
        ((u25) view).e(sgcVar.h, false);
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        boolean z2;
        float f;
        int i;
        u25 u25Var = (u25) view;
        Object obj = sgcVar.H;
        boolean z3 = false;
        if (obj instanceof r15) {
            r15 r15Var = (r15) obj;
            kd kdVar = u25Var.K;
            TextView textView = u25Var.J;
            TextView textView2 = u25Var.I;
            TextView textView3 = u25Var.N;
            r25 r25Var = u25Var.e;
            lf0 lf0Var = u25Var.E;
            TextView textView4 = u25Var.M;
            int d = r15Var.d();
            if (u25Var.l0 != r15Var) {
                o6b g1 = y7b.g1(lf0Var, lf0Var.getImageReceiver(), d);
                u25Var.O = g1;
                g1.run();
                u25Var.O = null;
            }
            r25Var.e(null);
            r25Var.f(null);
            r25Var.h(null);
            textView2.setText(kh6.G(d, "Gift2Months", new Object[0]));
            textView.setText(kh6.M0(2131743816, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            lf0Var.setTranslationY(-bm.M(8.0f));
            u25Var.n.setVisibility(8);
            u25Var.G.setVisibility(8);
            if (r15Var.c == null && r15Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (nwb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.E(r15Var.g(), ','));
                spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
                wo2[] wo2VarArr = new wo2[1];
                textView3.setText(y7b.b1(false, kh6.V(null, null, 2131746696, spannableStringBuilder), 0.48f, wo2VarArr));
                wo2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = u25Var.F;
            layoutParams.gravity = 49;
            lf0Var.setLayoutParams(layoutParams);
            textView4.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(r15Var.c());
            u25Var.u0 = (byte) 0;
            u25Var.L.setBackground(nwb.b0(bm.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) kdVar.getLayoutParams()).topMargin = bm.M(130.0f);
            ((FrameLayout.LayoutParams) kdVar.getLayoutParams()).gravity = 49;
            u25Var.l0 = r15Var;
            u25Var.m0 = null;
            u25Var.c0 = r15Var;
            u25Var.d0 = null;
            u25Var.f0 = false;
            u25Var.g0 = null;
            u25Var.h0 = false;
            u25Var.i0 = false;
            u25Var.j0 = false;
            u25Var.R = null;
            u25Var.S = null;
            u25Var.d(false, false);
            u25Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = sgcVar.e;
            Object obj2 = sgcVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            u25Var.h(starGift, z4, z2, sgcVar.r, sgcVar.s, sgcVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = u25Var.i((TL_stars.SavedStarGift) obj, sgcVar.r, sgcVar.s);
        }
        if (sgcVar.f) {
            u25Var.c(sgcVar.e, z3);
        }
        u25Var.e(sgcVar.h, z3);
        FrameLayout frameLayout = u25Var.d;
        float f2 = 1.0f;
        if (sgcVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        v25 v25Var = u25Var.f;
        if (!sgcVar.g) {
            f2 = 0.5f;
        }
        v25Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new u25(i, iwbVar, context);
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.r == sgcVar2.r) {
            Object obj = sgcVar.H;
            if (obj != null || sgcVar2.H != null) {
                if (obj instanceof r15) {
                    if (obj == sgcVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = sgcVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = sgcVar2.H;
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
            if (sgcVar.A == sgcVar2.A && sgcVar.e == sgcVar2.e && sgcVar.C == sgcVar2.C && TextUtils.equals(sgcVar.m, sgcVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
