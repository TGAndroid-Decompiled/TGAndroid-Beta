package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class g05 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    public static fdc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        fdc L = fdc.L(g05.class);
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
    public final void a(tb9 tb9Var, View view, fdc fdcVar) {
        ((h05) view).e(fdcVar.h, false);
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        boolean z2;
        float f;
        int i;
        h05 h05Var = (h05) view;
        Object obj = fdcVar.H;
        boolean z3 = false;
        if (obj instanceof ez4) {
            ez4 ez4Var = (ez4) obj;
            yc ycVar = h05Var.K;
            TextView textView = h05Var.J;
            TextView textView2 = h05Var.I;
            TextView textView3 = h05Var.N;
            e05 e05Var = h05Var.e;
            ne0 ne0Var = h05Var.E;
            TextView textView4 = h05Var.M;
            int d = ez4Var.d();
            if (h05Var.k0 != ez4Var) {
                e3b f1 = l4b.f1(ne0Var, ne0Var.getImageReceiver(), d);
                h05Var.O = f1;
                f1.run();
                h05Var.O = null;
            }
            e05Var.d(null);
            e05Var.e(null);
            e05Var.g(null);
            textView2.setText(ve6.G(d, "Gift2Months", new Object[0]));
            textView.setText(ve6.M0(2131743875, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            ne0Var.setTranslationY(-gl.M(8.0f));
            h05Var.n.setVisibility(8);
            h05Var.G.setVisibility(8);
            if (ez4Var.c == null && ez4Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (ctb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.E(ez4Var.g(), ','));
                spannableStringBuilder.setSpan(new cdc(gl.o()), 0, spannableStringBuilder.length(), 33);
                zn2[] zn2VarArr = new zn2[1];
                textView3.setText(l4b.a1(false, ve6.V(null, null, 2131746749, spannableStringBuilder), 0.48f, zn2VarArr));
                zn2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = h05Var.F;
            layoutParams.gravity = 49;
            ne0Var.setLayoutParams(layoutParams);
            textView4.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(ez4Var.c());
            h05Var.t0 = (byte) 0;
            h05Var.L.setBackground(ctb.b0(gl.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) ycVar.getLayoutParams()).topMargin = gl.M(130.0f);
            ((FrameLayout.LayoutParams) ycVar.getLayoutParams()).gravity = 49;
            h05Var.k0 = ez4Var;
            h05Var.l0 = null;
            h05Var.b0 = ez4Var;
            h05Var.c0 = null;
            h05Var.e0 = false;
            h05Var.f0 = null;
            h05Var.g0 = false;
            h05Var.h0 = false;
            h05Var.i0 = false;
            h05Var.R = null;
            h05Var.S = null;
            h05Var.d(false, false);
            h05Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = fdcVar.e;
            Object obj2 = fdcVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            h05Var.h(starGift, z4, z2, fdcVar.r, fdcVar.s, fdcVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = h05Var.i((TL_stars.SavedStarGift) obj, fdcVar.r, fdcVar.s);
        }
        if (fdcVar.f) {
            h05Var.c(fdcVar.e, z3);
        }
        h05Var.e(fdcVar.h, z3);
        FrameLayout frameLayout = h05Var.d;
        float f2 = 1.0f;
        if (fdcVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        i05 i05Var = h05Var.f;
        if (!fdcVar.g) {
            f2 = 0.5f;
        }
        i05Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new h05(i, ysbVar, context);
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.r == fdcVar2.r) {
            Object obj = fdcVar.H;
            if (obj != null || fdcVar2.H != null) {
                if (obj instanceof ez4) {
                    if (obj == fdcVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = fdcVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = fdcVar2.H;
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
            if (fdcVar.A == fdcVar2.A && fdcVar.e == fdcVar2.e && fdcVar.C == fdcVar2.C && TextUtils.equals(fdcVar.m, fdcVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
