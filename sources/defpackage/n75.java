package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class n75 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    public static zqc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        zqc M = zqc.M(n75.class);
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

    public static zqc j(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
        zqc M = zqc.M(n75.class);
        M.v = 1;
        M.A = 0;
        M.H = savedStarGift;
        M.r = true;
        M.f = z;
        M.s = z2;
        return M;
    }

    @Override
    public final void a(bn9 bn9Var, View view, zqc zqcVar) {
        ((o75) view).e(zqcVar.h, false);
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        boolean z2;
        float f;
        int i;
        o75 o75Var = (o75) view;
        Object obj = zqcVar.H;
        boolean z3 = false;
        if (obj instanceof m65) {
            m65 m65Var = (m65) obj;
            ld ldVar = o75Var.N;
            TextView textView = o75Var.M;
            TextView textView2 = o75Var.L;
            TextView textView3 = o75Var.Q;
            l75 l75Var = o75Var.e;
            xf0 xf0Var = o75Var.H;
            TextView textView4 = o75Var.P;
            int d = m65Var.d();
            if (o75Var.o0 != m65Var) {
                wfb o1 = fhb.o1(xf0Var, xf0Var.getImageReceiver(), d);
                o75Var.R = o1;
                o1.run();
                o75Var.R = null;
            }
            l75Var.e(null);
            l75Var.f(null);
            l75Var.h(null);
            textView2.setText(on6.G(d, "Gift2Months", new Object[0]));
            textView.setText(on6.M0(2131743750, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            xf0Var.setTranslationY(-cm.M(8.0f));
            o75Var.n.setVisibility(8);
            o75Var.J.setVisibility(8);
            if (m65Var.c == null && m65Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (j6c.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.E(m65Var.g(), ','));
                spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
                mq2[] mq2VarArr = new mq2[1];
                textView3.setText(fhb.j1(false, on6.V(null, null, 2131746636, spannableStringBuilder), 0.48f, mq2VarArr));
                mq2VarArr[0].K = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = o75Var.I;
            layoutParams.gravity = 49;
            xf0Var.setLayoutParams(layoutParams);
            textView4.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(m65Var.c());
            o75Var.x0 = (byte) 0;
            o75Var.O.setBackground(j6c.Y(cm.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) ldVar.getLayoutParams()).topMargin = cm.M(130.0f);
            ((FrameLayout.LayoutParams) ldVar.getLayoutParams()).gravity = 49;
            o75Var.o0 = m65Var;
            o75Var.p0 = null;
            o75Var.f0 = m65Var;
            o75Var.g0 = null;
            o75Var.i0 = false;
            o75Var.j0 = null;
            o75Var.k0 = false;
            o75Var.l0 = false;
            o75Var.m0 = false;
            o75Var.U = null;
            o75Var.V = null;
            o75Var.d(false, false);
            o75Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = zqcVar.e;
            Object obj2 = zqcVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            o75Var.h(starGift, z4, z2, zqcVar.r, zqcVar.s, zqcVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = o75Var.i((TL_stars.SavedStarGift) obj, zqcVar.r, zqcVar.s);
        }
        if (zqcVar.f) {
            o75Var.c(zqcVar.e, z3);
        }
        o75Var.e(zqcVar.h, z3);
        FrameLayout frameLayout = o75Var.d;
        float f2 = 1.0f;
        if (zqcVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        p75 p75Var = o75Var.f;
        if (!zqcVar.g) {
            f2 = 0.5f;
        }
        p75Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new o75(i, f6cVar, context);
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.r == zqcVar2.r) {
            Object obj = zqcVar.H;
            if (obj != null || zqcVar2.H != null) {
                if (obj instanceof m65) {
                    if (obj == zqcVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = zqcVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = zqcVar2.H;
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
            if (zqcVar.A == zqcVar2.A && zqcVar.e == zqcVar2.e && zqcVar.C == zqcVar2.C && TextUtils.equals(zqcVar.m, zqcVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
