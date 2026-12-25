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
public abstract class f8c {
    public static final e8c a = new e8c();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, z6c z6cVar) {
        l(editTextBoldCursor, 34, i, z6cVar);
    }

    public static void B(View view, Drawable drawable, b8c b8cVar, z6c z6cVar) {
        view.setBackground(drawable);
        j(view, drawable, b8cVar, null, z6cVar);
    }

    public static void C(TextView textView, int i, z6c z6cVar) {
        n(textView, 3, i, -1, 0, 0.0f, z6cVar);
    }

    public static void D(TextView textView, int i, z6c z6cVar) {
        n(textView, 1, i, -1, 0, 0.0f, z6cVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, z6c z6cVar) {
        editTextBoldCursor.v(d7c.u0(i, z6cVar), d7c.u0(i2, z6cVar), d7c.u0(i3, z6cVar));
        T(editTextBoldCursor, 31, i, z6cVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, z6cVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, z6cVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, z6c z6cVar) {
        n(textView, 2, i, -1, 0, 0.0f, z6cVar);
    }

    public static void H(RecyclerView recyclerView, int i, z6c z6cVar) {
        l(recyclerView, 21, i, z6cVar);
    }

    public static void I(int i, dl5 dl5Var) {
        l(dl5Var, 20, i, null);
    }

    public static void J(un9 un9Var, int i, z6c z6cVar) {
        l(un9Var, 20, i, z6cVar);
    }

    public static b8c K(float f, int i) {
        return new b8c(i, -1, f, 2);
    }

    public static e8c L(boolean z, int i, HashSet hashSet) {
        e8c e8cVar = a;
        if (e8cVar.e) {
            e8cVar = new e8c();
        }
        e8cVar.e = true;
        e8cVar.b = z;
        e8cVar.c = i;
        e8cVar.d = hashSet;
        e8cVar.a.clear();
        return e8cVar;
    }

    public static b8c M(int i) {
        return new b8c(i, -1, 0.0f, 0);
    }

    public static z7c N(View view, int i, int i2, int i3, int i4, float f, z6c z6cVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        z7c[] z7cVarArr = o(view, true).a;
        z7c z7cVar = z7cVarArr[i];
        if (z7cVar == null) {
            z7cVar = new z7c();
            z7cVarArr[i] = z7cVar;
        }
        z7c z7cVar2 = z7cVar;
        z7cVar2.c(i2, i3, i4, f, z6cVar);
        z7cVar2.g = i5;
        z7cVar2.i = porterDuffColorFilter;
        return z7cVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, z6c z6cVar) {
        radioButton.b(d7c.u0(i, z6cVar), d7c.u0(i2, z6cVar));
        l(radioButton, 23, i, z6cVar);
        l(radioButton, 24, i2, z6cVar);
    }

    public static int P(int i, int i2, int i3, float f, z6c z6cVar) {
        int u0 = d7c.u0(i, z6cVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return u0;
                        }
                        return v6c.b(u0);
                    }
                    return d7c.s(u0, d7c.u0(i2, z6cVar));
                }
                return mr2.f(f, u0, d7c.u0(i2, z6cVar));
            }
            return d7c.q1(f, u0);
        }
        return mr2.p(u0, (int) f);
    }

    public static void Q(View view, k3a k3aVar, b8c b8cVar, b8c b8cVar2) {
        R(view, k3aVar, b8cVar, b8cVar2, null);
    }

    public static void R(View view, Drawable drawable, b8c b8cVar, b8c b8cVar2, z6c z6cVar) {
        view.setBackground(drawable);
        j(view, drawable, b8cVar, b8cVar2, z6cVar);
    }

    public static void S(View view, z7c z7cVar, int i) {
        Drawable drawable;
        byte b2 = z7cVar.l;
        boolean z = false;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    a aVar = (a) view;
                    if (b2 == 2) {
                        z = true;
                    }
                    aVar.M(i, z);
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
                    aVar2.L(i, z);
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
                        if (view instanceof un9) {
                            ((un9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = z7cVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != z7cVar.g) {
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

    public static z7c T(View view, int i, int i2, z6c z6cVar) {
        z7c w = w(i, view);
        w.c(i2, -1, 0, 0.0f, z6cVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(kp kpVar, int i, z6c z6cVar) {
        m(kpVar, i, -1, 0, 0.0f, z6cVar);
    }

    public static void V(q4b q4bVar, int i) {
        W(q4bVar, i, null);
    }

    public static void W(q4b q4bVar, int i, z6c z6cVar) {
        m(q4bVar, i, -1, 0, 0.0f, z6cVar);
    }

    public static void X(TextView textView, int i, z6c z6cVar) {
        m(textView, i, -1, 0, 0.0f, z6cVar);
    }

    public static void Y(TextView textView, b8c b8cVar, z6c z6cVar) {
        m(textView, b8cVar.a, b8cVar.b, b8cVar.c, b8cVar.d, z6cVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable X0 = d7c.X0(context, i, d7c.u0(i2, null));
        view.setBackground(X0);
        if (X0 == null) {
            return;
        }
        z7c T = T(view, 22, i2, null);
        T.j = new WeakReference(X0);
        T.g = d7c.v0(null, i2, false);
    }

    public static void a(a aVar, int i, z6c z6cVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, z6cVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f8c.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, z6c z6cVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, z6cVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        e8c L = L(z, 0, null);
        try {
            List j = cn.j();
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

    public static void c(nk5 nk5Var, int i) {
        l(nk5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        e8c L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, z6c z6cVar) {
        l(aVar, 5, i, z6cVar);
    }

    public static b8c e(int i) {
        return new b8c(i, -1, 0.0f, 5);
    }

    public static void f(z7c z7cVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(z7cVar.a));
        int i = z7cVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static b8c g(int i, int i2) {
        return new b8c(i, -1, i2, 1);
    }

    public static void h(int i, z6c z6cVar, View view) {
        int P = P(i, -1, 0, 0.0f, z6cVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, z6cVar, P, null);
    }

    public static void i(View view, b8c b8cVar, z6c z6cVar) {
        int i = b8cVar.a;
        int i2 = b8cVar.b;
        byte b2 = b8cVar.c;
        float f = b8cVar.d;
        int P = P(i, i2, b2, f, z6cVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, z6cVar, P, null);
    }

    public static void j(View view, Drawable drawable, b8c b8cVar, b8c b8cVar2, z6c z6cVar) {
        a8c o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (b8cVar != null) {
                z7c z7cVar = new z7c();
                o.e = z7cVar;
                z7cVar.c(b8cVar.a, b8cVar.b, b8cVar.c, b8cVar.d, z6cVar);
                z7cVar.g = t(drawable);
            }
            if (b8cVar2 != null) {
                z7c z7cVar2 = new z7c();
                o.f = z7cVar2;
                z7cVar2.c(b8cVar2.a, b8cVar2.b, b8cVar2.c, b8cVar2.d, z6cVar);
                z7cVar2.g = z7cVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, z6c z6cVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, z6cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        a8c o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        z7c z7cVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            z7c z7cVar2 = (z7c) o.b.get(size);
            Drawable drawable2 = (Drawable) z7cVar2.j.get();
            if (drawable2 == drawable) {
                z7cVar = z7cVar2;
            } else if (drawable2 == null || (!z7cVar2.k && drawable2.getColorFilter() != z7cVar2.i)) {
                o.b.remove(size);
            }
        }
        if (z7cVar == null) {
            z7cVar = new z7c();
            z7cVar.j = new WeakReference(drawable);
            o.b.add(z7cVar);
        }
        z7c z7cVar3 = z7cVar;
        z7cVar3.c(i, i2, i3, f, z6cVar);
        z7cVar3.g = P;
        z7cVar3.i = porterDuffColorFilter;
        z7cVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        z7cVar3.k = z;
    }

    public static void l(View view, int i, int i2, z6c z6cVar) {
        z7c T = T(view, i, i2, z6cVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, z6c z6cVar) {
        int P = P(i, i2, i3, f, z6cVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof q4b) {
            ((q4b) view).setTextColor(P);
        } else {
            ((kp) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, z6cVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, z6c z6cVar) {
        int P = P(i2, i3, i4, f, z6cVar);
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
        N(textView, i, i2, i3, i4, f, z6cVar, P, null);
    }

    public static a8c o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof a8c) {
            return (a8c) tag;
        }
        if (!z) {
            return null;
        }
        a8c a8cVar = new a8c();
        view.setTag(2131296711, a8cVar);
        return a8cVar;
    }

    public static b8c p(int i, int i2) {
        return new b8c(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        e8c L = L(true, 1, hashSet);
        try {
            List j = cn.j();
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

    public static void s(ImageView imageView, int i, z6c z6cVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, z6cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, z6cVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, z6c z6cVar) {
        l(editTextBoldCursor, 30, i, z6cVar);
    }

    public static z7c w(int i, View view) {
        a8c o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((z7c) o.c.get(i2)).l == i) {
                return (z7c) o.c.get(i2);
            }
        }
        z7c z7cVar = new z7c();
        z7cVar.l = i;
        o.c.add(z7cVar);
        return z7cVar;
    }

    public static void x(View view, Drawable drawable, int i, z6c z6cVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, z6cVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, z6c z6cVar) {
        l(editTextBoldCursor, 36, i, z6cVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, z6c z6cVar) {
        l(editTextBoldCursor, 35, i, z6cVar);
    }
}
