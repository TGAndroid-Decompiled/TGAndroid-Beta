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
public abstract class ane {
    public static final zme a = new zme();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, ule uleVar) {
        l(editTextBoldCursor, 34, i, uleVar);
    }

    public static void B(View view, Drawable drawable, wme wmeVar, ule uleVar) {
        view.setBackground(drawable);
        j(view, drawable, wmeVar, null, uleVar);
    }

    public static void C(TextView textView, int i, ule uleVar) {
        n(textView, 3, i, -1, 0, 0.0f, uleVar);
    }

    public static void D(TextView textView, int i, ule uleVar) {
        n(textView, 1, i, -1, 0, 0.0f, uleVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, ule uleVar) {
        editTextBoldCursor.v(yle.u0(i, uleVar), yle.u0(i2, uleVar), yle.u0(i3, uleVar));
        T(editTextBoldCursor, 31, i, uleVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, uleVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, uleVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, ule uleVar) {
        n(textView, 2, i, -1, 0, 0.0f, uleVar);
    }

    public static void H(RecyclerView recyclerView, int i, ule uleVar) {
        l(recyclerView, 21, i, uleVar);
    }

    public static void I(int i, qx qxVar) {
        l(qxVar, 20, i, null);
    }

    public static void J(ch9 ch9Var, int i, ule uleVar) {
        l(ch9Var, 20, i, uleVar);
    }

    public static wme K(float f, int i) {
        return new wme(i, -1, f, 2);
    }

    public static zme L(boolean z, int i, HashSet hashSet) {
        zme zmeVar = a;
        if (zmeVar.e) {
            zmeVar = new zme();
        }
        zmeVar.e = true;
        zmeVar.b = z;
        zmeVar.c = i;
        zmeVar.d = hashSet;
        zmeVar.a.clear();
        return zmeVar;
    }

    public static wme M(int i) {
        return new wme(i, -1, 0.0f, 0);
    }

    public static ume N(View view, int i, int i2, int i3, int i4, float f, ule uleVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        ume[] umeVarArr = o(view, true).a;
        ume umeVar = umeVarArr[i];
        if (umeVar == null) {
            umeVar = new ume();
            umeVarArr[i] = umeVar;
        }
        ume umeVar2 = umeVar;
        umeVar2.c(i2, i3, i4, f, uleVar);
        umeVar2.g = i5;
        umeVar2.i = porterDuffColorFilter;
        return umeVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, ule uleVar) {
        radioButton.b(yle.u0(i, uleVar), yle.u0(i2, uleVar));
        l(radioButton, 23, i, uleVar);
        l(radioButton, 24, i2, uleVar);
    }

    public static int P(int i, int i2, int i3, float f, ule uleVar) {
        int u0 = yle.u0(i, uleVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return u0;
                        }
                        return qle.b(u0);
                    }
                    return yle.s(u0, yle.u0(i2, uleVar));
                }
                return so2.f(f, u0, yle.u0(i2, uleVar));
            }
            return yle.q1(f, u0);
        }
        return so2.p(u0, (int) f);
    }

    public static void Q(View view, qw9 qw9Var, wme wmeVar, wme wmeVar2) {
        R(view, qw9Var, wmeVar, wmeVar2, null);
    }

    public static void R(View view, Drawable drawable, wme wmeVar, wme wmeVar2, ule uleVar) {
        view.setBackground(drawable);
        j(view, drawable, wmeVar, wmeVar2, uleVar);
    }

    public static void S(View view, ume umeVar, int i) {
        Drawable drawable;
        byte b2 = umeVar.l;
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
                        if (view instanceof ch9) {
                            ((ch9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = umeVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != umeVar.g) {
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

    public static ume T(View view, int i, int i2, ule uleVar) {
        ume w = w(i, view);
        w.c(i2, -1, 0, 0.0f, uleVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(vo voVar, int i, ule uleVar) {
        m(voVar, i, -1, 0, 0.0f, uleVar);
    }

    public static void V(bwa bwaVar, int i) {
        W(bwaVar, i, null);
    }

    public static void W(bwa bwaVar, int i, ule uleVar) {
        m(bwaVar, i, -1, 0, 0.0f, uleVar);
    }

    public static void X(TextView textView, int i, ule uleVar) {
        m(textView, i, -1, 0, 0.0f, uleVar);
    }

    public static void Y(TextView textView, wme wmeVar, ule uleVar) {
        m(textView, wmeVar.a, wmeVar.b, wmeVar.c, wmeVar.d, uleVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable X0 = yle.X0(context, i, yle.u0(i2, null));
        view.setBackground(X0);
        if (X0 == null) {
            return;
        }
        ume T = T(view, 22, i2, null);
        T.j = new WeakReference(X0);
        T.g = yle.v0(null, i2, false);
    }

    public static void a(a aVar, int i, ule uleVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, uleVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ane.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, ule uleVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, uleVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        zme L = L(z, 0, null);
        try {
            List j = nm.j();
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

    public static void c(a01 a01Var, int i) {
        l(a01Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        zme L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, ule uleVar) {
        l(aVar, 5, i, uleVar);
    }

    public static wme e(int i) {
        return new wme(i, -1, 0.0f, 5);
    }

    public static void f(ume umeVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(umeVar.a));
        int i = umeVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static wme g(int i, int i2) {
        return new wme(i, -1, i2, 1);
    }

    public static void h(int i, ule uleVar, View view) {
        int P = P(i, -1, 0, 0.0f, uleVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, uleVar, P, null);
    }

    public static void i(View view, wme wmeVar, ule uleVar) {
        int i = wmeVar.a;
        int i2 = wmeVar.b;
        byte b2 = wmeVar.c;
        float f = wmeVar.d;
        int P = P(i, i2, b2, f, uleVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, uleVar, P, null);
    }

    public static void j(View view, Drawable drawable, wme wmeVar, wme wmeVar2, ule uleVar) {
        vme o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (wmeVar != null) {
                ume umeVar = new ume();
                o.e = umeVar;
                umeVar.c(wmeVar.a, wmeVar.b, wmeVar.c, wmeVar.d, uleVar);
                umeVar.g = t(drawable);
            }
            if (wmeVar2 != null) {
                ume umeVar2 = new ume();
                o.f = umeVar2;
                umeVar2.c(wmeVar2.a, wmeVar2.b, wmeVar2.c, wmeVar2.d, uleVar);
                umeVar2.g = umeVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, ule uleVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, uleVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        vme o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        ume umeVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ume umeVar2 = (ume) o.b.get(size);
            Drawable drawable2 = (Drawable) umeVar2.j.get();
            if (drawable2 == drawable) {
                umeVar = umeVar2;
            } else if (drawable2 == null || (!umeVar2.k && drawable2.getColorFilter() != umeVar2.i)) {
                o.b.remove(size);
            }
        }
        if (umeVar == null) {
            umeVar = new ume();
            umeVar.j = new WeakReference(drawable);
            o.b.add(umeVar);
        }
        ume umeVar3 = umeVar;
        umeVar3.c(i, i2, i3, f, uleVar);
        umeVar3.g = P;
        umeVar3.i = porterDuffColorFilter;
        umeVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        umeVar3.k = z;
    }

    public static void l(View view, int i, int i2, ule uleVar) {
        ume T = T(view, i, i2, uleVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, ule uleVar) {
        int P = P(i, i2, i3, f, uleVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof bwa) {
            ((bwa) view).setTextColor(P);
        } else {
            ((vo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, uleVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, ule uleVar) {
        int P = P(i2, i3, i4, f, uleVar);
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
        N(textView, i, i2, i3, i4, f, uleVar, P, null);
    }

    public static vme o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof vme) {
            return (vme) tag;
        }
        if (!z) {
            return null;
        }
        vme vmeVar = new vme();
        view.setTag(2131296711, vmeVar);
        return vmeVar;
    }

    public static wme p(int i, int i2) {
        return new wme(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        zme L = L(true, 1, hashSet);
        try {
            List j = nm.j();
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

    public static void s(ImageView imageView, int i, ule uleVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, uleVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, uleVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, ule uleVar) {
        l(editTextBoldCursor, 30, i, uleVar);
    }

    public static ume w(int i, View view) {
        vme o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((ume) o.c.get(i2)).l == i) {
                return (ume) o.c.get(i2);
            }
        }
        ume umeVar = new ume();
        umeVar.l = i;
        o.c.add(umeVar);
        return umeVar;
    }

    public static void x(View view, Drawable drawable, int i, ule uleVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, uleVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, ule uleVar) {
        l(editTextBoldCursor, 36, i, uleVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, ule uleVar) {
        l(editTextBoldCursor, 35, i, uleVar);
    }
}
