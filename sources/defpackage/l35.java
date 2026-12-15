package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class l35 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    public static kic i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        kic M = kic.M(l35.class);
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
    public final void a(gg9 gg9Var, View view, kic kicVar) {
        ((m35) view).e(kicVar.h, false);
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        boolean z2;
        float f;
        int i;
        m35 m35Var = (m35) view;
        Object obj = kicVar.H;
        boolean z3 = false;
        if (obj instanceof k25) {
            k25 k25Var = (k25) obj;
            kd kdVar = m35Var.K;
            TextView textView = m35Var.J;
            TextView textView2 = m35Var.I;
            TextView textView3 = m35Var.N;
            j35 j35Var = m35Var.e;
            mf0 mf0Var = m35Var.E;
            TextView textView4 = m35Var.M;
            int d = k25Var.d();
            if (m35Var.l0 != k25Var) {
                c8b h1 = m9b.h1(mf0Var, mf0Var.getImageReceiver(), d);
                m35Var.O = h1;
                h1.run();
                m35Var.O = null;
            }
            j35Var.e(null);
            j35Var.f(null);
            j35Var.h(null);
            textView2.setText(ki6.G(d, "Gift2Months", new Object[0]));
            textView.setText(ki6.M0(2131743786, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            mf0Var.setTranslationY(-bm.M(8.0f));
            m35Var.n.setVisibility(8);
            m35Var.G.setVisibility(8);
            if (k25Var.c == null && k25Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (gyb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.E(k25Var.g(), ','));
                spannableStringBuilder.setSpan(new hic(bm.o()), 0, spannableStringBuilder.length(), 33);
                ip2[] ip2VarArr = new ip2[1];
                textView3.setText(m9b.c1(false, ki6.V(null, null, 2131746672, spannableStringBuilder), 0.48f, ip2VarArr));
                ip2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = m35Var.F;
            layoutParams.gravity = 49;
            mf0Var.setLayoutParams(layoutParams);
            textView4.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(k25Var.c());
            m35Var.u0 = (byte) 0;
            m35Var.L.setBackground(gyb.Y(bm.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) kdVar.getLayoutParams()).topMargin = bm.M(130.0f);
            ((FrameLayout.LayoutParams) kdVar.getLayoutParams()).gravity = 49;
            m35Var.l0 = k25Var;
            m35Var.m0 = null;
            m35Var.c0 = k25Var;
            m35Var.d0 = null;
            m35Var.f0 = false;
            m35Var.g0 = null;
            m35Var.h0 = false;
            m35Var.i0 = false;
            m35Var.j0 = false;
            m35Var.R = null;
            m35Var.S = null;
            m35Var.d(false, false);
            m35Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = kicVar.e;
            Object obj2 = kicVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            m35Var.h(starGift, z4, z2, kicVar.r, kicVar.s, kicVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = m35Var.i((TL_stars.SavedStarGift) obj, kicVar.r, kicVar.s);
        }
        if (kicVar.f) {
            m35Var.c(kicVar.e, z3);
        }
        m35Var.e(kicVar.h, z3);
        FrameLayout frameLayout = m35Var.d;
        float f2 = 1.0f;
        if (kicVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        n35 n35Var = m35Var.f;
        if (!kicVar.g) {
            f2 = 0.5f;
        }
        n35Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new m35(i, cybVar, context);
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.r == kicVar2.r) {
            Object obj = kicVar.H;
            if (obj != null || kicVar2.H != null) {
                if (obj instanceof k25) {
                    if (obj == kicVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = kicVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = kicVar2.H;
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
            if (kicVar.A == kicVar2.A && kicVar.e == kicVar2.e && kicVar.C == kicVar2.C && TextUtils.equals(kicVar.m, kicVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
