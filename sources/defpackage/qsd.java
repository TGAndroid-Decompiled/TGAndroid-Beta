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
public abstract class qsd {
    public static final psd a = new psd();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, krd krdVar) {
        l(editTextBoldCursor, 34, i, krdVar);
    }

    public static void B(View view, Drawable drawable, msd msdVar, krd krdVar) {
        view.setBackground(drawable);
        j(view, drawable, msdVar, null, krdVar);
    }

    public static void C(TextView textView, int i, krd krdVar) {
        n(textView, 3, i, -1, 0, 0.0f, krdVar);
    }

    public static void D(TextView textView, int i, krd krdVar) {
        n(textView, 1, i, -1, 0, 0.0f, krdVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, krd krdVar) {
        editTextBoldCursor.v(ord.u0(i, krdVar), ord.u0(i2, krdVar), ord.u0(i3, krdVar));
        T(editTextBoldCursor, 31, i, krdVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, krdVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, krdVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, krd krdVar) {
        n(textView, 2, i, -1, 0, 0.0f, krdVar);
    }

    public static void H(RecyclerView recyclerView, int i, krd krdVar) {
        l(recyclerView, 21, i, krdVar);
    }

    public static void I(int i, yk5 yk5Var) {
        l(yk5Var, 20, i, null);
    }

    public static void J(oo9 oo9Var, int i, krd krdVar) {
        l(oo9Var, 20, i, krdVar);
    }

    public static msd K(float f, int i) {
        return new msd(i, -1, f, 2);
    }

    public static psd L(boolean z, int i, HashSet hashSet) {
        psd psdVar = a;
        if (psdVar.e) {
            psdVar = new psd();
        }
        psdVar.e = true;
        psdVar.b = z;
        psdVar.c = i;
        psdVar.d = hashSet;
        psdVar.a.clear();
        return psdVar;
    }

    public static msd M(int i) {
        return new msd(i, -1, 0.0f, 0);
    }

    public static ksd N(View view, int i, int i2, int i3, int i4, float f, krd krdVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        ksd[] ksdVarArr = o(view, true).a;
        ksd ksdVar = ksdVarArr[i];
        if (ksdVar == null) {
            ksdVar = new ksd();
            ksdVarArr[i] = ksdVar;
        }
        ksd ksdVar2 = ksdVar;
        ksdVar2.c(i2, i3, i4, f, krdVar);
        ksdVar2.g = i5;
        ksdVar2.i = porterDuffColorFilter;
        return ksdVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, krd krdVar) {
        radioButton.b(ord.u0(i, krdVar), ord.u0(i2, krdVar));
        l(radioButton, 23, i, krdVar);
        l(radioButton, 24, i2, krdVar);
    }

    public static int P(int i, int i2, int i3, float f, krd krdVar) {
        int u0 = ord.u0(i, krdVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return u0;
                        }
                        return grd.b(u0);
                    }
                    return ord.s(u0, ord.u0(i2, krdVar));
                }
                return gr2.f(f, u0, ord.u0(i2, krdVar));
            }
            return ord.q1(f, u0);
        }
        return gr2.p(u0, (int) f);
    }

    public static void Q(View view, e4a e4aVar, msd msdVar, msd msdVar2) {
        R(view, e4aVar, msdVar, msdVar2, null);
    }

    public static void R(View view, Drawable drawable, msd msdVar, msd msdVar2, krd krdVar) {
        view.setBackground(drawable);
        j(view, drawable, msdVar, msdVar2, krdVar);
    }

    public static void S(View view, ksd ksdVar, int i) {
        Drawable drawable;
        byte b2 = ksdVar.l;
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
                        if (view instanceof oo9) {
                            ((oo9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = ksdVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != ksdVar.g) {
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

    public static ksd T(View view, int i, int i2, krd krdVar) {
        ksd w = w(i, view);
        w.c(i2, -1, 0, 0.0f, krdVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(ip ipVar, int i, krd krdVar) {
        m(ipVar, i, -1, 0, 0.0f, krdVar);
    }

    public static void V(i5b i5bVar, int i) {
        W(i5bVar, i, null);
    }

    public static void W(i5b i5bVar, int i, krd krdVar) {
        m(i5bVar, i, -1, 0, 0.0f, krdVar);
    }

    public static void X(TextView textView, int i, krd krdVar) {
        m(textView, i, -1, 0, 0.0f, krdVar);
    }

    public static void Y(TextView textView, msd msdVar, krd krdVar) {
        m(textView, msdVar.a, msdVar.b, msdVar.c, msdVar.d, krdVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable X0 = ord.X0(context, i, ord.u0(i2, null));
        view.setBackground(X0);
        if (X0 == null) {
            return;
        }
        ksd T = T(view, 22, i2, null);
        T.j = new WeakReference(X0);
        T.g = ord.v0(null, i2, false);
    }

    public static void a(a aVar, int i, krd krdVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, krdVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsd.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, krd krdVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, krdVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        psd L = L(z, 0, null);
        try {
            List j = an.j();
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

    public static void c(ik5 ik5Var, int i) {
        l(ik5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        psd L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, krd krdVar) {
        l(aVar, 5, i, krdVar);
    }

    public static msd e(int i) {
        return new msd(i, -1, 0.0f, 5);
    }

    public static void f(ksd ksdVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(ksdVar.a));
        int i = ksdVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static msd g(int i, int i2) {
        return new msd(i, -1, i2, 1);
    }

    public static void h(int i, krd krdVar, View view) {
        int P = P(i, -1, 0, 0.0f, krdVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, krdVar, P, null);
    }

    public static void i(View view, msd msdVar, krd krdVar) {
        int i = msdVar.a;
        int i2 = msdVar.b;
        byte b2 = msdVar.c;
        float f = msdVar.d;
        int P = P(i, i2, b2, f, krdVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, krdVar, P, null);
    }

    public static void j(View view, Drawable drawable, msd msdVar, msd msdVar2, krd krdVar) {
        lsd o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (msdVar != null) {
                ksd ksdVar = new ksd();
                o.e = ksdVar;
                ksdVar.c(msdVar.a, msdVar.b, msdVar.c, msdVar.d, krdVar);
                ksdVar.g = t(drawable);
            }
            if (msdVar2 != null) {
                ksd ksdVar2 = new ksd();
                o.f = ksdVar2;
                ksdVar2.c(msdVar2.a, msdVar2.b, msdVar2.c, msdVar2.d, krdVar);
                ksdVar2.g = ksdVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, krd krdVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, krdVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        lsd o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        ksd ksdVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ksd ksdVar2 = (ksd) o.b.get(size);
            Drawable drawable2 = (Drawable) ksdVar2.j.get();
            if (drawable2 == drawable) {
                ksdVar = ksdVar2;
            } else if (drawable2 == null || (!ksdVar2.k && drawable2.getColorFilter() != ksdVar2.i)) {
                o.b.remove(size);
            }
        }
        if (ksdVar == null) {
            ksdVar = new ksd();
            ksdVar.j = new WeakReference(drawable);
            o.b.add(ksdVar);
        }
        ksd ksdVar3 = ksdVar;
        ksdVar3.c(i, i2, i3, f, krdVar);
        ksdVar3.g = P;
        ksdVar3.i = porterDuffColorFilter;
        ksdVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        ksdVar3.k = z;
    }

    public static void l(View view, int i, int i2, krd krdVar) {
        ksd T = T(view, i, i2, krdVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, krd krdVar) {
        int P = P(i, i2, i3, f, krdVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof i5b) {
            ((i5b) view).setTextColor(P);
        } else {
            ((ip) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, krdVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, krd krdVar) {
        int P = P(i2, i3, i4, f, krdVar);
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
        N(textView, i, i2, i3, i4, f, krdVar, P, null);
    }

    public static lsd o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof lsd) {
            return (lsd) tag;
        }
        if (!z) {
            return null;
        }
        lsd lsdVar = new lsd();
        view.setTag(2131296711, lsdVar);
        return lsdVar;
    }

    public static msd p(int i, int i2) {
        return new msd(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        psd L = L(true, 1, hashSet);
        try {
            List j = an.j();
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

    public static void s(ImageView imageView, int i, krd krdVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, krdVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, krdVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, krd krdVar) {
        l(editTextBoldCursor, 30, i, krdVar);
    }

    public static ksd w(int i, View view) {
        lsd o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((ksd) o.c.get(i2)).l == i) {
                return (ksd) o.c.get(i2);
            }
        }
        ksd ksdVar = new ksd();
        ksdVar.l = i;
        o.c.add(ksdVar);
        return ksdVar;
    }

    public static void x(View view, Drawable drawable, int i, krd krdVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, krdVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, krd krdVar) {
        l(editTextBoldCursor, 36, i, krdVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, krd krdVar) {
        l(editTextBoldCursor, 35, i, krdVar);
    }
}
