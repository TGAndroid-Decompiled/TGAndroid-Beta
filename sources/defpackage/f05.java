package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class f05 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    public static cdc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        cdc K = cdc.K(f05.class);
        K.v = 1;
        K.A = i;
        K.H = starGift;
        K.e = z;
        K.I = Boolean.valueOf(z2);
        K.s = z4;
        K.r = z3;
        K.u = z5;
        return K;
    }

    @Override
    public final void a(qb9 qb9Var, View view, cdc cdcVar) {
        ((g05) view).e(cdcVar.h, false);
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        boolean z2;
        float f;
        int i;
        g05 g05Var = (g05) view;
        Object obj = cdcVar.H;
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
                b3b f1 = i4b.f1(ne0Var, ne0Var.getImageReceiver(), d);
                g05Var.O = f1;
                f1.run();
                g05Var.O = null;
            }
            d05Var.d(null);
            d05Var.e(null);
            d05Var.g(null);
            textView2.setText(ue6.G(d, "Gift2Months", new Object[0]));
            textView.setText(ue6.M0(2131743875, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            ne0Var.setTranslationY(-gl.M(8.0f));
            g05Var.n.setVisibility(8);
            g05Var.G.setVisibility(8);
            if (dz4Var.c == null && dz4Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (zsb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.E(dz4Var.g(), ','));
                spannableStringBuilder.setSpan(new zcc(gl.o()), 0, spannableStringBuilder.length(), 33);
                zn2[] zn2VarArr = new zn2[1];
                textView3.setText(i4b.a1(false, ue6.V(null, null, 2131746749, spannableStringBuilder), 0.48f, zn2VarArr));
                zn2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = g05Var.F;
            layoutParams.gravity = 49;
            ne0Var.setLayoutParams(layoutParams);
            textView4.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(dz4Var.c());
            g05Var.t0 = (byte) 0;
            g05Var.L.setBackground(zsb.b0(gl.M(13.0f), 422810068));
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
            boolean z4 = cdcVar.e;
            Object obj2 = cdcVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            g05Var.h(starGift, z4, z2, cdcVar.r, cdcVar.s, cdcVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = g05Var.i((TL_stars.SavedStarGift) obj, cdcVar.r, cdcVar.s);
        }
        if (cdcVar.f) {
            g05Var.c(cdcVar.e, z3);
        }
        g05Var.e(cdcVar.h, z3);
        FrameLayout frameLayout = g05Var.d;
        float f2 = 1.0f;
        if (cdcVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        h05 h05Var = g05Var.f;
        if (!cdcVar.g) {
            f2 = 0.5f;
        }
        h05Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new g05(i, vsbVar, context);
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.r == cdcVar2.r) {
            Object obj = cdcVar.H;
            if (obj != null || cdcVar2.H != null) {
                if (obj instanceof dz4) {
                    if (obj == cdcVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = cdcVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = cdcVar2.H;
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
            if (cdcVar.A == cdcVar2.A && cdcVar.e == cdcVar2.e && cdcVar.C == cdcVar2.C && TextUtils.equals(cdcVar.m, cdcVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
