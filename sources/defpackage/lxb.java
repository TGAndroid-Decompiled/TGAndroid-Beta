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
public abstract class lxb {
    public static final kxb a = new kxb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, iwb iwbVar) {
        l(editTextBoldCursor, 34, i, iwbVar);
    }

    public static void B(View view, Drawable drawable, hxb hxbVar, iwb iwbVar) {
        view.setBackground(drawable);
        j(view, drawable, hxbVar, null, iwbVar);
    }

    public static void C(TextView textView, int i, iwb iwbVar) {
        n(textView, 3, i, -1, 0, 0.0f, iwbVar);
    }

    public static void D(TextView textView, int i, iwb iwbVar) {
        n(textView, 1, i, -1, 0, 0.0f, iwbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, iwb iwbVar) {
        editTextBoldCursor.v(nwb.w0(i, iwbVar), nwb.w0(i2, iwbVar), nwb.w0(i3, iwbVar));
        T(editTextBoldCursor, 31, i, iwbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, iwbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, iwbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, iwb iwbVar) {
        n(textView, 2, i, -1, 0, 0.0f, iwbVar);
    }

    public static void H(RecyclerView recyclerView, int i, iwb iwbVar) {
        l(recyclerView, 21, i, iwbVar);
    }

    public static void I(int i, ge5 ge5Var) {
        l(ge5Var, 20, i, null);
    }

    public static void J(hf9 hf9Var, int i, iwb iwbVar) {
        l(hf9Var, 20, i, iwbVar);
    }

    public static hxb K(float f, int i) {
        return new hxb(i, -1, f, 2);
    }

    public static kxb L(boolean z, int i, HashSet hashSet) {
        kxb kxbVar = a;
        if (kxbVar.e) {
            kxbVar = new kxb();
        }
        kxbVar.e = true;
        kxbVar.b = z;
        kxbVar.c = i;
        kxbVar.d = hashSet;
        kxbVar.a.clear();
        return kxbVar;
    }

    public static hxb M(int i) {
        return new hxb(i, -1, 0.0f, 0);
    }

    public static fxb N(View view, int i, int i2, int i3, int i4, float f, iwb iwbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        fxb[] fxbVarArr = o(view, true).a;
        fxb fxbVar = fxbVarArr[i];
        if (fxbVar == null) {
            fxbVar = new fxb();
            fxbVarArr[i] = fxbVar;
        }
        fxb fxbVar2 = fxbVar;
        fxbVar2.c(i2, i3, i4, f, iwbVar);
        fxbVar2.g = i5;
        fxbVar2.i = porterDuffColorFilter;
        return fxbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, iwb iwbVar) {
        radioButton.b(nwb.w0(i, iwbVar), nwb.w0(i2, iwbVar));
        l(radioButton, 23, i, iwbVar);
        l(radioButton, 24, i2, iwbVar);
    }

    public static int P(int i, int i2, int i3, float f, iwb iwbVar) {
        int w0 = nwb.w0(i, iwbVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return w0;
                        }
                        return ewb.b(w0);
                    }
                    return nwb.v(w0, nwb.w0(i2, iwbVar));
                }
                return vo2.f(f, w0, nwb.w0(i2, iwbVar));
            }
            return nwb.r1(f, w0);
        }
        return vo2.o(w0, (int) f);
    }

    public static void Q(View view, pg0 pg0Var, hxb hxbVar, hxb hxbVar2) {
        R(view, pg0Var, hxbVar, hxbVar2, null);
    }

    public static void R(View view, Drawable drawable, hxb hxbVar, hxb hxbVar2, iwb iwbVar) {
        view.setBackground(drawable);
        j(view, drawable, hxbVar, hxbVar2, iwbVar);
    }

    public static void S(View view, fxb fxbVar, int i) {
        Drawable drawable;
        byte b2 = fxbVar.l;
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
                        if (view instanceof hf9) {
                            ((hf9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = fxbVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != fxbVar.g) {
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

    public static fxb T(View view, int i, int i2, iwb iwbVar) {
        fxb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, iwbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(io ioVar, int i, iwb iwbVar) {
        m(ioVar, i, -1, 0, 0.0f, iwbVar);
    }

    public static void V(qua quaVar, int i) {
        W(quaVar, i, null);
    }

    public static void W(qua quaVar, int i, iwb iwbVar) {
        m(quaVar, i, -1, 0, 0.0f, iwbVar);
    }

    public static void X(TextView textView, int i, iwb iwbVar) {
        m(textView, i, -1, 0, 0.0f, iwbVar);
    }

    public static void Y(TextView textView, hxb hxbVar, iwb iwbVar) {
        m(textView, hxbVar.a, hxbVar.b, hxbVar.c, hxbVar.d, iwbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable W0 = nwb.W0(context, i, nwb.w0(i2, null));
        view.setBackground(W0);
        if (W0 == null) {
            return;
        }
        fxb T = T(view, 22, i2, null);
        T.j = new WeakReference(W0);
        T.g = nwb.x0(null, i2, false);
    }

    public static void a(a aVar, int i, iwb iwbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, iwbVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lxb.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, iwb iwbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, iwbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        kxb L = L(z, 0, null);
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

    public static void c(rd5 rd5Var, int i) {
        l(rd5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        kxb L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, iwb iwbVar) {
        l(aVar, 5, i, iwbVar);
    }

    public static hxb e(int i) {
        return new hxb(i, -1, 0.0f, 5);
    }

    public static void f(fxb fxbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(fxbVar.a));
        int i = fxbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static hxb g(int i, int i2) {
        return new hxb(i, -1, i2, 1);
    }

    public static void h(int i, iwb iwbVar, View view) {
        int P = P(i, -1, 0, 0.0f, iwbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, iwbVar, P, null);
    }

    public static void i(View view, hxb hxbVar, iwb iwbVar) {
        int i = hxbVar.a;
        int i2 = hxbVar.b;
        byte b2 = hxbVar.c;
        float f = hxbVar.d;
        int P = P(i, i2, b2, f, iwbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, iwbVar, P, null);
    }

    public static void j(View view, Drawable drawable, hxb hxbVar, hxb hxbVar2, iwb iwbVar) {
        gxb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (hxbVar != null) {
                fxb fxbVar = new fxb();
                o.e = fxbVar;
                fxbVar.c(hxbVar.a, hxbVar.b, hxbVar.c, hxbVar.d, iwbVar);
                fxbVar.g = t(drawable);
            }
            if (hxbVar2 != null) {
                fxb fxbVar2 = new fxb();
                o.f = fxbVar2;
                fxbVar2.c(hxbVar2.a, hxbVar2.b, hxbVar2.c, hxbVar2.d, iwbVar);
                fxbVar2.g = fxbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, iwb iwbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, iwbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        gxb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        fxb fxbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            fxb fxbVar2 = (fxb) o.b.get(size);
            Drawable drawable2 = (Drawable) fxbVar2.j.get();
            if (drawable2 == drawable) {
                fxbVar = fxbVar2;
            } else if (drawable2 == null || (!fxbVar2.k && drawable2.getColorFilter() != fxbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (fxbVar == null) {
            fxbVar = new fxb();
            fxbVar.j = new WeakReference(drawable);
            o.b.add(fxbVar);
        }
        fxb fxbVar3 = fxbVar;
        fxbVar3.c(i, i2, i3, f, iwbVar);
        fxbVar3.g = P;
        fxbVar3.i = porterDuffColorFilter;
        fxbVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        fxbVar3.k = z;
    }

    public static void l(View view, int i, int i2, iwb iwbVar) {
        fxb T = T(view, i, i2, iwbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, iwb iwbVar) {
        int P = P(i, i2, i3, f, iwbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof qua) {
            ((qua) view).setTextColor(P);
        } else {
            ((io) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, iwbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, iwb iwbVar) {
        int P = P(i2, i3, i4, f, iwbVar);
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
        N(textView, i, i2, i3, i4, f, iwbVar, P, null);
    }

    public static gxb o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof gxb) {
            return (gxb) tag;
        }
        if (!z) {
            return null;
        }
        gxb gxbVar = new gxb();
        view.setTag(2131296711, gxbVar);
        return gxbVar;
    }

    public static hxb p(int i, int i2) {
        return new hxb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        kxb L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, iwb iwbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, iwbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, iwbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, iwb iwbVar) {
        l(editTextBoldCursor, 30, i, iwbVar);
    }

    public static fxb w(int i, View view) {
        gxb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((fxb) o.c.get(i2)).l == i) {
                return (fxb) o.c.get(i2);
            }
        }
        fxb fxbVar = new fxb();
        fxbVar.l = i;
        o.c.add(fxbVar);
        return fxbVar;
    }

    public static void x(View view, Drawable drawable, int i, iwb iwbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, iwbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, iwb iwbVar) {
        l(editTextBoldCursor, 36, i, iwbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, iwb iwbVar) {
        l(editTextBoldCursor, 35, i, iwbVar);
    }
}
