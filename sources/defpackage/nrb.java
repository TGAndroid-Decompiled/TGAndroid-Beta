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
public abstract class nrb {
    public static final mrb a = new mrb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, kqb kqbVar) {
        l(editTextBoldCursor, 34, i, kqbVar);
    }

    public static void B(View view, Drawable drawable, jrb jrbVar, kqb kqbVar) {
        view.setBackground(drawable);
        j(view, drawable, jrbVar, null, kqbVar);
    }

    public static void C(TextView textView, int i, kqb kqbVar) {
        n(textView, 3, i, -1, 0, 0.0f, kqbVar);
    }

    public static void D(TextView textView, int i, kqb kqbVar) {
        n(textView, 1, i, -1, 0, 0.0f, kqbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, kqb kqbVar) {
        editTextBoldCursor.u(pqb.v0(i, kqbVar), pqb.v0(i2, kqbVar), pqb.v0(i3, kqbVar));
        T(editTextBoldCursor, 31, i, kqbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, kqbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, kqbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, kqb kqbVar) {
        n(textView, 2, i, -1, 0, 0.0f, kqbVar);
    }

    public static void H(RecyclerView recyclerView, int i, kqb kqbVar) {
        l(recyclerView, 21, i, kqbVar);
    }

    public static void I(int i, q95 q95Var) {
        l(q95Var, 20, i, null);
    }

    public static void J(l99 l99Var, int i, kqb kqbVar) {
        l(l99Var, 20, i, kqbVar);
    }

    public static jrb K(float f, int i) {
        return new jrb(i, -1, f, 2);
    }

    public static mrb L(boolean z, int i, HashSet hashSet) {
        mrb mrbVar = a;
        if (mrbVar.e) {
            mrbVar = new mrb();
        }
        mrbVar.e = true;
        mrbVar.b = z;
        mrbVar.c = i;
        mrbVar.d = hashSet;
        mrbVar.a.clear();
        return mrbVar;
    }

    public static jrb M(int i) {
        return new jrb(i, -1, 0.0f, 0);
    }

    public static hrb N(View view, int i, int i2, int i3, int i4, float f, kqb kqbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        hrb[] hrbVarArr = o(view, true).a;
        hrb hrbVar = hrbVarArr[i];
        if (hrbVar == null) {
            hrbVar = new hrb();
            hrbVarArr[i] = hrbVar;
        }
        hrb hrbVar2 = hrbVar;
        hrbVar2.c(i2, i3, i4, f, kqbVar);
        hrbVar2.g = i5;
        hrbVar2.i = porterDuffColorFilter;
        return hrbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, kqb kqbVar) {
        radioButton.b(pqb.v0(i, kqbVar), pqb.v0(i2, kqbVar));
        l(radioButton, 23, i, kqbVar);
        l(radioButton, 24, i2, kqbVar);
    }

    public static int P(int i, int i2, int i3, float f, kqb kqbVar) {
        int v0 = pqb.v0(i, kqbVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return v0;
                        }
                        return gqb.b(v0);
                    }
                    return pqb.v(v0, pqb.v0(i2, kqbVar));
                }
                return en2.f(f, v0, pqb.v0(i2, kqbVar));
            }
            return pqb.p1(f, v0);
        }
        return en2.o(v0, (int) f);
    }

    public static void Q(View view, hf0 hf0Var, jrb jrbVar, jrb jrbVar2) {
        R(view, hf0Var, jrbVar, jrbVar2, null);
    }

    public static void R(View view, Drawable drawable, jrb jrbVar, jrb jrbVar2, kqb kqbVar) {
        view.setBackground(drawable);
        j(view, drawable, jrbVar, jrbVar2, kqbVar);
    }

    public static void S(View view, hrb hrbVar, int i) {
        Drawable drawable;
        byte b2 = hrbVar.l;
        boolean z = false;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    a aVar = (a) view;
                    if (b2 == 2) {
                        z = true;
                    }
                    aVar.H(i, z);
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
                    aVar2.G(i, z);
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
                        if (view instanceof l99) {
                            ((l99) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = hrbVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != hrbVar.g) {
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

    public static hrb T(View view, int i, int i2, kqb kqbVar) {
        hrb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, kqbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(hn hnVar, int i, kqb kqbVar) {
        m(hnVar, i, -1, 0, 0.0f, kqbVar);
    }

    public static void V(qoa qoaVar, int i) {
        W(qoaVar, i, null);
    }

    public static void W(qoa qoaVar, int i, kqb kqbVar) {
        m(qoaVar, i, -1, 0, 0.0f, kqbVar);
    }

    public static void X(TextView textView, int i, kqb kqbVar) {
        m(textView, i, -1, 0, 0.0f, kqbVar);
    }

    public static void Y(TextView textView, jrb jrbVar, kqb kqbVar) {
        m(textView, jrbVar.a, jrbVar.b, jrbVar.c, jrbVar.d, kqbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = pqb.V0(context, i, pqb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        hrb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = pqb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, kqb kqbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, kqbVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nrb.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, kqb kqbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, kqbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        mrb L = L(z, 0, null);
        try {
            List j = gl.j();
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

    public static void c(b95 b95Var, int i) {
        l(b95Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        mrb L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, kqb kqbVar) {
        l(aVar, 5, i, kqbVar);
    }

    public static jrb e(int i) {
        return new jrb(i, -1, 0.0f, 5);
    }

    public static void f(hrb hrbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(hrbVar.a));
        int i = hrbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static jrb g(int i, int i2) {
        return new jrb(i, -1, i2, 1);
    }

    public static void h(int i, kqb kqbVar, View view) {
        int P = P(i, -1, 0, 0.0f, kqbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, kqbVar, P, null);
    }

    public static void i(View view, jrb jrbVar, kqb kqbVar) {
        int i = jrbVar.a;
        int i2 = jrbVar.b;
        byte b2 = jrbVar.c;
        float f = jrbVar.d;
        int P = P(i, i2, b2, f, kqbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, kqbVar, P, null);
    }

    public static void j(View view, Drawable drawable, jrb jrbVar, jrb jrbVar2, kqb kqbVar) {
        irb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (jrbVar != null) {
                hrb hrbVar = new hrb();
                o.e = hrbVar;
                hrbVar.c(jrbVar.a, jrbVar.b, jrbVar.c, jrbVar.d, kqbVar);
                hrbVar.g = t(drawable);
            }
            if (jrbVar2 != null) {
                hrb hrbVar2 = new hrb();
                o.f = hrbVar2;
                hrbVar2.c(jrbVar2.a, jrbVar2.b, jrbVar2.c, jrbVar2.d, kqbVar);
                hrbVar2.g = hrbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, kqb kqbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, kqbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        irb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        hrb hrbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hrb hrbVar2 = (hrb) o.b.get(size);
            Drawable drawable2 = (Drawable) hrbVar2.j.get();
            if (drawable2 == drawable) {
                hrbVar = hrbVar2;
            } else if (drawable2 == null || (!hrbVar2.k && drawable2.getColorFilter() != hrbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (hrbVar == null) {
            hrbVar = new hrb();
            hrbVar.j = new WeakReference(drawable);
            o.b.add(hrbVar);
        }
        hrb hrbVar3 = hrbVar;
        hrbVar3.c(i, i2, i3, f, kqbVar);
        hrbVar3.g = P;
        hrbVar3.i = porterDuffColorFilter;
        hrbVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        hrbVar3.k = z;
    }

    public static void l(View view, int i, int i2, kqb kqbVar) {
        hrb T = T(view, i, i2, kqbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, kqb kqbVar) {
        int P = P(i, i2, i3, f, kqbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof qoa) {
            ((qoa) view).setTextColor(P);
        } else {
            ((hn) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, kqbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, kqb kqbVar) {
        int P = P(i2, i3, i4, f, kqbVar);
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
        N(textView, i, i2, i3, i4, f, kqbVar, P, null);
    }

    public static irb o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof irb) {
            return (irb) tag;
        }
        if (!z) {
            return null;
        }
        irb irbVar = new irb();
        view.setTag(2131296711, irbVar);
        return irbVar;
    }

    public static jrb p(int i, int i2) {
        return new jrb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        mrb L = L(true, 1, hashSet);
        try {
            List j = gl.j();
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

    public static void s(ImageView imageView, int i, kqb kqbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, kqbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, kqbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, kqb kqbVar) {
        l(editTextBoldCursor, 30, i, kqbVar);
    }

    public static hrb w(int i, View view) {
        irb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((hrb) o.c.get(i2)).l == i) {
                return (hrb) o.c.get(i2);
            }
        }
        hrb hrbVar = new hrb();
        hrbVar.l = i;
        o.c.add(hrbVar);
        return hrbVar;
    }

    public static void x(View view, Drawable drawable, int i, kqb kqbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, kqbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, kqb kqbVar) {
        l(editTextBoldCursor, 36, i, kqbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, kqb kqbVar) {
        l(editTextBoldCursor, 35, i, kqbVar);
    }
}
