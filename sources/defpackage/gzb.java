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
public abstract class gzb {
    public static final fzb a = new fzb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, ayb aybVar) {
        l(editTextBoldCursor, 34, i, aybVar);
    }

    public static void B(View view, Drawable drawable, czb czbVar, ayb aybVar) {
        view.setBackground(drawable);
        j(view, drawable, czbVar, null, aybVar);
    }

    public static void C(TextView textView, int i, ayb aybVar) {
        n(textView, 3, i, -1, 0, 0.0f, aybVar);
    }

    public static void D(TextView textView, int i, ayb aybVar) {
        n(textView, 1, i, -1, 0, 0.0f, aybVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, ayb aybVar) {
        editTextBoldCursor.v(eyb.u0(i, aybVar), eyb.u0(i2, aybVar), eyb.u0(i3, aybVar));
        T(editTextBoldCursor, 31, i, aybVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, aybVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, aybVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, ayb aybVar) {
        n(textView, 2, i, -1, 0, 0.0f, aybVar);
    }

    public static void H(RecyclerView recyclerView, int i, ayb aybVar) {
        l(recyclerView, 21, i, aybVar);
    }

    public static void I(int i, ef5 ef5Var) {
        l(ef5Var, 20, i, null);
    }

    public static void J(eg9 eg9Var, int i, ayb aybVar) {
        l(eg9Var, 20, i, aybVar);
    }

    public static czb K(float f, int i) {
        return new czb(i, -1, f, 2);
    }

    public static fzb L(boolean z, int i, HashSet hashSet) {
        fzb fzbVar = a;
        if (fzbVar.e) {
            fzbVar = new fzb();
        }
        fzbVar.e = true;
        fzbVar.b = z;
        fzbVar.c = i;
        fzbVar.d = hashSet;
        fzbVar.a.clear();
        return fzbVar;
    }

    public static czb M(int i) {
        return new czb(i, -1, 0.0f, 0);
    }

    public static azb N(View view, int i, int i2, int i3, int i4, float f, ayb aybVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        azb[] azbVarArr = o(view, true).a;
        azb azbVar = azbVarArr[i];
        if (azbVar == null) {
            azbVar = new azb();
            azbVarArr[i] = azbVar;
        }
        azb azbVar2 = azbVar;
        azbVar2.c(i2, i3, i4, f, aybVar);
        azbVar2.g = i5;
        azbVar2.i = porterDuffColorFilter;
        return azbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, ayb aybVar) {
        radioButton.b(eyb.u0(i, aybVar), eyb.u0(i2, aybVar));
        l(radioButton, 23, i, aybVar);
        l(radioButton, 24, i2, aybVar);
    }

    public static int P(int i, int i2, int i3, float f, ayb aybVar) {
        int u0 = eyb.u0(i, aybVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return u0;
                        }
                        return wxb.b(u0);
                    }
                    return eyb.s(u0, eyb.u0(i2, aybVar));
                }
                return hp2.f(f, u0, eyb.u0(i2, aybVar));
            }
            return eyb.p1(f, u0);
        }
        return hp2.o(u0, (int) f);
    }

    public static void Q(View view, xv9 xv9Var, czb czbVar, czb czbVar2) {
        R(view, xv9Var, czbVar, czbVar2, null);
    }

    public static void R(View view, Drawable drawable, czb czbVar, czb czbVar2, ayb aybVar) {
        view.setBackground(drawable);
        j(view, drawable, czbVar, czbVar2, aybVar);
    }

    public static void S(View view, azb azbVar, int i) {
        Drawable drawable;
        byte b2 = azbVar.l;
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
                        if (view instanceof eg9) {
                            ((eg9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = azbVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != azbVar.g) {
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

    public static azb T(View view, int i, int i2, ayb aybVar) {
        azb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, aybVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(jo joVar, int i, ayb aybVar) {
        m(joVar, i, -1, 0, 0.0f, aybVar);
    }

    public static void V(wva wvaVar, int i) {
        W(wvaVar, i, null);
    }

    public static void W(wva wvaVar, int i, ayb aybVar) {
        m(wvaVar, i, -1, 0, 0.0f, aybVar);
    }

    public static void X(TextView textView, int i, ayb aybVar) {
        m(textView, i, -1, 0, 0.0f, aybVar);
    }

    public static void Y(TextView textView, czb czbVar, ayb aybVar) {
        m(textView, czbVar.a, czbVar.b, czbVar.c, czbVar.d, aybVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = eyb.V0(context, i, eyb.u0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        azb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = eyb.v0(null, i2, false);
    }

    public static void a(a aVar, int i, ayb aybVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, aybVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gzb.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, ayb aybVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, aybVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        fzb L = L(z, 0, null);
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

    public static void c(pe5 pe5Var, int i) {
        l(pe5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        fzb L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, ayb aybVar) {
        l(aVar, 5, i, aybVar);
    }

    public static czb e(int i) {
        return new czb(i, -1, 0.0f, 5);
    }

    public static void f(azb azbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(azbVar.a));
        int i = azbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static czb g(int i, int i2) {
        return new czb(i, -1, i2, 1);
    }

    public static void h(int i, ayb aybVar, View view) {
        int P = P(i, -1, 0, 0.0f, aybVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, aybVar, P, null);
    }

    public static void i(View view, czb czbVar, ayb aybVar) {
        int i = czbVar.a;
        int i2 = czbVar.b;
        byte b2 = czbVar.c;
        float f = czbVar.d;
        int P = P(i, i2, b2, f, aybVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, aybVar, P, null);
    }

    public static void j(View view, Drawable drawable, czb czbVar, czb czbVar2, ayb aybVar) {
        bzb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (czbVar != null) {
                azb azbVar = new azb();
                o.e = azbVar;
                azbVar.c(czbVar.a, czbVar.b, czbVar.c, czbVar.d, aybVar);
                azbVar.g = t(drawable);
            }
            if (czbVar2 != null) {
                azb azbVar2 = new azb();
                o.f = azbVar2;
                azbVar2.c(czbVar2.a, czbVar2.b, czbVar2.c, czbVar2.d, aybVar);
                azbVar2.g = azbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, ayb aybVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, aybVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        bzb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        azb azbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            azb azbVar2 = (azb) o.b.get(size);
            Drawable drawable2 = (Drawable) azbVar2.j.get();
            if (drawable2 == drawable) {
                azbVar = azbVar2;
            } else if (drawable2 == null || (!azbVar2.k && drawable2.getColorFilter() != azbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (azbVar == null) {
            azbVar = new azb();
            azbVar.j = new WeakReference(drawable);
            o.b.add(azbVar);
        }
        azb azbVar3 = azbVar;
        azbVar3.c(i, i2, i3, f, aybVar);
        azbVar3.g = P;
        azbVar3.i = porterDuffColorFilter;
        azbVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        azbVar3.k = z;
    }

    public static void l(View view, int i, int i2, ayb aybVar) {
        azb T = T(view, i, i2, aybVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, ayb aybVar) {
        int P = P(i, i2, i3, f, aybVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof wva) {
            ((wva) view).setTextColor(P);
        } else {
            ((jo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, aybVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, ayb aybVar) {
        int P = P(i2, i3, i4, f, aybVar);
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
        N(textView, i, i2, i3, i4, f, aybVar, P, null);
    }

    public static bzb o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof bzb) {
            return (bzb) tag;
        }
        if (!z) {
            return null;
        }
        bzb bzbVar = new bzb();
        view.setTag(2131296711, bzbVar);
        return bzbVar;
    }

    public static czb p(int i, int i2) {
        return new czb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        fzb L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, ayb aybVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, aybVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, aybVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, ayb aybVar) {
        l(editTextBoldCursor, 30, i, aybVar);
    }

    public static azb w(int i, View view) {
        bzb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((azb) o.c.get(i2)).l == i) {
                return (azb) o.c.get(i2);
            }
        }
        azb azbVar = new azb();
        azbVar.l = i;
        o.c.add(azbVar);
        return azbVar;
    }

    public static void x(View view, Drawable drawable, int i, ayb aybVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, aybVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, ayb aybVar) {
        l(editTextBoldCursor, 36, i, aybVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, ayb aybVar) {
        l(editTextBoldCursor, 35, i, aybVar);
    }
}
