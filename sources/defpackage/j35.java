package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class j35 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    public static iic i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        iic M = iic.M(j35.class);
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
    public final void a(eg9 eg9Var, View view, iic iicVar) {
        ((k35) view).e(iicVar.h, false);
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        boolean z2;
        float f;
        int i;
        k35 k35Var = (k35) view;
        Object obj = iicVar.H;
        boolean z3 = false;
        if (obj instanceof i25) {
            i25 i25Var = (i25) obj;
            kd kdVar = k35Var.K;
            TextView textView = k35Var.J;
            TextView textView2 = k35Var.I;
            TextView textView3 = k35Var.N;
            h35 h35Var = k35Var.e;
            mf0 mf0Var = k35Var.E;
            TextView textView4 = k35Var.M;
            int d = i25Var.d();
            if (k35Var.l0 != i25Var) {
                a8b h1 = k9b.h1(mf0Var, mf0Var.getImageReceiver(), d);
                k35Var.O = h1;
                h1.run();
                k35Var.O = null;
            }
            h35Var.e(null);
            h35Var.f(null);
            h35Var.h(null);
            textView2.setText(ii6.G(d, "Gift2Months", new Object[0]));
            textView.setText(ii6.M0(2131743786, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            mf0Var.setTranslationY(-bm.M(8.0f));
            k35Var.n.setVisibility(8);
            k35Var.G.setVisibility(8);
            if (i25Var.c == null && i25Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (eyb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.E(i25Var.g(), ','));
                spannableStringBuilder.setSpan(new fic(bm.o()), 0, spannableStringBuilder.length(), 33);
                ip2[] ip2VarArr = new ip2[1];
                textView3.setText(k9b.c1(false, ii6.V(null, null, 2131746672, spannableStringBuilder), 0.48f, ip2VarArr));
                ip2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = k35Var.F;
            layoutParams.gravity = 49;
            mf0Var.setLayoutParams(layoutParams);
            textView4.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(i25Var.c());
            k35Var.u0 = (byte) 0;
            k35Var.L.setBackground(eyb.Y(bm.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) kdVar.getLayoutParams()).topMargin = bm.M(130.0f);
            ((FrameLayout.LayoutParams) kdVar.getLayoutParams()).gravity = 49;
            k35Var.l0 = i25Var;
            k35Var.m0 = null;
            k35Var.c0 = i25Var;
            k35Var.d0 = null;
            k35Var.f0 = false;
            k35Var.g0 = null;
            k35Var.h0 = false;
            k35Var.i0 = false;
            k35Var.j0 = false;
            k35Var.R = null;
            k35Var.S = null;
            k35Var.d(false, false);
            k35Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = iicVar.e;
            Object obj2 = iicVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            k35Var.h(starGift, z4, z2, iicVar.r, iicVar.s, iicVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = k35Var.i((TL_stars.SavedStarGift) obj, iicVar.r, iicVar.s);
        }
        if (iicVar.f) {
            k35Var.c(iicVar.e, z3);
        }
        k35Var.e(iicVar.h, z3);
        FrameLayout frameLayout = k35Var.d;
        float f2 = 1.0f;
        if (iicVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        l35 l35Var = k35Var.f;
        if (!iicVar.g) {
            f2 = 0.5f;
        }
        l35Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new k35(i, aybVar, context);
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.r == iicVar2.r) {
            Object obj = iicVar.H;
            if (obj != null || iicVar2.H != null) {
                if (obj instanceof i25) {
                    if (obj == iicVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = iicVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = iicVar2.H;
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
            if (iicVar.A == iicVar2.A && iicVar.e == iicVar2.e && iicVar.C == iicVar2.C && TextUtils.equals(iicVar.m, iicVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
