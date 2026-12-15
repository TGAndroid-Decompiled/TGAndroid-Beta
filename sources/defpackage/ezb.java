package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
public abstract class ezb {
    public static final dzb a = new dzb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, yxb yxbVar) {
        l(editTextBoldCursor, 34, i, yxbVar);
    }

    public static void B(View view, Drawable drawable, azb azbVar, yxb yxbVar) {
        view.setBackground(drawable);
        j(view, drawable, azbVar, null, yxbVar);
    }

    public static void C(TextView textView, int i, yxb yxbVar) {
        n(textView, 3, i, -1, 0, 0.0f, yxbVar);
    }

    public static void D(TextView textView, int i, yxb yxbVar) {
        n(textView, 1, i, -1, 0, 0.0f, yxbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, yxb yxbVar) {
        editTextBoldCursor.v(cyb.u0(i, yxbVar), cyb.u0(i2, yxbVar), cyb.u0(i3, yxbVar));
        T(editTextBoldCursor, 31, i, yxbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, yxbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, yxbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, yxb yxbVar) {
        n(textView, 2, i, -1, 0, 0.0f, yxbVar);
    }

    public static void H(RecyclerView recyclerView, int i, yxb yxbVar) {
        l(recyclerView, 21, i, yxbVar);
    }

    public static void I(int i, df5 df5Var) {
        l(df5Var, 20, i, null);
    }

    public static void J(dg9 dg9Var, int i, yxb yxbVar) {
        l(dg9Var, 20, i, yxbVar);
    }

    public static azb K(float f, int i) {
        return new azb(i, -1, f, 2);
    }

    public static dzb L(boolean z, int i, HashSet hashSet) {
        dzb dzbVar = a;
        if (dzbVar.e) {
            dzbVar = new dzb();
        }
        dzbVar.e = true;
        dzbVar.b = z;
        dzbVar.c = i;
        dzbVar.d = hashSet;
        dzbVar.a.clear();
        return dzbVar;
    }

    public static azb M(int i) {
        return new azb(i, -1, 0.0f, 0);
    }

    public static yyb N(View view, int i, int i2, int i3, int i4, float f, yxb yxbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        yyb[] yybVarArr = o(view, true).a;
        yyb yybVar = yybVarArr[i];
        if (yybVar == null) {
            yybVar = new yyb();
            yybVarArr[i] = yybVar;
        }
        yyb yybVar2 = yybVar;
        yybVar2.c(i2, i3, i4, f, yxbVar);
        yybVar2.g = i5;
        yybVar2.i = porterDuffColorFilter;
        return yybVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, yxb yxbVar) {
        radioButton.b(cyb.u0(i, yxbVar), cyb.u0(i2, yxbVar));
        l(radioButton, 23, i, yxbVar);
        l(radioButton, 24, i2, yxbVar);
    }

    public static int P(int i, int i2, int i3, float f, yxb yxbVar) {
        int u0 = cyb.u0(i, yxbVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return u0;
                        }
                        return uxb.b(u0);
                    }
                    return cyb.s(u0, cyb.u0(i2, yxbVar));
                }
                return hp2.f(f, u0, cyb.u0(i2, yxbVar));
            }
            return cyb.p1(f, u0);
        }
        return hp2.o(u0, (int) f);
    }

    public static void Q(View view, wv9 wv9Var, azb azbVar, azb azbVar2) {
        R(view, wv9Var, azbVar, azbVar2, null);
    }

    public static void R(View view, Drawable drawable, azb azbVar, azb azbVar2, yxb yxbVar) {
        view.setBackground(drawable);
        j(view, drawable, azbVar, azbVar2, yxbVar);
    }

    public static void S(View view, yyb yybVar, int i) {
        Drawable drawable;
        byte b2 = yybVar.l;
        boolean z = false;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    a aVar = (a) view;
                    if (b2 == 2) {
                        z = true;
                    }
                    aVar.L(i, z);
                    return;
                }
                return;
            case 3:
            case 4:
                if (view instanceof a) {
                    a aVar2 = (a) view;
                    if (b2 == 4) {
                        z = true;
                    }
                    aVar2.K(i, z);
                    return;
                }
                return;
            case 5:
                if (view instanceof a) {
                    ((a) view).setTitleColor(i);
                    return;
                }
                return;
            case 6:
                if (view instanceof a) {
                    ((a) view).setSubtitleColor(i);
                    return;
                }
                return;
            default:
                switch (b2) {
                    case 20:
                        if (view instanceof dg9) {
                            ((dg9) view).setSelectorDrawableColor(i);
                            return;
                        }
                        return;
                    case 21:
                        if (view instanceof RecyclerView) {
                            ((RecyclerView) view).setGlowColor(i);
                            return;
                        }
                        return;
                    case 22:
                        WeakReference weakReference = yybVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != yybVar.g) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                            view.invalidate();
                            return;
                        }
                        return;
                    case 23:
                        if (view instanceof RadioButton) {
                            ((RadioButton) view).setBackgroundColor(i);
                            return;
                        }
                        return;
                    case 24:
                        if (view instanceof RadioButton) {
                            ((RadioButton) view).setCheckedColor(i);
                            return;
                        }
                        return;
                    default:
                        if (view instanceof EditTextBoldCursor) {
                            EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                            switch (b2) {
                                case 30:
                                    editTextBoldCursor.setCursorColor(i);
                                    return;
                                case 31:
                                    editTextBoldCursor.setLineColor(i);
                                    return;
                                case 32:
                                    editTextBoldCursor.setActiveLineColor(i);
                                    return;
                                case 33:
                                    editTextBoldCursor.setErrorLineColor(i);
                                    return;
                                case 34:
                                    editTextBoldCursor.setHintColor(i);
                                    return;
                                case 35:
                                    editTextBoldCursor.setHeaderHintColor(i);
                                    return;
                                case 36:
                                    editTextBoldCursor.setHandlesColor(i);
                                    return;
                                default:
                                    return;
                            }
                        }
                        return;
                }
        }
    }

    public static yyb T(View view, int i, int i2, yxb yxbVar) {
        yyb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, yxbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(jo joVar, int i, yxb yxbVar) {
        m(joVar, i, -1, 0, 0.0f, yxbVar);
    }

    public static void V(vva vvaVar, int i) {
        W(vvaVar, i, null);
    }

    public static void W(vva vvaVar, int i, yxb yxbVar) {
        m(vvaVar, i, -1, 0, 0.0f, yxbVar);
    }

    public static void X(TextView textView, int i, yxb yxbVar) {
        m(textView, i, -1, 0, 0.0f, yxbVar);
    }

    public static void Y(TextView textView, azb azbVar, yxb yxbVar) {
        m(textView, azbVar.a, azbVar.b, azbVar.c, azbVar.d, yxbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = cyb.V0(context, i, cyb.u0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        yyb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = cyb.v0(null, i2, false);
    }

    public static void a(a aVar, int i, yxb yxbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, yxbVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ezb.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, yxb yxbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, yxbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        dzb L = L(z, 0, null);
        try {
            List j = bm.j();
            if (j == null) {
                j = new ArrayList();
            }
            for (int i = 0; i < j.size(); i++) {
                L.b((View) j.get(i));
            }
            L.b(actionBarLayout);
        } finally {
            L.a();
        }
    }

    public static void c(oe5 oe5Var, int i) {
        l(oe5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        dzb L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, yxb yxbVar) {
        l(aVar, 5, i, yxbVar);
    }

    public static azb e(int i) {
        return new azb(i, -1, 0.0f, 5);
    }

    public static void f(yyb yybVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(yybVar.a));
        int i = yybVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static azb g(int i, int i2) {
        return new azb(i, -1, i2, 1);
    }

    public static void h(int i, yxb yxbVar, View view) {
        int P = P(i, -1, 0, 0.0f, yxbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, yxbVar, P, null);
    }

    public static void i(View view, azb azbVar, yxb yxbVar) {
        int i = azbVar.a;
        int i2 = azbVar.b;
        byte b2 = azbVar.c;
        float f = azbVar.d;
        int P = P(i, i2, b2, f, yxbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, yxbVar, P, null);
    }

    public static void j(View view, Drawable drawable, azb azbVar, azb azbVar2, yxb yxbVar) {
        zyb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (azbVar != null) {
                yyb yybVar = new yyb();
                o.e = yybVar;
                yybVar.c(azbVar.a, azbVar.b, azbVar.c, azbVar.d, yxbVar);
                yybVar.g = t(drawable);
            }
            if (azbVar2 != null) {
                yyb yybVar2 = new yyb();
                o.f = yybVar2;
                yybVar2.c(azbVar2.a, azbVar2.b, azbVar2.c, azbVar2.d, yxbVar);
                yybVar2.g = yybVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, yxb yxbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, yxbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        zyb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        yyb yybVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yyb yybVar2 = (yyb) o.b.get(size);
            Drawable drawable2 = (Drawable) yybVar2.j.get();
            if (drawable2 == drawable) {
                yybVar = yybVar2;
            } else if (drawable2 == null || (!yybVar2.k && drawable2.getColorFilter() != yybVar2.i)) {
                o.b.remove(size);
            }
        }
        if (yybVar == null) {
            yybVar = new yyb();
            yybVar.j = new WeakReference(drawable);
            o.b.add(yybVar);
        }
        yyb yybVar3 = yybVar;
        yybVar3.c(i, i2, i3, f, yxbVar);
        yybVar3.g = P;
        yybVar3.i = porterDuffColorFilter;
        yybVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        yybVar3.k = z;
    }

    public static void l(View view, int i, int i2, yxb yxbVar) {
        yyb T = T(view, i, i2, yxbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, yxb yxbVar) {
        int P = P(i, i2, i3, f, yxbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof vva) {
            ((vva) view).setTextColor(P);
        } else {
            ((jo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, yxbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, yxb yxbVar) {
        int P = P(i2, i3, i4, f, yxbVar);
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    textView.setHighlightColor(P);
                }
            } else {
                textView.setLinkTextColor(P);
            }
        } else {
            textView.setHintTextColor(P);
        }
        N(textView, i, i2, i3, i4, f, yxbVar, P, null);
    }

    public static zyb o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof zyb) {
            return (zyb) tag;
        }
        if (!z) {
            return null;
        }
        zyb zybVar = new zyb();
        view.setTag(2131296711, zybVar);
        return zybVar;
    }

    public static azb p(int i, int i2) {
        return new azb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        dzb L = L(true, 1, hashSet);
        try {
            List j = bm.j();
            if (j == null) {
                j = new ArrayList();
            }
            for (int i = 0; i < j.size(); i++) {
                L.b((View) j.get(i));
            }
            return hashSet;
        } finally {
            L.a();
        }
    }

    public static void s(ImageView imageView, int i, yxb yxbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, yxbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, yxbVar, P, porterDuffColorFilter).h = mode;
    }

    public static int t(Drawable drawable) {
        if (drawable instanceof InsetDrawable) {
            drawable = ((InsetDrawable) drawable).getDrawable();
        }
        if (drawable instanceof RippleDrawable) {
            RippleDrawable rippleDrawable = (RippleDrawable) drawable;
            if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334) {
                drawable = rippleDrawable.getDrawable(0);
            } else {
                drawable = null;
            }
        }
        if (drawable instanceof ShapeDrawable) {
            return ((ShapeDrawable) drawable).getPaint().getColor();
        }
        if (!(drawable instanceof ColorDrawable)) {
            return 0;
        }
        return ((ColorDrawable) drawable).getColor();
    }

    public static void u(EditTextBoldCursor editTextBoldCursor, int i) {
        v(editTextBoldCursor, i, null);
    }

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, yxb yxbVar) {
        l(editTextBoldCursor, 30, i, yxbVar);
    }

    public static yyb w(int i, View view) {
        zyb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((yyb) o.c.get(i2)).l == i) {
                return (yyb) o.c.get(i2);
            }
        }
        yyb yybVar = new yyb();
        yybVar.l = i;
        o.c.add(yybVar);
        return yybVar;
    }

    public static void x(View view, Drawable drawable, int i, yxb yxbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, yxbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, yxb yxbVar) {
        l(editTextBoldCursor, 36, i, yxbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, yxb yxbVar) {
        l(editTextBoldCursor, 35, i, yxbVar);
    }
}
