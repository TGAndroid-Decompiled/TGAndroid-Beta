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
public abstract class bwe {
    public static final awe a = new awe();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, wue wueVar) {
        l(editTextBoldCursor, 34, i, wueVar);
    }

    public static void B(View view, Drawable drawable, xve xveVar, wue wueVar) {
        view.setBackground(drawable);
        j(view, drawable, xveVar, null, wueVar);
    }

    public static void C(TextView textView, int i, wue wueVar) {
        n(textView, 3, i, -1, 0, 0.0f, wueVar);
    }

    public static void D(TextView textView, int i, wue wueVar) {
        n(textView, 1, i, -1, 0, 0.0f, wueVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, wue wueVar) {
        editTextBoldCursor.v(ave.u0(i, wueVar), ave.u0(i2, wueVar), ave.u0(i3, wueVar));
        T(editTextBoldCursor, 31, i, wueVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, wueVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, wueVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, wue wueVar) {
        n(textView, 2, i, -1, 0, 0.0f, wueVar);
    }

    public static void H(RecyclerView recyclerView, int i, wue wueVar) {
        l(recyclerView, 21, i, wueVar);
    }

    public static void I(int i, mx mxVar) {
        l(mxVar, 20, i, null);
    }

    public static void J(rb9 rb9Var, int i, wue wueVar) {
        l(rb9Var, 20, i, wueVar);
    }

    public static xve K(float f, int i) {
        return new xve(i, -1, f, 2);
    }

    public static awe L(boolean z, int i, HashSet hashSet) {
        awe aweVar = a;
        if (aweVar.e) {
            aweVar = new awe();
        }
        aweVar.e = true;
        aweVar.b = z;
        aweVar.c = i;
        aweVar.d = hashSet;
        aweVar.a.clear();
        return aweVar;
    }

    public static xve M(int i) {
        return new xve(i, -1, 0.0f, 0);
    }

    public static vve N(View view, int i, int i2, int i3, int i4, float f, wue wueVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        vve[] vveVarArr = o(view, true).a;
        vve vveVar = vveVarArr[i];
        if (vveVar == null) {
            vveVar = new vve();
            vveVarArr[i] = vveVar;
        }
        vve vveVar2 = vveVar;
        vveVar2.c(i2, i3, i4, f, wueVar);
        vveVar2.g = i5;
        vveVar2.i = porterDuffColorFilter;
        return vveVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, wue wueVar) {
        radioButton.b(ave.u0(i, wueVar), ave.u0(i2, wueVar));
        l(radioButton, 23, i, wueVar);
        l(radioButton, 24, i2, wueVar);
    }

    public static int P(int i, int i2, int i3, float f, wue wueVar) {
        int u0 = ave.u0(i, wueVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return u0;
                        }
                        return sue.b(u0);
                    }
                    return ave.s(u0, ave.u0(i2, wueVar));
                }
                return en2.f(f, u0, ave.u0(i2, wueVar));
            }
            return ave.q1(f, u0);
        }
        return en2.p(u0, (int) f);
    }

    public static void Q(View view, rq9 rq9Var, xve xveVar, xve xveVar2) {
        R(view, rq9Var, xveVar, xveVar2, null);
    }

    public static void R(View view, Drawable drawable, xve xveVar, xve xveVar2, wue wueVar) {
        view.setBackground(drawable);
        j(view, drawable, xveVar, xveVar2, wueVar);
    }

    public static void S(View view, vve vveVar, int i) {
        Drawable drawable;
        byte b2 = vveVar.l;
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
                        if (view instanceof rb9) {
                            ((rb9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = vveVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != vveVar.g) {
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

    public static vve T(View view, int i, int i2, wue wueVar) {
        vve w = w(i, view);
        w.c(i2, -1, 0, 0.0f, wueVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(xo xoVar, int i, wue wueVar) {
        m(xoVar, i, -1, 0, 0.0f, wueVar);
    }

    public static void V(kpa kpaVar, int i) {
        W(kpaVar, i, null);
    }

    public static void W(kpa kpaVar, int i, wue wueVar) {
        m(kpaVar, i, -1, 0, 0.0f, wueVar);
    }

    public static void X(TextView textView, int i, wue wueVar) {
        m(textView, i, -1, 0, 0.0f, wueVar);
    }

    public static void Y(TextView textView, xve xveVar, wue wueVar) {
        m(textView, xveVar.a, xveVar.b, xveVar.c, xveVar.d, wueVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable X0 = ave.X0(context, i, ave.u0(i2, null));
        view.setBackground(X0);
        if (X0 == null) {
            return;
        }
        vve T = T(view, 22, i2, null);
        T.j = new WeakReference(X0);
        T.g = ave.v0(null, i2, false);
    }

    public static void a(a aVar, int i, wue wueVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, wueVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bwe.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, wue wueVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, wueVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        awe L = L(z, 0, null);
        try {
            List j = pm.j();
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

    public static void c(pz0 pz0Var, int i) {
        l(pz0Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        awe L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, wue wueVar) {
        l(aVar, 5, i, wueVar);
    }

    public static xve e(int i) {
        return new xve(i, -1, 0.0f, 5);
    }

    public static void f(vve vveVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(vveVar.a));
        int i = vveVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static xve g(int i, int i2) {
        return new xve(i, -1, i2, 1);
    }

    public static void h(int i, wue wueVar, View view) {
        int P = P(i, -1, 0, 0.0f, wueVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, wueVar, P, null);
    }

    public static void i(View view, xve xveVar, wue wueVar) {
        int i = xveVar.a;
        int i2 = xveVar.b;
        byte b2 = xveVar.c;
        float f = xveVar.d;
        int P = P(i, i2, b2, f, wueVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, wueVar, P, null);
    }

    public static void j(View view, Drawable drawable, xve xveVar, xve xveVar2, wue wueVar) {
        wve o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (xveVar != null) {
                vve vveVar = new vve();
                o.e = vveVar;
                vveVar.c(xveVar.a, xveVar.b, xveVar.c, xveVar.d, wueVar);
                vveVar.g = t(drawable);
            }
            if (xveVar2 != null) {
                vve vveVar2 = new vve();
                o.f = vveVar2;
                vveVar2.c(xveVar2.a, xveVar2.b, xveVar2.c, xveVar2.d, wueVar);
                vveVar2.g = vveVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, wue wueVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, wueVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        wve o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        vve vveVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            vve vveVar2 = (vve) o.b.get(size);
            Drawable drawable2 = (Drawable) vveVar2.j.get();
            if (drawable2 == drawable) {
                vveVar = vveVar2;
            } else if (drawable2 == null || (!vveVar2.k && drawable2.getColorFilter() != vveVar2.i)) {
                o.b.remove(size);
            }
        }
        if (vveVar == null) {
            vveVar = new vve();
            vveVar.j = new WeakReference(drawable);
            o.b.add(vveVar);
        }
        vve vveVar3 = vveVar;
        vveVar3.c(i, i2, i3, f, wueVar);
        vveVar3.g = P;
        vveVar3.i = porterDuffColorFilter;
        vveVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        vveVar3.k = z;
    }

    public static void l(View view, int i, int i2, wue wueVar) {
        vve T = T(view, i, i2, wueVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, wue wueVar) {
        int P = P(i, i2, i3, f, wueVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof kpa) {
            ((kpa) view).setTextColor(P);
        } else {
            ((xo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, wueVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, wue wueVar) {
        int P = P(i2, i3, i4, f, wueVar);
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
        N(textView, i, i2, i3, i4, f, wueVar, P, null);
    }

    public static wve o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof wve) {
            return (wve) tag;
        }
        if (!z) {
            return null;
        }
        wve wveVar = new wve();
        view.setTag(2131296711, wveVar);
        return wveVar;
    }

    public static xve p(int i, int i2) {
        return new xve(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        awe L = L(true, 1, hashSet);
        try {
            List j = pm.j();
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

    public static void s(ImageView imageView, int i, wue wueVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, wueVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, wueVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, wue wueVar) {
        l(editTextBoldCursor, 30, i, wueVar);
    }

    public static vve w(int i, View view) {
        wve o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((vve) o.c.get(i2)).l == i) {
                return (vve) o.c.get(i2);
            }
        }
        vve vveVar = new vve();
        vveVar.l = i;
        o.c.add(vveVar);
        return vveVar;
    }

    public static void x(View view, Drawable drawable, int i, wue wueVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, wueVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, wue wueVar) {
        l(editTextBoldCursor, 36, i, wueVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, wue wueVar) {
        l(editTextBoldCursor, 35, i, wueVar);
    }
}
