package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class t25 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    public static ggc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ggc L = ggc.L(t25.class);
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
    public final void a(ye9 ye9Var, View view, ggc ggcVar) {
        ((u25) view).e(ggcVar.h, false);
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        boolean z2;
        float f;
        int i;
        u25 u25Var = (u25) view;
        Object obj = ggcVar.H;
        boolean z3 = false;
        if (obj instanceof r15) {
            r15 r15Var = (r15) obj;
            jd jdVar = u25Var.K;
            TextView textView = u25Var.J;
            TextView textView2 = u25Var.I;
            TextView textView3 = u25Var.N;
            r25 r25Var = u25Var.e;
            lf0 lf0Var = u25Var.E;
            TextView textView4 = u25Var.M;
            int d = r15Var.d();
            if (u25Var.l0 != r15Var) {
                k6b h1 = t7b.h1(lf0Var, lf0Var.getImageReceiver(), d);
                u25Var.O = h1;
                h1.run();
                u25Var.O = null;
            }
            r25Var.e(null);
            r25Var.f(null);
            r25Var.h(null);
            textView2.setText(jh6.G(d, "Gift2Months", new Object[0]));
            textView.setText(jh6.M0(2131743802, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            lf0Var.setTranslationY(-am.M(8.0f));
            u25Var.n.setVisibility(8);
            u25Var.G.setVisibility(8);
            if (r15Var.c == null && r15Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (jwb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.E(r15Var.g(), ','));
                spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
                wo2[] wo2VarArr = new wo2[1];
                textView3.setText(t7b.c1(false, jh6.V(null, null, 2131746688, spannableStringBuilder), 0.48f, wo2VarArr));
                wo2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = u25Var.F;
            layoutParams.gravity = 49;
            lf0Var.setLayoutParams(layoutParams);
            textView4.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(r15Var.c());
            u25Var.u0 = (byte) 0;
            u25Var.L.setBackground(jwb.b0(am.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) jdVar.getLayoutParams()).topMargin = am.M(130.0f);
            ((FrameLayout.LayoutParams) jdVar.getLayoutParams()).gravity = 49;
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
            boolean z4 = ggcVar.e;
            Object obj2 = ggcVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            u25Var.h(starGift, z4, z2, ggcVar.r, ggcVar.s, ggcVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = u25Var.i((TL_stars.SavedStarGift) obj, ggcVar.r, ggcVar.s);
        }
        if (ggcVar.f) {
            u25Var.c(ggcVar.e, z3);
        }
        u25Var.e(ggcVar.h, z3);
        FrameLayout frameLayout = u25Var.d;
        float f2 = 1.0f;
        if (ggcVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        v25 v25Var = u25Var.f;
        if (!ggcVar.g) {
            f2 = 0.5f;
        }
        v25Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new u25(i, ewbVar, context);
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.r == ggcVar2.r) {
            Object obj = ggcVar.H;
            if (obj != null || ggcVar2.H != null) {
                if (obj instanceof r15) {
                    if (obj == ggcVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = ggcVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = ggcVar2.H;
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
            if (ggcVar.A == ggcVar2.A && ggcVar.e == ggcVar2.e && ggcVar.C == ggcVar2.C && TextUtils.equals(ggcVar.m, ggcVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
