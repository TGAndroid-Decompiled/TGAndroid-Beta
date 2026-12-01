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
public abstract class aub {
    public static final ztb a = new ztb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, ysb ysbVar) {
        l(editTextBoldCursor, 34, i, ysbVar);
    }

    public static void B(View view, Drawable drawable, wtb wtbVar, ysb ysbVar) {
        view.setBackground(drawable);
        j(view, drawable, wtbVar, null, ysbVar);
    }

    public static void C(TextView textView, int i, ysb ysbVar) {
        n(textView, 3, i, -1, 0, 0.0f, ysbVar);
    }

    public static void D(TextView textView, int i, ysb ysbVar) {
        n(textView, 1, i, -1, 0, 0.0f, ysbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, ysb ysbVar) {
        editTextBoldCursor.u(ctb.v0(i, ysbVar), ctb.v0(i2, ysbVar), ctb.v0(i3, ysbVar));
        T(editTextBoldCursor, 31, i, ysbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, ysbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, ysbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, ysb ysbVar) {
        n(textView, 2, i, -1, 0, 0.0f, ysbVar);
    }

    public static void H(RecyclerView recyclerView, int i, ysb ysbVar) {
        l(recyclerView, 21, i, ysbVar);
    }

    public static void I(int i, sb5 sb5Var) {
        l(sb5Var, 20, i, null);
    }

    public static void J(tb9 tb9Var, int i, ysb ysbVar) {
        l(tb9Var, 20, i, ysbVar);
    }

    public static wtb K(float f, int i) {
        return new wtb(i, -1, f, 2);
    }

    public static ztb L(boolean z, int i, HashSet hashSet) {
        ztb ztbVar = a;
        if (ztbVar.e) {
            ztbVar = new ztb();
        }
        ztbVar.e = true;
        ztbVar.b = z;
        ztbVar.c = i;
        ztbVar.d = hashSet;
        ztbVar.a.clear();
        return ztbVar;
    }

    public static wtb M(int i) {
        return new wtb(i, -1, 0.0f, 0);
    }

    public static utb N(View view, int i, int i2, int i3, int i4, float f, ysb ysbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        utb[] utbVarArr = o(view, true).a;
        utb utbVar = utbVarArr[i];
        if (utbVar == null) {
            utbVar = new utb();
            utbVarArr[i] = utbVar;
        }
        utb utbVar2 = utbVar;
        utbVar2.c(i2, i3, i4, f, ysbVar);
        utbVar2.g = i5;
        utbVar2.i = porterDuffColorFilter;
        return utbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, ysb ysbVar) {
        radioButton.b(ctb.v0(i, ysbVar), ctb.v0(i2, ysbVar));
        l(radioButton, 23, i, ysbVar);
        l(radioButton, 24, i2, ysbVar);
    }

    public static int P(int i, int i2, int i3, float f, ysb ysbVar) {
        int v0 = ctb.v0(i, ysbVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return v0;
                        }
                        return usb.b(v0);
                    }
                    return ctb.v(v0, ctb.v0(i2, ysbVar));
                }
                return yn2.f(f, v0, ctb.v0(i2, ysbVar));
            }
            return ctb.p1(f, v0);
        }
        return yn2.o(v0, (int) f);
    }

    public static void Q(View view, rf0 rf0Var, wtb wtbVar, wtb wtbVar2) {
        R(view, rf0Var, wtbVar, wtbVar2, null);
    }

    public static void R(View view, Drawable drawable, wtb wtbVar, wtb wtbVar2, ysb ysbVar) {
        view.setBackground(drawable);
        j(view, drawable, wtbVar, wtbVar2, ysbVar);
    }

    public static void S(View view, utb utbVar, int i) {
        Drawable drawable;
        byte b2 = utbVar.l;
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
                        if (view instanceof tb9) {
                            ((tb9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = utbVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != utbVar.g) {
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

    public static utb T(View view, int i, int i2, ysb ysbVar) {
        utb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, ysbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(hn hnVar, int i, ysb ysbVar) {
        m(hnVar, i, -1, 0, 0.0f, ysbVar);
    }

    public static void V(dra draVar, int i) {
        W(draVar, i, null);
    }

    public static void W(dra draVar, int i, ysb ysbVar) {
        m(draVar, i, -1, 0, 0.0f, ysbVar);
    }

    public static void X(TextView textView, int i, ysb ysbVar) {
        m(textView, i, -1, 0, 0.0f, ysbVar);
    }

    public static void Y(TextView textView, wtb wtbVar, ysb ysbVar) {
        m(textView, wtbVar.a, wtbVar.b, wtbVar.c, wtbVar.d, ysbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = ctb.V0(context, i, ctb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        utb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = ctb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, ysb ysbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, ysbVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aub.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, ysb ysbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, ysbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        ztb L = L(z, 0, null);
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

    public static void c(db5 db5Var, int i) {
        l(db5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        ztb L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, ysb ysbVar) {
        l(aVar, 5, i, ysbVar);
    }

    public static wtb e(int i) {
        return new wtb(i, -1, 0.0f, 5);
    }

    public static void f(utb utbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(utbVar.a));
        int i = utbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static wtb g(int i, int i2) {
        return new wtb(i, -1, i2, 1);
    }

    public static void h(int i, ysb ysbVar, View view) {
        int P = P(i, -1, 0, 0.0f, ysbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, ysbVar, P, null);
    }

    public static void i(View view, wtb wtbVar, ysb ysbVar) {
        int i = wtbVar.a;
        int i2 = wtbVar.b;
        byte b2 = wtbVar.c;
        float f = wtbVar.d;
        int P = P(i, i2, b2, f, ysbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, ysbVar, P, null);
    }

    public static void j(View view, Drawable drawable, wtb wtbVar, wtb wtbVar2, ysb ysbVar) {
        vtb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (wtbVar != null) {
                utb utbVar = new utb();
                o.e = utbVar;
                utbVar.c(wtbVar.a, wtbVar.b, wtbVar.c, wtbVar.d, ysbVar);
                utbVar.g = t(drawable);
            }
            if (wtbVar2 != null) {
                utb utbVar2 = new utb();
                o.f = utbVar2;
                utbVar2.c(wtbVar2.a, wtbVar2.b, wtbVar2.c, wtbVar2.d, ysbVar);
                utbVar2.g = utbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, ysb ysbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, ysbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        vtb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        utb utbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            utb utbVar2 = (utb) o.b.get(size);
            Drawable drawable2 = (Drawable) utbVar2.j.get();
            if (drawable2 == drawable) {
                utbVar = utbVar2;
            } else if (drawable2 == null || (!utbVar2.k && drawable2.getColorFilter() != utbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (utbVar == null) {
            utbVar = new utb();
            utbVar.j = new WeakReference(drawable);
            o.b.add(utbVar);
        }
        utb utbVar3 = utbVar;
        utbVar3.c(i, i2, i3, f, ysbVar);
        utbVar3.g = P;
        utbVar3.i = porterDuffColorFilter;
        utbVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        utbVar3.k = z;
    }

    public static void l(View view, int i, int i2, ysb ysbVar) {
        utb T = T(view, i, i2, ysbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, ysb ysbVar) {
        int P = P(i, i2, i3, f, ysbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof dra) {
            ((dra) view).setTextColor(P);
        } else {
            ((hn) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, ysbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, ysb ysbVar) {
        int P = P(i2, i3, i4, f, ysbVar);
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
        N(textView, i, i2, i3, i4, f, ysbVar, P, null);
    }

    public static vtb o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof vtb) {
            return (vtb) tag;
        }
        if (!z) {
            return null;
        }
        vtb vtbVar = new vtb();
        view.setTag(2131296711, vtbVar);
        return vtbVar;
    }

    public static wtb p(int i, int i2) {
        return new wtb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        ztb L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, ysb ysbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, ysbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, ysbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, ysb ysbVar) {
        l(editTextBoldCursor, 30, i, ysbVar);
    }

    public static utb w(int i, View view) {
        vtb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((utb) o.c.get(i2)).l == i) {
                return (utb) o.c.get(i2);
            }
        }
        utb utbVar = new utb();
        utbVar.l = i;
        o.c.add(utbVar);
        return utbVar;
    }

    public static void x(View view, Drawable drawable, int i, ysb ysbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, ysbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, ysb ysbVar) {
        l(editTextBoldCursor, 36, i, ysbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, ysb ysbVar) {
        l(editTextBoldCursor, 35, i, ysbVar);
    }
}
