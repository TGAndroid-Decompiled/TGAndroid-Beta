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
import android.widget.FrameLayout;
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
public abstract class r1c {
    public static final q1c a = new q1c();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, k0c k0cVar) {
        l(editTextBoldCursor, 34, i, k0cVar);
    }

    public static void B(View view, Drawable drawable, n1c n1cVar, k0c k0cVar) {
        view.setBackground(drawable);
        j(view, drawable, n1cVar, null, k0cVar);
    }

    public static void C(TextView textView, int i, k0c k0cVar) {
        n(textView, 3, i, -1, 0, 0.0f, k0cVar);
    }

    public static void D(TextView textView, int i, k0c k0cVar) {
        n(textView, 1, i, -1, 0, 0.0f, k0cVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, k0c k0cVar) {
        editTextBoldCursor.v(p0c.u0(i, k0cVar), p0c.u0(i2, k0cVar), p0c.u0(i3, k0cVar));
        T(editTextBoldCursor, 31, i, k0cVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, k0cVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, k0cVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, k0c k0cVar) {
        n(textView, 2, i, -1, 0, 0.0f, k0cVar);
    }

    public static void H(RecyclerView recyclerView, int i, k0c k0cVar) {
        l(recyclerView, 21, i, k0cVar);
    }

    public static void I(int i, rf5 rf5Var) {
        l(rf5Var, 20, i, null);
    }

    public static void J(bi9 bi9Var, int i, k0c k0cVar) {
        l(bi9Var, 20, i, k0cVar);
    }

    public static n1c K(float f, int i) {
        return new n1c(i, -1, f, 2);
    }

    public static q1c L(boolean z, int i, HashSet hashSet) {
        q1c q1cVar = a;
        if (q1cVar.e) {
            q1cVar = new q1c();
        }
        q1cVar.e = true;
        q1cVar.b = z;
        q1cVar.c = i;
        q1cVar.d = hashSet;
        q1cVar.a.clear();
        return q1cVar;
    }

    public static n1c M(int i) {
        return new n1c(i, -1, 0.0f, 0);
    }

    public static l1c N(View view, int i, int i2, int i3, int i4, float f, k0c k0cVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        l1c[] l1cVarArr = o(view, true).a;
        l1c l1cVar = l1cVarArr[i];
        if (l1cVar == null) {
            l1cVar = new l1c();
            l1cVarArr[i] = l1cVar;
        }
        l1c l1cVar2 = l1cVar;
        l1cVar2.c(i2, i3, i4, f, k0cVar);
        l1cVar2.g = i5;
        l1cVar2.i = porterDuffColorFilter;
        return l1cVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, k0c k0cVar) {
        radioButton.b(p0c.u0(i, k0cVar), p0c.u0(i2, k0cVar));
        l(radioButton, 23, i, k0cVar);
        l(radioButton, 24, i2, k0cVar);
    }

    public static int P(int i, int i2, int i3, float f, k0c k0cVar) {
        int u0 = p0c.u0(i, k0cVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return u0;
                        }
                        return g0c.b(u0);
                    }
                    return p0c.s(u0, p0c.u0(i2, k0cVar));
                }
                return fp2.f(f, u0, p0c.u0(i2, k0cVar));
            }
            return p0c.p1(f, u0);
        }
        return fp2.p(u0, (int) f);
    }

    public static void Q(View view, tx9 tx9Var, n1c n1cVar, n1c n1cVar2) {
        R(view, tx9Var, n1cVar, n1cVar2, null);
    }

    public static void R(View view, Drawable drawable, n1c n1cVar, n1c n1cVar2, k0c k0cVar) {
        view.setBackground(drawable);
        j(view, drawable, n1cVar, n1cVar2, k0cVar);
    }

    public static void S(View view, l1c l1cVar, int i) {
        Drawable drawable;
        byte b2 = l1cVar.l;
        boolean z = false;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    a aVar = (a) view;
                    if (b2 == 2) {
                        z = true;
                    }
                    aVar.K(i, z);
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
                    aVar2.J(i, z);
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
                        if (view instanceof bi9) {
                            ((bi9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = l1cVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != l1cVar.g) {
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

    public static l1c T(View view, int i, int i2, k0c k0cVar) {
        l1c w = w(i, view);
        w.c(i2, -1, 0, 0.0f, k0cVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(jo joVar, int i, k0c k0cVar) {
        m(joVar, i, -1, 0, 0.0f, k0cVar);
    }

    public static void V(xxa xxaVar, int i) {
        W(xxaVar, i, null);
    }

    public static void W(xxa xxaVar, int i, k0c k0cVar) {
        m(xxaVar, i, -1, 0, 0.0f, k0cVar);
    }

    public static void X(TextView textView, int i, k0c k0cVar) {
        m(textView, i, -1, 0, 0.0f, k0cVar);
    }

    public static void Y(TextView textView, n1c n1cVar, k0c k0cVar) {
        m(textView, n1cVar.a, n1cVar.b, n1cVar.c, n1cVar.d, k0cVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable W0 = p0c.W0(context, i, p0c.u0(i2, null));
        view.setBackground(W0);
        if (W0 == null) {
            return;
        }
        l1c T = T(view, 22, i2, null);
        T.j = new WeakReference(W0);
        T.g = p0c.v0(null, i2, false);
    }

    public static void a(a aVar, int i, k0c k0cVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, k0cVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1c.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, k0c k0cVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, k0cVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        q1c L = L(z, 0, null);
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

    public static void c(bf5 bf5Var, int i) {
        l(bf5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        q1c L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, k0c k0cVar) {
        l(aVar, 5, i, k0cVar);
    }

    public static n1c e(int i) {
        return new n1c(i, -1, 0.0f, 5);
    }

    public static void f(l1c l1cVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(l1cVar.a));
        int i = l1cVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static n1c g(int i, int i2) {
        return new n1c(i, -1, i2, 1);
    }

    public static void h(int i, k0c k0cVar, View view) {
        int P = P(i, -1, 0, 0.0f, k0cVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, k0cVar, P, null);
    }

    public static void i(View view, n1c n1cVar, k0c k0cVar) {
        int i = n1cVar.a;
        int i2 = n1cVar.b;
        byte b2 = n1cVar.c;
        float f = n1cVar.d;
        int P = P(i, i2, b2, f, k0cVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, k0cVar, P, null);
    }

    public static void j(View view, Drawable drawable, n1c n1cVar, n1c n1cVar2, k0c k0cVar) {
        m1c o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (n1cVar != null) {
                l1c l1cVar = new l1c();
                o.e = l1cVar;
                l1cVar.c(n1cVar.a, n1cVar.b, n1cVar.c, n1cVar.d, k0cVar);
                l1cVar.g = t(drawable);
            }
            if (n1cVar2 != null) {
                l1c l1cVar2 = new l1c();
                o.f = l1cVar2;
                l1cVar2.c(n1cVar2.a, n1cVar2.b, n1cVar2.c, n1cVar2.d, k0cVar);
                l1cVar2.g = l1cVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, k0c k0cVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, k0cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        m1c o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        l1c l1cVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            l1c l1cVar2 = (l1c) o.b.get(size);
            Drawable drawable2 = (Drawable) l1cVar2.j.get();
            if (drawable2 == drawable) {
                l1cVar = l1cVar2;
            } else if (drawable2 == null || (!l1cVar2.k && drawable2.getColorFilter() != l1cVar2.i)) {
                o.b.remove(size);
            }
        }
        if (l1cVar == null) {
            l1cVar = new l1c();
            l1cVar.j = new WeakReference(drawable);
            o.b.add(l1cVar);
        }
        l1c l1cVar3 = l1cVar;
        l1cVar3.c(i, i2, i3, f, k0cVar);
        l1cVar3.g = P;
        l1cVar3.i = porterDuffColorFilter;
        l1cVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        l1cVar3.k = z;
    }

    public static void l(View view, int i, int i2, k0c k0cVar) {
        l1c T = T(view, i, i2, k0cVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, k0c k0cVar) {
        int P = P(i, i2, i3, f, k0cVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof xxa) {
            ((xxa) view).setTextColor(P);
        } else {
            ((jo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, k0cVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, k0c k0cVar) {
        int P = P(i2, i3, i4, f, k0cVar);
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
        N(textView, i, i2, i3, i4, f, k0cVar, P, null);
    }

    public static m1c o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof m1c) {
            return (m1c) tag;
        }
        if (!z) {
            return null;
        }
        m1c m1cVar = new m1c();
        view.setTag(2131296711, m1cVar);
        return m1cVar;
    }

    public static n1c p(int i, int i2) {
        return new n1c(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        q1c L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, k0c k0cVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, k0cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, k0cVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, k0c k0cVar) {
        l(editTextBoldCursor, 30, i, k0cVar);
    }

    public static l1c w(int i, View view) {
        m1c o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((l1c) o.c.get(i2)).l == i) {
                return (l1c) o.c.get(i2);
            }
        }
        l1c l1cVar = new l1c();
        l1cVar.l = i;
        o.c.add(l1cVar);
        return l1cVar;
    }

    public static void x(View view, Drawable drawable, int i, k0c k0cVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, k0cVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, k0c k0cVar) {
        l(editTextBoldCursor, 36, i, k0cVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, k0c k0cVar) {
        l(editTextBoldCursor, 35, i, k0cVar);
    }
}
