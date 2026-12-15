package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class g35 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    public static zhc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        zhc M = zhc.M(g35.class);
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
    public final void a(ag9 ag9Var, View view, zhc zhcVar) {
        ((h35) view).e(zhcVar.h, false);
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        boolean z2;
        float f;
        int i;
        h35 h35Var = (h35) view;
        Object obj = zhcVar.H;
        boolean z3 = false;
        if (obj instanceof f25) {
            f25 f25Var = (f25) obj;
            kd kdVar = h35Var.K;
            TextView textView = h35Var.J;
            TextView textView2 = h35Var.I;
            TextView textView3 = h35Var.N;
            e35 e35Var = h35Var.e;
            mf0 mf0Var = h35Var.E;
            TextView textView4 = h35Var.M;
            int d = f25Var.d();
            if (h35Var.l0 != f25Var) {
                w7b h1 = g9b.h1(mf0Var, mf0Var.getImageReceiver(), d);
                h35Var.O = h1;
                h1.run();
                h35Var.O = null;
            }
            e35Var.e(null);
            e35Var.f(null);
            e35Var.h(null);
            textView2.setText(fi6.G(d, "Gift2Months", new Object[0]));
            textView.setText(fi6.M0(2131743786, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            mf0Var.setTranslationY(-bm.M(8.0f));
            h35Var.n.setVisibility(8);
            h35Var.G.setVisibility(8);
            if (f25Var.c == null && f25Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (vxb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.E(f25Var.g(), ','));
                spannableStringBuilder.setSpan(new whc(bm.o()), 0, spannableStringBuilder.length(), 33);
                ip2[] ip2VarArr = new ip2[1];
                textView3.setText(g9b.c1(false, fi6.V(null, null, 2131746672, spannableStringBuilder), 0.48f, ip2VarArr));
                ip2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = h35Var.F;
            layoutParams.gravity = 49;
            mf0Var.setLayoutParams(layoutParams);
            textView4.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(f25Var.c());
            h35Var.u0 = (byte) 0;
            h35Var.L.setBackground(vxb.Y(bm.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) kdVar.getLayoutParams()).topMargin = bm.M(130.0f);
            ((FrameLayout.LayoutParams) kdVar.getLayoutParams()).gravity = 49;
            h35Var.l0 = f25Var;
            h35Var.m0 = null;
            h35Var.c0 = f25Var;
            h35Var.d0 = null;
            h35Var.f0 = false;
            h35Var.g0 = null;
            h35Var.h0 = false;
            h35Var.i0 = false;
            h35Var.j0 = false;
            h35Var.R = null;
            h35Var.S = null;
            h35Var.d(false, false);
            h35Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = zhcVar.e;
            Object obj2 = zhcVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            h35Var.h(starGift, z4, z2, zhcVar.r, zhcVar.s, zhcVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = h35Var.i((TL_stars.SavedStarGift) obj, zhcVar.r, zhcVar.s);
        }
        if (zhcVar.f) {
            h35Var.c(zhcVar.e, z3);
        }
        h35Var.e(zhcVar.h, z3);
        FrameLayout frameLayout = h35Var.d;
        float f2 = 1.0f;
        if (zhcVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        i35 i35Var = h35Var.f;
        if (!zhcVar.g) {
            f2 = 0.5f;
        }
        i35Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new h35(i, rxbVar, context);
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.r == zhcVar2.r) {
            Object obj = zhcVar.H;
            if (obj != null || zhcVar2.H != null) {
                if (obj instanceof f25) {
                    if (obj == zhcVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = zhcVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = zhcVar2.H;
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
            if (zhcVar.A == zhcVar2.A && zhcVar.e == zhcVar2.e && zhcVar.C == zhcVar2.C && TextUtils.equals(zhcVar.m, zhcVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
