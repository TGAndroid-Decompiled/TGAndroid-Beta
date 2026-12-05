package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class j15 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    public static rfc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        rfc L = rfc.L(j15.class);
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
    public final void a(td9 td9Var, View view, rfc rfcVar) {
        ((k15) view).e(rfcVar.h, false);
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        boolean z2;
        float f;
        int i;
        k15 k15Var = (k15) view;
        Object obj = rfcVar.H;
        boolean z3 = false;
        if (obj instanceof h05) {
            h05 h05Var = (h05) obj;
            hd hdVar = k15Var.K;
            TextView textView = k15Var.J;
            TextView textView2 = k15Var.I;
            TextView textView3 = k15Var.N;
            h15 h15Var = k15Var.e;
            bf0 bf0Var = k15Var.E;
            TextView textView4 = k15Var.M;
            int d = h05Var.d();
            if (k15Var.k0 != h05Var) {
                k5b g1 = t6b.g1(bf0Var, bf0Var.getImageReceiver(), d);
                k15Var.O = g1;
                g1.run();
                k15Var.O = null;
            }
            h15Var.d(null);
            h15Var.e(null);
            h15Var.g(null);
            textView2.setText(ag6.G(d, "Gift2Months", new Object[0]));
            textView.setText(ag6.M0(2131743824, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            bf0Var.setTranslationY(-pl.M(8.0f));
            k15Var.n.setVisibility(8);
            k15Var.G.setVisibility(8);
            if (h05Var.c == null && h05Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (lvb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.E(h05Var.g(), ','));
                spannableStringBuilder.setSpan(new ofc(pl.o()), 0, spannableStringBuilder.length(), 33);
                no2[] no2VarArr = new no2[1];
                textView3.setText(t6b.b1(false, ag6.V(null, null, 2131746704, spannableStringBuilder), 0.48f, no2VarArr));
                no2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = k15Var.F;
            layoutParams.gravity = 49;
            bf0Var.setLayoutParams(layoutParams);
            textView4.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(h05Var.c());
            k15Var.t0 = (byte) 0;
            k15Var.L.setBackground(lvb.b0(pl.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) hdVar.getLayoutParams()).topMargin = pl.M(130.0f);
            ((FrameLayout.LayoutParams) hdVar.getLayoutParams()).gravity = 49;
            k15Var.k0 = h05Var;
            k15Var.l0 = null;
            k15Var.b0 = h05Var;
            k15Var.c0 = null;
            k15Var.e0 = false;
            k15Var.f0 = null;
            k15Var.g0 = false;
            k15Var.h0 = false;
            k15Var.i0 = false;
            k15Var.R = null;
            k15Var.S = null;
            k15Var.d(false, false);
            k15Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = rfcVar.e;
            Object obj2 = rfcVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            k15Var.h(starGift, z4, z2, rfcVar.r, rfcVar.s, rfcVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = k15Var.i((TL_stars.SavedStarGift) obj, rfcVar.r, rfcVar.s);
        }
        if (rfcVar.f) {
            k15Var.c(rfcVar.e, z3);
        }
        k15Var.e(rfcVar.h, z3);
        FrameLayout frameLayout = k15Var.d;
        float f2 = 1.0f;
        if (rfcVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        l15 l15Var = k15Var.f;
        if (!rfcVar.g) {
            f2 = 0.5f;
        }
        l15Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new k15(i, hvbVar, context);
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.r == rfcVar2.r) {
            Object obj = rfcVar.H;
            if (obj != null || rfcVar2.H != null) {
                if (obj instanceof h05) {
                    if (obj == rfcVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = rfcVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = rfcVar2.H;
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
            if (rfcVar.A == rfcVar2.A && rfcVar.e == rfcVar2.e && rfcVar.C == rfcVar2.C && TextUtils.equals(rfcVar.m, rfcVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
