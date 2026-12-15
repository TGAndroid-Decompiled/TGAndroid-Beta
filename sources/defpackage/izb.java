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
public abstract class izb {
    public static final hzb a = new hzb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, cyb cybVar) {
        l(editTextBoldCursor, 34, i, cybVar);
    }

    public static void B(View view, Drawable drawable, ezb ezbVar, cyb cybVar) {
        view.setBackground(drawable);
        j(view, drawable, ezbVar, null, cybVar);
    }

    public static void C(TextView textView, int i, cyb cybVar) {
        n(textView, 3, i, -1, 0, 0.0f, cybVar);
    }

    public static void D(TextView textView, int i, cyb cybVar) {
        n(textView, 1, i, -1, 0, 0.0f, cybVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, cyb cybVar) {
        editTextBoldCursor.v(gyb.u0(i, cybVar), gyb.u0(i2, cybVar), gyb.u0(i3, cybVar));
        T(editTextBoldCursor, 31, i, cybVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, cybVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, cybVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, cyb cybVar) {
        n(textView, 2, i, -1, 0, 0.0f, cybVar);
    }

    public static void H(RecyclerView recyclerView, int i, cyb cybVar) {
        l(recyclerView, 21, i, cybVar);
    }

    public static void I(int i, gf5 gf5Var) {
        l(gf5Var, 20, i, null);
    }

    public static void J(gg9 gg9Var, int i, cyb cybVar) {
        l(gg9Var, 20, i, cybVar);
    }

    public static ezb K(float f, int i) {
        return new ezb(i, -1, f, 2);
    }

    public static hzb L(boolean z, int i, HashSet hashSet) {
        hzb hzbVar = a;
        if (hzbVar.e) {
            hzbVar = new hzb();
        }
        hzbVar.e = true;
        hzbVar.b = z;
        hzbVar.c = i;
        hzbVar.d = hashSet;
        hzbVar.a.clear();
        return hzbVar;
    }

    public static ezb M(int i) {
        return new ezb(i, -1, 0.0f, 0);
    }

    public static czb N(View view, int i, int i2, int i3, int i4, float f, cyb cybVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        czb[] czbVarArr = o(view, true).a;
        czb czbVar = czbVarArr[i];
        if (czbVar == null) {
            czbVar = new czb();
            czbVarArr[i] = czbVar;
        }
        czb czbVar2 = czbVar;
        czbVar2.c(i2, i3, i4, f, cybVar);
        czbVar2.g = i5;
        czbVar2.i = porterDuffColorFilter;
        return czbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, cyb cybVar) {
        radioButton.b(gyb.u0(i, cybVar), gyb.u0(i2, cybVar));
        l(radioButton, 23, i, cybVar);
        l(radioButton, 24, i2, cybVar);
    }

    public static int P(int i, int i2, int i3, float f, cyb cybVar) {
        int u0 = gyb.u0(i, cybVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return u0;
                        }
                        return yxb.b(u0);
                    }
                    return gyb.s(u0, gyb.u0(i2, cybVar));
                }
                return hp2.f(f, u0, gyb.u0(i2, cybVar));
            }
            return gyb.p1(f, u0);
        }
        return hp2.o(u0, (int) f);
    }

    public static void Q(View view, zv9 zv9Var, ezb ezbVar, ezb ezbVar2) {
        R(view, zv9Var, ezbVar, ezbVar2, null);
    }

    public static void R(View view, Drawable drawable, ezb ezbVar, ezb ezbVar2, cyb cybVar) {
        view.setBackground(drawable);
        j(view, drawable, ezbVar, ezbVar2, cybVar);
    }

    public static void S(View view, czb czbVar, int i) {
        Drawable drawable;
        byte b2 = czbVar.l;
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
                        if (view instanceof gg9) {
                            ((gg9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = czbVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != czbVar.g) {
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

    public static czb T(View view, int i, int i2, cyb cybVar) {
        czb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, cybVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(jo joVar, int i, cyb cybVar) {
        m(joVar, i, -1, 0, 0.0f, cybVar);
    }

    public static void V(yva yvaVar, int i) {
        W(yvaVar, i, null);
    }

    public static void W(yva yvaVar, int i, cyb cybVar) {
        m(yvaVar, i, -1, 0, 0.0f, cybVar);
    }

    public static void X(TextView textView, int i, cyb cybVar) {
        m(textView, i, -1, 0, 0.0f, cybVar);
    }

    public static void Y(TextView textView, ezb ezbVar, cyb cybVar) {
        m(textView, ezbVar.a, ezbVar.b, ezbVar.c, ezbVar.d, cybVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = gyb.V0(context, i, gyb.u0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        czb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = gyb.v0(null, i2, false);
    }

    public static void a(a aVar, int i, cyb cybVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, cybVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.izb.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, cyb cybVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, cybVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        hzb L = L(z, 0, null);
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

    public static void c(re5 re5Var, int i) {
        l(re5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        hzb L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, cyb cybVar) {
        l(aVar, 5, i, cybVar);
    }

    public static ezb e(int i) {
        return new ezb(i, -1, 0.0f, 5);
    }

    public static void f(czb czbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(czbVar.a));
        int i = czbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static ezb g(int i, int i2) {
        return new ezb(i, -1, i2, 1);
    }

    public static void h(int i, cyb cybVar, View view) {
        int P = P(i, -1, 0, 0.0f, cybVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, cybVar, P, null);
    }

    public static void i(View view, ezb ezbVar, cyb cybVar) {
        int i = ezbVar.a;
        int i2 = ezbVar.b;
        byte b2 = ezbVar.c;
        float f = ezbVar.d;
        int P = P(i, i2, b2, f, cybVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, cybVar, P, null);
    }

    public static void j(View view, Drawable drawable, ezb ezbVar, ezb ezbVar2, cyb cybVar) {
        dzb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (ezbVar != null) {
                czb czbVar = new czb();
                o.e = czbVar;
                czbVar.c(ezbVar.a, ezbVar.b, ezbVar.c, ezbVar.d, cybVar);
                czbVar.g = t(drawable);
            }
            if (ezbVar2 != null) {
                czb czbVar2 = new czb();
                o.f = czbVar2;
                czbVar2.c(ezbVar2.a, ezbVar2.b, ezbVar2.c, ezbVar2.d, cybVar);
                czbVar2.g = czbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, cyb cybVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, cybVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        dzb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        czb czbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            czb czbVar2 = (czb) o.b.get(size);
            Drawable drawable2 = (Drawable) czbVar2.j.get();
            if (drawable2 == drawable) {
                czbVar = czbVar2;
            } else if (drawable2 == null || (!czbVar2.k && drawable2.getColorFilter() != czbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (czbVar == null) {
            czbVar = new czb();
            czbVar.j = new WeakReference(drawable);
            o.b.add(czbVar);
        }
        czb czbVar3 = czbVar;
        czbVar3.c(i, i2, i3, f, cybVar);
        czbVar3.g = P;
        czbVar3.i = porterDuffColorFilter;
        czbVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        czbVar3.k = z;
    }

    public static void l(View view, int i, int i2, cyb cybVar) {
        czb T = T(view, i, i2, cybVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, cyb cybVar) {
        int P = P(i, i2, i3, f, cybVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof yva) {
            ((yva) view).setTextColor(P);
        } else {
            ((jo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, cybVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, cyb cybVar) {
        int P = P(i2, i3, i4, f, cybVar);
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
        N(textView, i, i2, i3, i4, f, cybVar, P, null);
    }

    public static dzb o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof dzb) {
            return (dzb) tag;
        }
        if (!z) {
            return null;
        }
        dzb dzbVar = new dzb();
        view.setTag(2131296711, dzbVar);
        return dzbVar;
    }

    public static ezb p(int i, int i2) {
        return new ezb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        hzb L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, cyb cybVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, cybVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, cybVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, cyb cybVar) {
        l(editTextBoldCursor, 30, i, cybVar);
    }

    public static czb w(int i, View view) {
        dzb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((czb) o.c.get(i2)).l == i) {
                return (czb) o.c.get(i2);
            }
        }
        czb czbVar = new czb();
        czbVar.l = i;
        o.c.add(czbVar);
        return czbVar;
    }

    public static void x(View view, Drawable drawable, int i, cyb cybVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, cybVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, cyb cybVar) {
        l(editTextBoldCursor, 36, i, cybVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, cyb cybVar) {
        l(editTextBoldCursor, 35, i, cybVar);
    }
}
