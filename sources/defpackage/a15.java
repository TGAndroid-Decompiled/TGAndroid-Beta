package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class a15 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    public static cec i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        cec L = cec.L(a15.class);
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
    public final void a(mc9 mc9Var, View view, cec cecVar) {
        ((b15) view).e(cecVar.h, false);
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        boolean z2;
        float f;
        int i;
        b15 b15Var = (b15) view;
        Object obj = cecVar.H;
        boolean z3 = false;
        if (obj instanceof yz4) {
            yz4 yz4Var = (yz4) obj;
            gd gdVar = b15Var.K;
            TextView textView = b15Var.J;
            TextView textView2 = b15Var.I;
            TextView textView3 = b15Var.N;
            y05 y05Var = b15Var.e;
            af0 af0Var = b15Var.E;
            TextView textView4 = b15Var.M;
            int d = yz4Var.d();
            if (b15Var.k0 != yz4Var) {
                y3b g1 = f5b.g1(af0Var, af0Var.getImageReceiver(), d);
                b15Var.O = g1;
                g1.run();
                b15Var.O = null;
            }
            y05Var.d(null);
            y05Var.e(null);
            y05Var.g(null);
            textView2.setText(pf6.G(d, "Gift2Months", new Object[0]));
            textView.setText(pf6.M0(2131743869, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            af0Var.setTranslationY(-ol.M(8.0f));
            b15Var.n.setVisibility(8);
            b15Var.G.setVisibility(8);
            if (yz4Var.c == null && yz4Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (xtb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pf6.E(yz4Var.g(), ','));
                spannableStringBuilder.setSpan(new zdc(ol.o()), 0, spannableStringBuilder.length(), 33);
                mo2[] mo2VarArr = new mo2[1];
                textView3.setText(f5b.b1(false, pf6.V(null, null, 2131746744, spannableStringBuilder), 0.48f, mo2VarArr));
                mo2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = b15Var.F;
            layoutParams.gravity = 49;
            af0Var.setLayoutParams(layoutParams);
            textView4.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(yz4Var.c());
            b15Var.t0 = (byte) 0;
            b15Var.L.setBackground(xtb.b0(ol.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) gdVar.getLayoutParams()).topMargin = ol.M(130.0f);
            ((FrameLayout.LayoutParams) gdVar.getLayoutParams()).gravity = 49;
            b15Var.k0 = yz4Var;
            b15Var.l0 = null;
            b15Var.b0 = yz4Var;
            b15Var.c0 = null;
            b15Var.e0 = false;
            b15Var.f0 = null;
            b15Var.g0 = false;
            b15Var.h0 = false;
            b15Var.i0 = false;
            b15Var.R = null;
            b15Var.S = null;
            b15Var.d(false, false);
            b15Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = cecVar.e;
            Object obj2 = cecVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            b15Var.h(starGift, z4, z2, cecVar.r, cecVar.s, cecVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = b15Var.i((TL_stars.SavedStarGift) obj, cecVar.r, cecVar.s);
        }
        if (cecVar.f) {
            b15Var.c(cecVar.e, z3);
        }
        b15Var.e(cecVar.h, z3);
        FrameLayout frameLayout = b15Var.d;
        float f2 = 1.0f;
        if (cecVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        c15 c15Var = b15Var.f;
        if (!cecVar.g) {
            f2 = 0.5f;
        }
        c15Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new b15(i, stbVar, context);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.r == cecVar2.r) {
            Object obj = cecVar.H;
            if (obj != null || cecVar2.H != null) {
                if (obj instanceof yz4) {
                    if (obj == cecVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = cecVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = cecVar2.H;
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
            if (cecVar.A == cecVar2.A && cecVar.e == cecVar2.e && cecVar.C == cecVar2.C && TextUtils.equals(cecVar.m, cecVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
