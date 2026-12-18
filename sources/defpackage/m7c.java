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
public abstract class m7c {
    public static final l7c a = new l7c();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, f6c f6cVar) {
        l(editTextBoldCursor, 34, i, f6cVar);
    }

    public static void B(View view, Drawable drawable, i7c i7cVar, f6c f6cVar) {
        view.setBackground(drawable);
        j(view, drawable, i7cVar, null, f6cVar);
    }

    public static void C(TextView textView, int i, f6c f6cVar) {
        n(textView, 3, i, -1, 0, 0.0f, f6cVar);
    }

    public static void D(TextView textView, int i, f6c f6cVar) {
        n(textView, 1, i, -1, 0, 0.0f, f6cVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, f6c f6cVar) {
        editTextBoldCursor.v(j6c.u0(i, f6cVar), j6c.u0(i2, f6cVar), j6c.u0(i3, f6cVar));
        T(editTextBoldCursor, 31, i, f6cVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, f6cVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, f6cVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, f6c f6cVar) {
        n(textView, 2, i, -1, 0, 0.0f, f6cVar);
    }

    public static void H(RecyclerView recyclerView, int i, f6c f6cVar) {
        l(recyclerView, 21, i, f6cVar);
    }

    public static void I(int i, zj5 zj5Var) {
        l(zj5Var, 20, i, null);
    }

    public static void J(bn9 bn9Var, int i, f6c f6cVar) {
        l(bn9Var, 20, i, f6cVar);
    }

    public static i7c K(float f, int i) {
        return new i7c(i, -1, f, 2);
    }

    public static l7c L(boolean z, int i, HashSet hashSet) {
        l7c l7cVar = a;
        if (l7cVar.e) {
            l7cVar = new l7c();
        }
        l7cVar.e = true;
        l7cVar.b = z;
        l7cVar.c = i;
        l7cVar.d = hashSet;
        l7cVar.a.clear();
        return l7cVar;
    }

    public static i7c M(int i) {
        return new i7c(i, -1, 0.0f, 0);
    }

    public static g7c N(View view, int i, int i2, int i3, int i4, float f, f6c f6cVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        g7c[] g7cVarArr = o(view, true).a;
        g7c g7cVar = g7cVarArr[i];
        if (g7cVar == null) {
            g7cVar = new g7c();
            g7cVarArr[i] = g7cVar;
        }
        g7c g7cVar2 = g7cVar;
        g7cVar2.c(i2, i3, i4, f, f6cVar);
        g7cVar2.g = i5;
        g7cVar2.i = porterDuffColorFilter;
        return g7cVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, f6c f6cVar) {
        radioButton.b(j6c.u0(i, f6cVar), j6c.u0(i2, f6cVar));
        l(radioButton, 23, i, f6cVar);
        l(radioButton, 24, i2, f6cVar);
    }

    public static int P(int i, int i2, int i3, float f, f6c f6cVar) {
        int u0 = j6c.u0(i, f6cVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return u0;
                        }
                        return b6c.b(u0);
                    }
                    return j6c.s(u0, j6c.u0(i2, f6cVar));
                }
                return lq2.f(f, u0, j6c.u0(i2, f6cVar));
            }
            return j6c.p1(f, u0);
        }
        return lq2.o(u0, (int) f);
    }

    public static void Q(View view, w2a w2aVar, i7c i7cVar, i7c i7cVar2) {
        R(view, w2aVar, i7cVar, i7cVar2, null);
    }

    public static void R(View view, Drawable drawable, i7c i7cVar, i7c i7cVar2, f6c f6cVar) {
        view.setBackground(drawable);
        j(view, drawable, i7cVar, i7cVar2, f6cVar);
    }

    public static void S(View view, g7c g7cVar, int i) {
        Drawable drawable;
        byte b2 = g7cVar.l;
        boolean z = false;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    a aVar = (a) view;
                    if (b2 == 2) {
                        z = true;
                    }
                    aVar.J(i, z);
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
                    aVar2.I(i, z);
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
                        if (view instanceof bn9) {
                            ((bn9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = g7cVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != g7cVar.g) {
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

    public static g7c T(View view, int i, int i2, f6c f6cVar) {
        g7c w = w(i, view);
        w.c(i2, -1, 0, 0.0f, f6cVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(ko koVar, int i, f6c f6cVar) {
        m(koVar, i, -1, 0, 0.0f, f6cVar);
    }

    public static void V(t3b t3bVar, int i) {
        W(t3bVar, i, null);
    }

    public static void W(t3b t3bVar, int i, f6c f6cVar) {
        m(t3bVar, i, -1, 0, 0.0f, f6cVar);
    }

    public static void X(TextView textView, int i, f6c f6cVar) {
        m(textView, i, -1, 0, 0.0f, f6cVar);
    }

    public static void Y(TextView textView, i7c i7cVar, f6c f6cVar) {
        m(textView, i7cVar.a, i7cVar.b, i7cVar.c, i7cVar.d, f6cVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = j6c.V0(context, i, j6c.u0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        g7c T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = j6c.v0(null, i2, false);
    }

    public static void a(a aVar, int i, f6c f6cVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, f6cVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m7c.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, f6c f6cVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, f6cVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        l7c L = L(z, 0, null);
        try {
            List j = cm.j();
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

    public static void c(kj5 kj5Var, int i) {
        l(kj5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        l7c L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, f6c f6cVar) {
        l(aVar, 5, i, f6cVar);
    }

    public static i7c e(int i) {
        return new i7c(i, -1, 0.0f, 5);
    }

    public static void f(g7c g7cVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(g7cVar.a));
        int i = g7cVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static i7c g(int i, int i2) {
        return new i7c(i, -1, i2, 1);
    }

    public static void h(int i, f6c f6cVar, View view) {
        int P = P(i, -1, 0, 0.0f, f6cVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, f6cVar, P, null);
    }

    public static void i(View view, i7c i7cVar, f6c f6cVar) {
        int i = i7cVar.a;
        int i2 = i7cVar.b;
        byte b2 = i7cVar.c;
        float f = i7cVar.d;
        int P = P(i, i2, b2, f, f6cVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, f6cVar, P, null);
    }

    public static void j(View view, Drawable drawable, i7c i7cVar, i7c i7cVar2, f6c f6cVar) {
        h7c o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (i7cVar != null) {
                g7c g7cVar = new g7c();
                o.e = g7cVar;
                g7cVar.c(i7cVar.a, i7cVar.b, i7cVar.c, i7cVar.d, f6cVar);
                g7cVar.g = t(drawable);
            }
            if (i7cVar2 != null) {
                g7c g7cVar2 = new g7c();
                o.f = g7cVar2;
                g7cVar2.c(i7cVar2.a, i7cVar2.b, i7cVar2.c, i7cVar2.d, f6cVar);
                g7cVar2.g = g7cVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, f6c f6cVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, f6cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        h7c o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        g7c g7cVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g7c g7cVar2 = (g7c) o.b.get(size);
            Drawable drawable2 = (Drawable) g7cVar2.j.get();
            if (drawable2 == drawable) {
                g7cVar = g7cVar2;
            } else if (drawable2 == null || (!g7cVar2.k && drawable2.getColorFilter() != g7cVar2.i)) {
                o.b.remove(size);
            }
        }
        if (g7cVar == null) {
            g7cVar = new g7c();
            g7cVar.j = new WeakReference(drawable);
            o.b.add(g7cVar);
        }
        g7c g7cVar3 = g7cVar;
        g7cVar3.c(i, i2, i3, f, f6cVar);
        g7cVar3.g = P;
        g7cVar3.i = porterDuffColorFilter;
        g7cVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        g7cVar3.k = z;
    }

    public static void l(View view, int i, int i2, f6c f6cVar) {
        g7c T = T(view, i, i2, f6cVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, f6c f6cVar) {
        int P = P(i, i2, i3, f, f6cVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof t3b) {
            ((t3b) view).setTextColor(P);
        } else {
            ((ko) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, f6cVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, f6c f6cVar) {
        int P = P(i2, i3, i4, f, f6cVar);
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
        N(textView, i, i2, i3, i4, f, f6cVar, P, null);
    }

    public static h7c o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof h7c) {
            return (h7c) tag;
        }
        if (!z) {
            return null;
        }
        h7c h7cVar = new h7c();
        view.setTag(2131296711, h7cVar);
        return h7cVar;
    }

    public static i7c p(int i, int i2) {
        return new i7c(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        l7c L = L(true, 1, hashSet);
        try {
            List j = cm.j();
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

    public static void s(ImageView imageView, int i, f6c f6cVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, f6cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, f6cVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, f6c f6cVar) {
        l(editTextBoldCursor, 30, i, f6cVar);
    }

    public static g7c w(int i, View view) {
        h7c o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((g7c) o.c.get(i2)).l == i) {
                return (g7c) o.c.get(i2);
            }
        }
        g7c g7cVar = new g7c();
        g7cVar.l = i;
        o.c.add(g7cVar);
        return g7cVar;
    }

    public static void x(View view, Drawable drawable, int i, f6c f6cVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, f6cVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, f6c f6cVar) {
        l(editTextBoldCursor, 36, i, f6cVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, f6c f6cVar) {
        l(editTextBoldCursor, 35, i, f6cVar);
    }
}
