package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class f05 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    public static hdc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        hdc L = hdc.L(f05.class);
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
    public final void a(ub9 ub9Var, View view, hdc hdcVar) {
        ((g05) view).e(hdcVar.h, false);
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        boolean z2;
        float f;
        int i;
        g05 g05Var = (g05) view;
        Object obj = hdcVar.H;
        boolean z3 = false;
        if (obj instanceof dz4) {
            dz4 dz4Var = (dz4) obj;
            yc ycVar = g05Var.K;
            TextView textView = g05Var.J;
            TextView textView2 = g05Var.I;
            TextView textView3 = g05Var.N;
            d05 d05Var = g05Var.e;
            ne0 ne0Var = g05Var.E;
            TextView textView4 = g05Var.M;
            int d = dz4Var.d();
            if (g05Var.k0 != dz4Var) {
                f3b g1 = m4b.g1(ne0Var, ne0Var.getImageReceiver(), d);
                g05Var.O = g1;
                g1.run();
                g05Var.O = null;
            }
            d05Var.d(null);
            d05Var.e(null);
            d05Var.g(null);
            textView2.setText(ue6.G(d, "Gift2Months", new Object[0]));
            textView.setText(ue6.M0(2131743870, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            ne0Var.setTranslationY(-gl.M(8.0f));
            g05Var.n.setVisibility(8);
            g05Var.G.setVisibility(8);
            if (dz4Var.c == null && dz4Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (etb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.E(dz4Var.g(), ','));
                spannableStringBuilder.setSpan(new edc(gl.o()), 0, spannableStringBuilder.length(), 33);
                zn2[] zn2VarArr = new zn2[1];
                textView3.setText(m4b.b1(false, ue6.V(null, null, 2131746744, spannableStringBuilder), 0.48f, zn2VarArr));
                zn2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = g05Var.F;
            layoutParams.gravity = 49;
            ne0Var.setLayoutParams(layoutParams);
            textView4.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(dz4Var.c());
            g05Var.t0 = (byte) 0;
            g05Var.L.setBackground(etb.b0(gl.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) ycVar.getLayoutParams()).topMargin = gl.M(130.0f);
            ((FrameLayout.LayoutParams) ycVar.getLayoutParams()).gravity = 49;
            g05Var.k0 = dz4Var;
            g05Var.l0 = null;
            g05Var.b0 = dz4Var;
            g05Var.c0 = null;
            g05Var.e0 = false;
            g05Var.f0 = null;
            g05Var.g0 = false;
            g05Var.h0 = false;
            g05Var.i0 = false;
            g05Var.R = null;
            g05Var.S = null;
            g05Var.d(false, false);
            g05Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = hdcVar.e;
            Object obj2 = hdcVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            g05Var.h(starGift, z4, z2, hdcVar.r, hdcVar.s, hdcVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = g05Var.i((TL_stars.SavedStarGift) obj, hdcVar.r, hdcVar.s);
        }
        if (hdcVar.f) {
            g05Var.c(hdcVar.e, z3);
        }
        g05Var.e(hdcVar.h, z3);
        FrameLayout frameLayout = g05Var.d;
        float f2 = 1.0f;
        if (hdcVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        h05 h05Var = g05Var.f;
        if (!hdcVar.g) {
            f2 = 0.5f;
        }
        h05Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new g05(i, atbVar, context);
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.r == hdcVar2.r) {
            Object obj = hdcVar.H;
            if (obj != null || hdcVar2.H != null) {
                if (obj instanceof dz4) {
                    if (obj == hdcVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = hdcVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = hdcVar2.H;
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
            if (hdcVar.A == hdcVar2.A && hdcVar.e == hdcVar2.e && hdcVar.C == hdcVar2.C && TextUtils.equals(hdcVar.m, hdcVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
