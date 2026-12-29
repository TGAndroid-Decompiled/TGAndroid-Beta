package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class p45 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    public static v6f i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        v6f M = v6f.M(p45.class);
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

    public static v6f j(voc vocVar, boolean z, boolean z2) {
        v6f M = v6f.M(p45.class);
        M.v = 1;
        M.A = 0;
        M.H = vocVar;
        M.r = true;
        M.f = z;
        M.s = z2;
        return M;
    }

    @Override
    public final void a(ch9 ch9Var, View view, v6f v6fVar) {
        ((q45) view).e(v6fVar.h, false);
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        boolean z2;
        float f;
        int i;
        q45 q45Var = (q45) view;
        Object obj = v6fVar.H;
        boolean z3 = false;
        if (obj instanceof p35) {
            p35 p35Var = (p35) obj;
            ie ieVar = q45Var.N;
            TextView textView = q45Var.M;
            TextView textView2 = q45Var.L;
            TextView textView3 = q45Var.Q;
            n45 n45Var = q45Var.e;
            cg0 cg0Var = q45Var.H;
            TextView textView4 = q45Var.P;
            int d = p35Var.d();
            if (q45Var.o0 != p35Var) {
                d8b o1 = l9b.o1(cg0Var, cg0Var.getImageReceiver(), d);
                q45Var.R = o1;
                o1.run();
                q45Var.R = null;
            }
            n45Var.d(null);
            n45Var.e(null);
            n45Var.g(null);
            textView2.setText(fj6.G(d, "Gift2Months", new Object[0]));
            textView.setText(fj6.M0(2131743645, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            cg0Var.setTranslationY(-nm.M(8.0f));
            q45Var.n.setVisibility(8);
            q45Var.J.setVisibility(8);
            if (p35Var.c != null) {
                if (yle.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.E(p35Var.g(), ','));
                spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
                to2[] to2VarArr = new to2[1];
                textView3.setText(l9b.j1(false, fj6.V(null, null, 2131746561, spannableStringBuilder), 0.48f, to2VarArr));
                to2VarArr[0].K = 0.8f;
            } else {
                textView3.setVisibility(8);
            }
            FrameLayout.LayoutParams layoutParams = q45Var.I;
            layoutParams.gravity = 49;
            cg0Var.setLayoutParams(layoutParams);
            textView4.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(p35Var.c());
            q45Var.x0 = (byte) 0;
            q45Var.O.setBackground(yle.Z(nm.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) ieVar.getLayoutParams()).topMargin = nm.M(130.0f);
            ((FrameLayout.LayoutParams) ieVar.getLayoutParams()).gravity = 49;
            q45Var.o0 = p35Var;
            q45Var.p0 = null;
            q45Var.f0 = p35Var;
            q45Var.g0 = null;
            q45Var.i0 = false;
            q45Var.j0 = null;
            q45Var.k0 = false;
            q45Var.l0 = false;
            q45Var.m0 = false;
            q45Var.U = null;
            q45Var.V = null;
            q45Var.d(false, false);
            q45Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = v6fVar.e;
            Object obj2 = v6fVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            q45Var.h(starGift, z4, z2, v6fVar.r, v6fVar.s, v6fVar.u);
        } else if (obj instanceof voc) {
            z3 = q45Var.i((voc) obj, v6fVar.r, v6fVar.s);
        }
        if (v6fVar.f) {
            q45Var.c(v6fVar.e, z3);
        }
        q45Var.e(v6fVar.h, z3);
        FrameLayout frameLayout = q45Var.d;
        float f2 = 1.0f;
        if (v6fVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        r45 r45Var = q45Var.f;
        if (!v6fVar.g) {
            f2 = 0.5f;
        }
        r45Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new q45(i, uleVar, context);
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.r == v6fVar2.r) {
            Object obj = v6fVar.H;
            if (obj != null || v6fVar2.H != null) {
                if (obj instanceof p35) {
                    if (obj == v6fVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = v6fVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof voc) {
                    Object obj3 = v6fVar2.H;
                    if (obj3 instanceof voc) {
                        voc vocVar = (voc) obj;
                        voc vocVar2 = (voc) obj3;
                        if (vocVar.gift.id == vocVar2.gift.id && vocVar.date == vocVar2.date && vocVar.saved_id == vocVar2.saved_id) {
                            return true;
                        }
                        return false;
                    }
                }
            }
            if (v6fVar.A == v6fVar2.A && v6fVar.e == v6fVar2.e && v6fVar.C == v6fVar2.C && TextUtils.equals(v6fVar.m, v6fVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
