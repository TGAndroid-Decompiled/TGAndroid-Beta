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
public abstract class n9c {
    public static final m9c a = new m9c();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, h8c h8cVar) {
        l(editTextBoldCursor, 34, i, h8cVar);
    }

    public static void B(View view, Drawable drawable, j9c j9cVar, h8c h8cVar) {
        view.setBackground(drawable);
        j(view, drawable, j9cVar, null, h8cVar);
    }

    public static void C(TextView textView, int i, h8c h8cVar) {
        n(textView, 3, i, -1, 0, 0.0f, h8cVar);
    }

    public static void D(TextView textView, int i, h8c h8cVar) {
        n(textView, 1, i, -1, 0, 0.0f, h8cVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, h8c h8cVar) {
        editTextBoldCursor.v(l8c.u0(i, h8cVar), l8c.u0(i2, h8cVar), l8c.u0(i3, h8cVar));
        T(editTextBoldCursor, 31, i, h8cVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, h8cVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, h8cVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, h8c h8cVar) {
        n(textView, 2, i, -1, 0, 0.0f, h8cVar);
    }

    public static void H(RecyclerView recyclerView, int i, h8c h8cVar) {
        l(recyclerView, 21, i, h8cVar);
    }

    public static void I(int i, hl5 hl5Var) {
        l(hl5Var, 20, i, null);
    }

    public static void J(uo9 uo9Var, int i, h8c h8cVar) {
        l(uo9Var, 20, i, h8cVar);
    }

    public static j9c K(float f, int i) {
        return new j9c(i, -1, f, 2);
    }

    public static m9c L(boolean z, int i, HashSet hashSet) {
        m9c m9cVar = a;
        if (m9cVar.e) {
            m9cVar = new m9c();
        }
        m9cVar.e = true;
        m9cVar.b = z;
        m9cVar.c = i;
        m9cVar.d = hashSet;
        m9cVar.a.clear();
        return m9cVar;
    }

    public static j9c M(int i) {
        return new j9c(i, -1, 0.0f, 0);
    }

    public static h9c N(View view, int i, int i2, int i3, int i4, float f, h8c h8cVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        h9c[] h9cVarArr = o(view, true).a;
        h9c h9cVar = h9cVarArr[i];
        if (h9cVar == null) {
            h9cVar = new h9c();
            h9cVarArr[i] = h9cVar;
        }
        h9c h9cVar2 = h9cVar;
        h9cVar2.c(i2, i3, i4, f, h8cVar);
        h9cVar2.g = i5;
        h9cVar2.i = porterDuffColorFilter;
        return h9cVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, h8c h8cVar) {
        radioButton.b(l8c.u0(i, h8cVar), l8c.u0(i2, h8cVar));
        l(radioButton, 23, i, h8cVar);
        l(radioButton, 24, i2, h8cVar);
    }

    public static int P(int i, int i2, int i3, float f, h8c h8cVar) {
        int u0 = l8c.u0(i, h8cVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return u0;
                        }
                        return d8c.b(u0);
                    }
                    return l8c.s(u0, l8c.u0(i2, h8cVar));
                }
                return or2.f(f, u0, l8c.u0(i2, h8cVar));
            }
            return l8c.q1(f, u0);
        }
        return or2.p(u0, (int) f);
    }

    public static void Q(View view, l4a l4aVar, j9c j9cVar, j9c j9cVar2) {
        R(view, l4aVar, j9cVar, j9cVar2, null);
    }

    public static void R(View view, Drawable drawable, j9c j9cVar, j9c j9cVar2, h8c h8cVar) {
        view.setBackground(drawable);
        j(view, drawable, j9cVar, j9cVar2, h8cVar);
    }

    public static void S(View view, h9c h9cVar, int i) {
        Drawable drawable;
        byte b2 = h9cVar.l;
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
                        if (view instanceof uo9) {
                            ((uo9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = h9cVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != h9cVar.g) {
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

    public static h9c T(View view, int i, int i2, h8c h8cVar) {
        h9c w = w(i, view);
        w.c(i2, -1, 0, 0.0f, h8cVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(kp kpVar, int i, h8c h8cVar) {
        m(kpVar, i, -1, 0, 0.0f, h8cVar);
    }

    public static void V(p5b p5bVar, int i) {
        W(p5bVar, i, null);
    }

    public static void W(p5b p5bVar, int i, h8c h8cVar) {
        m(p5bVar, i, -1, 0, 0.0f, h8cVar);
    }

    public static void X(TextView textView, int i, h8c h8cVar) {
        m(textView, i, -1, 0, 0.0f, h8cVar);
    }

    public static void Y(TextView textView, j9c j9cVar, h8c h8cVar) {
        m(textView, j9cVar.a, j9cVar.b, j9cVar.c, j9cVar.d, h8cVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable X0 = l8c.X0(context, i, l8c.u0(i2, null));
        view.setBackground(X0);
        if (X0 == null) {
            return;
        }
        h9c T = T(view, 22, i2, null);
        T.j = new WeakReference(X0);
        T.g = l8c.v0(null, i2, false);
    }

    public static void a(a aVar, int i, h8c h8cVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, h8cVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n9c.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, h8c h8cVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, h8cVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        m9c L = L(z, 0, null);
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

    public static void c(rk5 rk5Var, int i) {
        l(rk5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        m9c L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, h8c h8cVar) {
        l(aVar, 5, i, h8cVar);
    }

    public static j9c e(int i) {
        return new j9c(i, -1, 0.0f, 5);
    }

    public static void f(h9c h9cVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(h9cVar.a));
        int i = h9cVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static j9c g(int i, int i2) {
        return new j9c(i, -1, i2, 1);
    }

    public static void h(int i, h8c h8cVar, View view) {
        int P = P(i, -1, 0, 0.0f, h8cVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, h8cVar, P, null);
    }

    public static void i(View view, j9c j9cVar, h8c h8cVar) {
        int i = j9cVar.a;
        int i2 = j9cVar.b;
        byte b2 = j9cVar.c;
        float f = j9cVar.d;
        int P = P(i, i2, b2, f, h8cVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, h8cVar, P, null);
    }

    public static void j(View view, Drawable drawable, j9c j9cVar, j9c j9cVar2, h8c h8cVar) {
        i9c o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (j9cVar != null) {
                h9c h9cVar = new h9c();
                o.e = h9cVar;
                h9cVar.c(j9cVar.a, j9cVar.b, j9cVar.c, j9cVar.d, h8cVar);
                h9cVar.g = t(drawable);
            }
            if (j9cVar2 != null) {
                h9c h9cVar2 = new h9c();
                o.f = h9cVar2;
                h9cVar2.c(j9cVar2.a, j9cVar2.b, j9cVar2.c, j9cVar2.d, h8cVar);
                h9cVar2.g = h9cVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, h8c h8cVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, h8cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        i9c o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        h9c h9cVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h9c h9cVar2 = (h9c) o.b.get(size);
            Drawable drawable2 = (Drawable) h9cVar2.j.get();
            if (drawable2 == drawable) {
                h9cVar = h9cVar2;
            } else if (drawable2 == null || (!h9cVar2.k && drawable2.getColorFilter() != h9cVar2.i)) {
                o.b.remove(size);
            }
        }
        if (h9cVar == null) {
            h9cVar = new h9c();
            h9cVar.j = new WeakReference(drawable);
            o.b.add(h9cVar);
        }
        h9c h9cVar3 = h9cVar;
        h9cVar3.c(i, i2, i3, f, h8cVar);
        h9cVar3.g = P;
        h9cVar3.i = porterDuffColorFilter;
        h9cVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        h9cVar3.k = z;
    }

    public static void l(View view, int i, int i2, h8c h8cVar) {
        h9c T = T(view, i, i2, h8cVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, h8c h8cVar) {
        int P = P(i, i2, i3, f, h8cVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof p5b) {
            ((p5b) view).setTextColor(P);
        } else {
            ((kp) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, h8cVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, h8c h8cVar) {
        int P = P(i2, i3, i4, f, h8cVar);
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
        N(textView, i, i2, i3, i4, f, h8cVar, P, null);
    }

    public static i9c o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof i9c) {
            return (i9c) tag;
        }
        if (!z) {
            return null;
        }
        i9c i9cVar = new i9c();
        view.setTag(2131296711, i9cVar);
        return i9cVar;
    }

    public static j9c p(int i, int i2) {
        return new j9c(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        m9c L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, h8c h8cVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, h8cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, h8cVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, h8c h8cVar) {
        l(editTextBoldCursor, 30, i, h8cVar);
    }

    public static h9c w(int i, View view) {
        i9c o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((h9c) o.c.get(i2)).l == i) {
                return (h9c) o.c.get(i2);
            }
        }
        h9c h9cVar = new h9c();
        h9cVar.l = i;
        o.c.add(h9cVar);
        return h9cVar;
    }

    public static void x(View view, Drawable drawable, int i, h8c h8cVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, h8cVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, h8c h8cVar) {
        l(editTextBoldCursor, 36, i, h8cVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, h8c h8cVar) {
        l(editTextBoldCursor, 35, i, h8cVar);
    }
}
