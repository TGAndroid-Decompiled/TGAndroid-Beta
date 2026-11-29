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
public abstract class asb {
    public static final zrb a = new zrb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, wqb wqbVar) {
        l(editTextBoldCursor, 34, i, wqbVar);
    }

    public static void B(View view, Drawable drawable, wrb wrbVar, wqb wqbVar) {
        view.setBackground(drawable);
        j(view, drawable, wrbVar, null, wqbVar);
    }

    public static void C(TextView textView, int i, wqb wqbVar) {
        n(textView, 3, i, -1, 0, 0.0f, wqbVar);
    }

    public static void D(TextView textView, int i, wqb wqbVar) {
        n(textView, 1, i, -1, 0, 0.0f, wqbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, wqb wqbVar) {
        editTextBoldCursor.u(brb.v0(i, wqbVar), brb.v0(i2, wqbVar), brb.v0(i3, wqbVar));
        T(editTextBoldCursor, 31, i, wqbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, wqbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, wqbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, wqb wqbVar) {
        n(textView, 2, i, -1, 0, 0.0f, wqbVar);
    }

    public static void H(RecyclerView recyclerView, int i, wqb wqbVar) {
        l(recyclerView, 21, i, wqbVar);
    }

    public static void I(int i, la5 la5Var) {
        l(la5Var, 20, i, null);
    }

    public static void J(u99 u99Var, int i, wqb wqbVar) {
        l(u99Var, 20, i, wqbVar);
    }

    public static wrb K(float f, int i) {
        return new wrb(i, -1, f, 2);
    }

    public static zrb L(boolean z, int i, HashSet hashSet) {
        zrb zrbVar = a;
        if (zrbVar.e) {
            zrbVar = new zrb();
        }
        zrbVar.e = true;
        zrbVar.b = z;
        zrbVar.c = i;
        zrbVar.d = hashSet;
        zrbVar.a.clear();
        return zrbVar;
    }

    public static wrb M(int i) {
        return new wrb(i, -1, 0.0f, 0);
    }

    public static urb N(View view, int i, int i2, int i3, int i4, float f, wqb wqbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        urb[] urbVarArr = o(view, true).a;
        urb urbVar = urbVarArr[i];
        if (urbVar == null) {
            urbVar = new urb();
            urbVarArr[i] = urbVar;
        }
        urb urbVar2 = urbVar;
        urbVar2.c(i2, i3, i4, f, wqbVar);
        urbVar2.g = i5;
        urbVar2.i = porterDuffColorFilter;
        return urbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, wqb wqbVar) {
        radioButton.b(brb.v0(i, wqbVar), brb.v0(i2, wqbVar));
        l(radioButton, 23, i, wqbVar);
        l(radioButton, 24, i2, wqbVar);
    }

    public static int P(int i, int i2, int i3, float f, wqb wqbVar) {
        int v0 = brb.v0(i, wqbVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return v0;
                        }
                        return sqb.b(v0);
                    }
                    return brb.v(v0, brb.v0(i2, wqbVar));
                }
                return co2.f(f, v0, brb.v0(i2, wqbVar));
            }
            return brb.p1(f, v0);
        }
        return co2.p(v0, (int) f);
    }

    public static void Q(View view, hg0 hg0Var, wrb wrbVar, wrb wrbVar2) {
        R(view, hg0Var, wrbVar, wrbVar2, null);
    }

    public static void R(View view, Drawable drawable, wrb wrbVar, wrb wrbVar2, wqb wqbVar) {
        view.setBackground(drawable);
        j(view, drawable, wrbVar, wrbVar2, wqbVar);
    }

    public static void S(View view, urb urbVar, int i) {
        Drawable drawable;
        byte b2 = urbVar.l;
        boolean z = false;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    a aVar = (a) view;
                    if (b2 == 2) {
                        z = true;
                    }
                    aVar.I(i, z);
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
                    aVar2.H(i, z);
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
                        if (view instanceof u99) {
                            ((u99) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = urbVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != urbVar.g) {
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

    public static urb T(View view, int i, int i2, wqb wqbVar) {
        urb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, wqbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(jo joVar, int i, wqb wqbVar) {
        m(joVar, i, -1, 0, 0.0f, wqbVar);
    }

    public static void V(yoa yoaVar, int i) {
        W(yoaVar, i, null);
    }

    public static void W(yoa yoaVar, int i, wqb wqbVar) {
        m(yoaVar, i, -1, 0, 0.0f, wqbVar);
    }

    public static void X(TextView textView, int i, wqb wqbVar) {
        m(textView, i, -1, 0, 0.0f, wqbVar);
    }

    public static void Y(TextView textView, wrb wrbVar, wqb wqbVar) {
        m(textView, wrbVar.a, wrbVar.b, wrbVar.c, wrbVar.d, wqbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = brb.V0(context, i, brb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        urb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = brb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, wqb wqbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, wqbVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.asb.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, wqb wqbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, wqbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        zrb L = L(z, 0, null);
        try {
            List j = hm.j();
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

    public static void c(w95 w95Var, int i) {
        l(w95Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        zrb L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, wqb wqbVar) {
        l(aVar, 5, i, wqbVar);
    }

    public static wrb e(int i) {
        return new wrb(i, -1, 0.0f, 5);
    }

    public static void f(urb urbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(urbVar.a));
        int i = urbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static wrb g(int i, int i2) {
        return new wrb(i, -1, i2, 1);
    }

    public static void h(int i, wqb wqbVar, View view) {
        int P = P(i, -1, 0, 0.0f, wqbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, wqbVar, P, null);
    }

    public static void i(View view, wrb wrbVar, wqb wqbVar) {
        int i = wrbVar.a;
        int i2 = wrbVar.b;
        byte b2 = wrbVar.c;
        float f = wrbVar.d;
        int P = P(i, i2, b2, f, wqbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, wqbVar, P, null);
    }

    public static void j(View view, Drawable drawable, wrb wrbVar, wrb wrbVar2, wqb wqbVar) {
        vrb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (wrbVar != null) {
                urb urbVar = new urb();
                o.e = urbVar;
                urbVar.c(wrbVar.a, wrbVar.b, wrbVar.c, wrbVar.d, wqbVar);
                urbVar.g = t(drawable);
            }
            if (wrbVar2 != null) {
                urb urbVar2 = new urb();
                o.f = urbVar2;
                urbVar2.c(wrbVar2.a, wrbVar2.b, wrbVar2.c, wrbVar2.d, wqbVar);
                urbVar2.g = urbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, wqb wqbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, wqbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        vrb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        urb urbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            urb urbVar2 = (urb) o.b.get(size);
            Drawable drawable2 = (Drawable) urbVar2.j.get();
            if (drawable2 == drawable) {
                urbVar = urbVar2;
            } else if (drawable2 == null || (!urbVar2.k && drawable2.getColorFilter() != urbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (urbVar == null) {
            urbVar = new urb();
            urbVar.j = new WeakReference(drawable);
            o.b.add(urbVar);
        }
        urb urbVar3 = urbVar;
        urbVar3.c(i, i2, i3, f, wqbVar);
        urbVar3.g = P;
        urbVar3.i = porterDuffColorFilter;
        urbVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        urbVar3.k = z;
    }

    public static void l(View view, int i, int i2, wqb wqbVar) {
        urb T = T(view, i, i2, wqbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, wqb wqbVar) {
        int P = P(i, i2, i3, f, wqbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof yoa) {
            ((yoa) view).setTextColor(P);
        } else {
            ((jo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, wqbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, wqb wqbVar) {
        int P = P(i2, i3, i4, f, wqbVar);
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
        N(textView, i, i2, i3, i4, f, wqbVar, P, null);
    }

    public static vrb o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof vrb) {
            return (vrb) tag;
        }
        if (!z) {
            return null;
        }
        vrb vrbVar = new vrb();
        view.setTag(2131296711, vrbVar);
        return vrbVar;
    }

    public static wrb p(int i, int i2) {
        return new wrb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        zrb L = L(true, 1, hashSet);
        try {
            List j = hm.j();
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

    public static void s(ImageView imageView, int i, wqb wqbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, wqbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, wqbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, wqb wqbVar) {
        l(editTextBoldCursor, 30, i, wqbVar);
    }

    public static urb w(int i, View view) {
        vrb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((urb) o.c.get(i2)).l == i) {
                return (urb) o.c.get(i2);
            }
        }
        urb urbVar = new urb();
        urbVar.l = i;
        o.c.add(urbVar);
        return urbVar;
    }

    public static void x(View view, Drawable drawable, int i, wqb wqbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, wqbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, wqb wqbVar) {
        l(editTextBoldCursor, 36, i, wqbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, wqb wqbVar) {
        l(editTextBoldCursor, 35, i, wqbVar);
    }
}
