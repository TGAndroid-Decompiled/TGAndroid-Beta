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
public abstract class cke {
    public static final bke a = new bke();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, wie wieVar) {
        l(editTextBoldCursor, 34, i, wieVar);
    }

    public static void B(View view, Drawable drawable, yje yjeVar, wie wieVar) {
        view.setBackground(drawable);
        j(view, drawable, yjeVar, null, wieVar);
    }

    public static void C(TextView textView, int i, wie wieVar) {
        n(textView, 3, i, -1, 0, 0.0f, wieVar);
    }

    public static void D(TextView textView, int i, wie wieVar) {
        n(textView, 1, i, -1, 0, 0.0f, wieVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, wie wieVar) {
        editTextBoldCursor.v(aje.u0(i, wieVar), aje.u0(i2, wieVar), aje.u0(i3, wieVar));
        T(editTextBoldCursor, 31, i, wieVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, wieVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, wieVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, wie wieVar) {
        n(textView, 2, i, -1, 0, 0.0f, wieVar);
    }

    public static void H(RecyclerView recyclerView, int i, wie wieVar) {
        l(recyclerView, 21, i, wieVar);
    }

    public static void I(int i, qx qxVar) {
        l(qxVar, 20, i, null);
    }

    public static void J(kf9 kf9Var, int i, wie wieVar) {
        l(kf9Var, 20, i, wieVar);
    }

    public static yje K(float f, int i) {
        return new yje(i, -1, f, 2);
    }

    public static bke L(boolean z, int i, HashSet hashSet) {
        bke bkeVar = a;
        if (bkeVar.e) {
            bkeVar = new bke();
        }
        bkeVar.e = true;
        bkeVar.b = z;
        bkeVar.c = i;
        bkeVar.d = hashSet;
        bkeVar.a.clear();
        return bkeVar;
    }

    public static yje M(int i) {
        return new yje(i, -1, 0.0f, 0);
    }

    public static wje N(View view, int i, int i2, int i3, int i4, float f, wie wieVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        wje[] wjeVarArr = o(view, true).a;
        wje wjeVar = wjeVarArr[i];
        if (wjeVar == null) {
            wjeVar = new wje();
            wjeVarArr[i] = wjeVar;
        }
        wje wjeVar2 = wjeVar;
        wjeVar2.c(i2, i3, i4, f, wieVar);
        wjeVar2.g = i5;
        wjeVar2.i = porterDuffColorFilter;
        return wjeVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, wie wieVar) {
        radioButton.b(aje.u0(i, wieVar), aje.u0(i2, wieVar));
        l(radioButton, 23, i, wieVar);
        l(radioButton, 24, i2, wieVar);
    }

    public static int P(int i, int i2, int i3, float f, wie wieVar) {
        int u0 = aje.u0(i, wieVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return u0;
                        }
                        return sie.b(u0);
                    }
                    return aje.s(u0, aje.u0(i2, wieVar));
                }
                return ro2.f(f, u0, aje.u0(i2, wieVar));
            }
            return aje.q1(f, u0);
        }
        return ro2.p(u0, (int) f);
    }

    public static void Q(View view, wu9 wu9Var, yje yjeVar, yje yjeVar2) {
        R(view, wu9Var, yjeVar, yjeVar2, null);
    }

    public static void R(View view, Drawable drawable, yje yjeVar, yje yjeVar2, wie wieVar) {
        view.setBackground(drawable);
        j(view, drawable, yjeVar, yjeVar2, wieVar);
    }

    public static void S(View view, wje wjeVar, int i) {
        Drawable drawable;
        byte b2 = wjeVar.l;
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
                        if (view instanceof kf9) {
                            ((kf9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = wjeVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != wjeVar.g) {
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

    public static wje T(View view, int i, int i2, wie wieVar) {
        wje w = w(i, view);
        w.c(i2, -1, 0, 0.0f, wieVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(vo voVar, int i, wie wieVar) {
        m(voVar, i, -1, 0, 0.0f, wieVar);
    }

    public static void V(hua huaVar, int i) {
        W(huaVar, i, null);
    }

    public static void W(hua huaVar, int i, wie wieVar) {
        m(huaVar, i, -1, 0, 0.0f, wieVar);
    }

    public static void X(TextView textView, int i, wie wieVar) {
        m(textView, i, -1, 0, 0.0f, wieVar);
    }

    public static void Y(TextView textView, yje yjeVar, wie wieVar) {
        m(textView, yjeVar.a, yjeVar.b, yjeVar.c, yjeVar.d, wieVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable X0 = aje.X0(context, i, aje.u0(i2, null));
        view.setBackground(X0);
        if (X0 == null) {
            return;
        }
        wje T = T(view, 22, i2, null);
        T.j = new WeakReference(X0);
        T.g = aje.v0(null, i2, false);
    }

    public static void a(a aVar, int i, wie wieVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, wieVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cke.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, wie wieVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, wieVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        bke L = L(z, 0, null);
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
        bke L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, wie wieVar) {
        l(aVar, 5, i, wieVar);
    }

    public static yje e(int i) {
        return new yje(i, -1, 0.0f, 5);
    }

    public static void f(wje wjeVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(wjeVar.a));
        int i = wjeVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static yje g(int i, int i2) {
        return new yje(i, -1, i2, 1);
    }

    public static void h(int i, wie wieVar, View view) {
        int P = P(i, -1, 0, 0.0f, wieVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, wieVar, P, null);
    }

    public static void i(View view, yje yjeVar, wie wieVar) {
        int i = yjeVar.a;
        int i2 = yjeVar.b;
        byte b2 = yjeVar.c;
        float f = yjeVar.d;
        int P = P(i, i2, b2, f, wieVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, wieVar, P, null);
    }

    public static void j(View view, Drawable drawable, yje yjeVar, yje yjeVar2, wie wieVar) {
        xje o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (yjeVar != null) {
                wje wjeVar = new wje();
                o.e = wjeVar;
                wjeVar.c(yjeVar.a, yjeVar.b, yjeVar.c, yjeVar.d, wieVar);
                wjeVar.g = t(drawable);
            }
            if (yjeVar2 != null) {
                wje wjeVar2 = new wje();
                o.f = wjeVar2;
                wjeVar2.c(yjeVar2.a, yjeVar2.b, yjeVar2.c, yjeVar2.d, wieVar);
                wjeVar2.g = wjeVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, wie wieVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, wieVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        xje o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        wje wjeVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            wje wjeVar2 = (wje) o.b.get(size);
            Drawable drawable2 = (Drawable) wjeVar2.j.get();
            if (drawable2 == drawable) {
                wjeVar = wjeVar2;
            } else if (drawable2 == null || (!wjeVar2.k && drawable2.getColorFilter() != wjeVar2.i)) {
                o.b.remove(size);
            }
        }
        if (wjeVar == null) {
            wjeVar = new wje();
            wjeVar.j = new WeakReference(drawable);
            o.b.add(wjeVar);
        }
        wje wjeVar3 = wjeVar;
        wjeVar3.c(i, i2, i3, f, wieVar);
        wjeVar3.g = P;
        wjeVar3.i = porterDuffColorFilter;
        wjeVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        wjeVar3.k = z;
    }

    public static void l(View view, int i, int i2, wie wieVar) {
        wje T = T(view, i, i2, wieVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, wie wieVar) {
        int P = P(i, i2, i3, f, wieVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof hua) {
            ((hua) view).setTextColor(P);
        } else {
            ((vo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, wieVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, wie wieVar) {
        int P = P(i2, i3, i4, f, wieVar);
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
        N(textView, i, i2, i3, i4, f, wieVar, P, null);
    }

    public static xje o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof xje) {
            return (xje) tag;
        }
        if (!z) {
            return null;
        }
        xje xjeVar = new xje();
        view.setTag(2131296711, xjeVar);
        return xjeVar;
    }

    public static yje p(int i, int i2) {
        return new yje(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        bke L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, wie wieVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, wieVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, wieVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, wie wieVar) {
        l(editTextBoldCursor, 30, i, wieVar);
    }

    public static wje w(int i, View view) {
        xje o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((wje) o.c.get(i2)).l == i) {
                return (wje) o.c.get(i2);
            }
        }
        wje wjeVar = new wje();
        wjeVar.l = i;
        o.c.add(wjeVar);
        return wjeVar;
    }

    public static void x(View view, Drawable drawable, int i, wie wieVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, wieVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, wie wieVar) {
        l(editTextBoldCursor, 36, i, wieVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, wie wieVar) {
        l(editTextBoldCursor, 35, i, wieVar);
    }
}
