package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class jz4 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    public static acc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        acc K = acc.K(jz4.class);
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
    public final void a(ra9 ra9Var, View view, acc accVar) {
        ((kz4) view).e(accVar.h, false);
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        boolean z2;
        float f;
        int i;
        kz4 kz4Var = (kz4) view;
        Object obj = accVar.H;
        boolean z3 = false;
        if (obj instanceof hy4) {
            hy4 hy4Var = (hy4) obj;
            zc zcVar = kz4Var.K;
            TextView textView = kz4Var.J;
            TextView textView2 = kz4Var.I;
            TextView textView3 = kz4Var.N;
            hz4 hz4Var = kz4Var.e;
            de0 de0Var = kz4Var.E;
            TextView textView4 = kz4Var.M;
            int d = hy4Var.d();
            if (kz4Var.k0 != hy4Var) {
                a2b f1 = h3b.f1(de0Var, de0Var.getImageReceiver(), d);
                kz4Var.O = f1;
                f1.run();
                kz4Var.O = null;
            }
            hz4Var.d(null);
            hz4Var.e(null);
            hz4Var.g(null);
            textView2.setText(xd6.G(d, "Gift2Months", new Object[0]));
            textView.setText(xd6.M0(2131743875, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            de0Var.setTranslationY(-hl.M(8.0f));
            kz4Var.n.setVisibility(8);
            kz4Var.G.setVisibility(8);
            if (hy4Var.c == null && hy4Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (xrb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.E(hy4Var.g(), ','));
                spannableStringBuilder.setSpan(new xbc(hl.o()), 0, spannableStringBuilder.length(), 33);
                gn2[] gn2VarArr = new gn2[1];
                textView3.setText(h3b.a1(false, xd6.V(null, null, 2131746749, spannableStringBuilder), 0.48f, gn2VarArr));
                gn2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = kz4Var.F;
            layoutParams.gravity = 49;
            de0Var.setLayoutParams(layoutParams);
            textView4.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(hy4Var.c());
            kz4Var.t0 = (byte) 0;
            kz4Var.L.setBackground(xrb.b0(hl.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) zcVar.getLayoutParams()).topMargin = hl.M(130.0f);
            ((FrameLayout.LayoutParams) zcVar.getLayoutParams()).gravity = 49;
            kz4Var.k0 = hy4Var;
            kz4Var.l0 = null;
            kz4Var.b0 = hy4Var;
            kz4Var.c0 = null;
            kz4Var.e0 = false;
            kz4Var.f0 = null;
            kz4Var.g0 = false;
            kz4Var.h0 = false;
            kz4Var.i0 = false;
            kz4Var.R = null;
            kz4Var.S = null;
            kz4Var.d(false, false);
            kz4Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = accVar.e;
            Object obj2 = accVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            kz4Var.h(starGift, z4, z2, accVar.r, accVar.s, accVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = kz4Var.i((TL_stars.SavedStarGift) obj, accVar.r, accVar.s);
        }
        if (accVar.f) {
            kz4Var.c(accVar.e, z3);
        }
        kz4Var.e(accVar.h, z3);
        FrameLayout frameLayout = kz4Var.d;
        float f2 = 1.0f;
        if (accVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        lz4 lz4Var = kz4Var.f;
        if (!accVar.g) {
            f2 = 0.5f;
        }
        lz4Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new kz4(i, trbVar, context);
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.r == accVar2.r) {
            Object obj = accVar.H;
            if (obj != null || accVar2.H != null) {
                if (obj instanceof hy4) {
                    if (obj == accVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = accVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = accVar2.H;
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
            if (accVar.A == accVar2.A && accVar.e == accVar2.e && accVar.C == accVar2.C && TextUtils.equals(accVar.m, accVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
