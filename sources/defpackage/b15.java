package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class b15 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    public static cec i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        cec L = cec.L(b15.class);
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
        ((c15) view).e(cecVar.h, false);
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        boolean z2;
        float f;
        int i;
        c15 c15Var = (c15) view;
        Object obj = cecVar.H;
        boolean z3 = false;
        if (obj instanceof zz4) {
            zz4 zz4Var = (zz4) obj;
            hd hdVar = c15Var.K;
            TextView textView = c15Var.J;
            TextView textView2 = c15Var.I;
            TextView textView3 = c15Var.N;
            z05 z05Var = c15Var.e;
            bf0 bf0Var = c15Var.E;
            TextView textView4 = c15Var.M;
            int d = zz4Var.d();
            if (c15Var.k0 != zz4Var) {
                y3b g1 = f5b.g1(bf0Var, bf0Var.getImageReceiver(), d);
                c15Var.O = g1;
                g1.run();
                c15Var.O = null;
            }
            z05Var.d(null);
            z05Var.e(null);
            z05Var.g(null);
            textView2.setText(qf6.G(d, "Gift2Months", new Object[0]));
            textView.setText(qf6.M0(2131743867, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            bf0Var.setTranslationY(-pl.M(8.0f));
            c15Var.n.setVisibility(8);
            c15Var.G.setVisibility(8);
            if (zz4Var.c == null && zz4Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (wtb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.E(zz4Var.g(), ','));
                spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), 33);
                no2[] no2VarArr = new no2[1];
                textView3.setText(f5b.b1(false, qf6.V(null, null, 2131746744, spannableStringBuilder), 0.48f, no2VarArr));
                no2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = c15Var.F;
            layoutParams.gravity = 49;
            bf0Var.setLayoutParams(layoutParams);
            textView4.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(zz4Var.c());
            c15Var.t0 = (byte) 0;
            c15Var.L.setBackground(wtb.b0(pl.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) hdVar.getLayoutParams()).topMargin = pl.M(130.0f);
            ((FrameLayout.LayoutParams) hdVar.getLayoutParams()).gravity = 49;
            c15Var.k0 = zz4Var;
            c15Var.l0 = null;
            c15Var.b0 = zz4Var;
            c15Var.c0 = null;
            c15Var.e0 = false;
            c15Var.f0 = null;
            c15Var.g0 = false;
            c15Var.h0 = false;
            c15Var.i0 = false;
            c15Var.R = null;
            c15Var.S = null;
            c15Var.d(false, false);
            c15Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = cecVar.e;
            Object obj2 = cecVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            c15Var.h(starGift, z4, z2, cecVar.r, cecVar.s, cecVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = c15Var.i((TL_stars.SavedStarGift) obj, cecVar.r, cecVar.s);
        }
        if (cecVar.f) {
            c15Var.c(cecVar.e, z3);
        }
        c15Var.e(cecVar.h, z3);
        FrameLayout frameLayout = c15Var.d;
        float f2 = 1.0f;
        if (cecVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        d15 d15Var = c15Var.f;
        if (!cecVar.g) {
            f2 = 0.5f;
        }
        d15Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new c15(i, stbVar, context);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.r == cecVar2.r) {
            Object obj = cecVar.H;
            if (obj != null || cecVar2.H != null) {
                if (obj instanceof zz4) {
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
