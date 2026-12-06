package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class p15 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    public static yfc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        yfc L = yfc.L(p15.class);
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
    public final void a(ce9 ce9Var, View view, yfc yfcVar) {
        ((q15) view).e(yfcVar.h, false);
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        boolean z2;
        float f;
        int i;
        q15 q15Var = (q15) view;
        Object obj = yfcVar.H;
        boolean z3 = false;
        if (obj instanceof n05) {
            n05 n05Var = (n05) obj;
            ld ldVar = q15Var.K;
            TextView textView = q15Var.J;
            TextView textView2 = q15Var.I;
            TextView textView3 = q15Var.N;
            n15 n15Var = q15Var.e;
            gf0 gf0Var = q15Var.E;
            TextView textView4 = q15Var.M;
            int d = n05Var.d();
            if (q15Var.l0 != n05Var) {
                t5b g1 = c7b.g1(gf0Var, gf0Var.getImageReceiver(), d);
                q15Var.O = g1;
                g1.run();
                q15Var.O = null;
            }
            n15Var.e(null);
            n15Var.f(null);
            n15Var.h(null);
            textView2.setText(fg6.G(d, "Gift2Months", new Object[0]));
            textView.setText(fg6.M0(2131743825, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            gf0Var.setTranslationY(-ul.M(8.0f));
            q15Var.n.setVisibility(8);
            q15Var.G.setVisibility(8);
            if (n05Var.c == null && n05Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (svb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.E(n05Var.g(), ','));
                spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
                ro2[] ro2VarArr = new ro2[1];
                textView3.setText(c7b.b1(false, fg6.V(null, null, 2131746705, spannableStringBuilder), 0.48f, ro2VarArr));
                ro2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = q15Var.F;
            layoutParams.gravity = 49;
            gf0Var.setLayoutParams(layoutParams);
            textView4.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(n05Var.c());
            q15Var.u0 = (byte) 0;
            q15Var.L.setBackground(svb.b0(ul.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) ldVar.getLayoutParams()).topMargin = ul.M(130.0f);
            ((FrameLayout.LayoutParams) ldVar.getLayoutParams()).gravity = 49;
            q15Var.l0 = n05Var;
            q15Var.m0 = null;
            q15Var.c0 = n05Var;
            q15Var.d0 = null;
            q15Var.f0 = false;
            q15Var.g0 = null;
            q15Var.h0 = false;
            q15Var.i0 = false;
            q15Var.j0 = false;
            q15Var.R = null;
            q15Var.S = null;
            q15Var.d(false, false);
            q15Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = yfcVar.e;
            Object obj2 = yfcVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            q15Var.h(starGift, z4, z2, yfcVar.r, yfcVar.s, yfcVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = q15Var.i((TL_stars.SavedStarGift) obj, yfcVar.r, yfcVar.s);
        }
        if (yfcVar.f) {
            q15Var.c(yfcVar.e, z3);
        }
        q15Var.e(yfcVar.h, z3);
        FrameLayout frameLayout = q15Var.d;
        float f2 = 1.0f;
        if (yfcVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        r15 r15Var = q15Var.f;
        if (!yfcVar.g) {
            f2 = 0.5f;
        }
        r15Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new q15(i, nvbVar, context);
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.r == yfcVar2.r) {
            Object obj = yfcVar.H;
            if (obj != null || yfcVar2.H != null) {
                if (obj instanceof n05) {
                    if (obj == yfcVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = yfcVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = yfcVar2.H;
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
            if (yfcVar.A == yfcVar2.A && yfcVar.e == yfcVar2.e && yfcVar.C == yfcVar2.C && TextUtils.equals(yfcVar.m, yfcVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
