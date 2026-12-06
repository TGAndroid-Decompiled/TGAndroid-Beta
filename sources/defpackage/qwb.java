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
public abstract class qwb {
    public static final pwb a = new pwb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, nvb nvbVar) {
        l(editTextBoldCursor, 34, i, nvbVar);
    }

    public static void B(View view, Drawable drawable, mwb mwbVar, nvb nvbVar) {
        view.setBackground(drawable);
        j(view, drawable, mwbVar, null, nvbVar);
    }

    public static void C(TextView textView, int i, nvb nvbVar) {
        n(textView, 3, i, -1, 0, 0.0f, nvbVar);
    }

    public static void D(TextView textView, int i, nvb nvbVar) {
        n(textView, 1, i, -1, 0, 0.0f, nvbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, nvb nvbVar) {
        editTextBoldCursor.v(svb.w0(i, nvbVar), svb.w0(i2, nvbVar), svb.w0(i3, nvbVar));
        T(editTextBoldCursor, 31, i, nvbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, nvbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, nvbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, nvb nvbVar) {
        n(textView, 2, i, -1, 0, 0.0f, nvbVar);
    }

    public static void H(RecyclerView recyclerView, int i, nvb nvbVar) {
        l(recyclerView, 21, i, nvbVar);
    }

    public static void I(int i, bd5 bd5Var) {
        l(bd5Var, 20, i, null);
    }

    public static void J(ce9 ce9Var, int i, nvb nvbVar) {
        l(ce9Var, 20, i, nvbVar);
    }

    public static mwb K(float f, int i) {
        return new mwb(i, -1, f, 2);
    }

    public static pwb L(boolean z, int i, HashSet hashSet) {
        pwb pwbVar = a;
        if (pwbVar.e) {
            pwbVar = new pwb();
        }
        pwbVar.e = true;
        pwbVar.b = z;
        pwbVar.c = i;
        pwbVar.d = hashSet;
        pwbVar.a.clear();
        return pwbVar;
    }

    public static mwb M(int i) {
        return new mwb(i, -1, 0.0f, 0);
    }

    public static kwb N(View view, int i, int i2, int i3, int i4, float f, nvb nvbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        kwb[] kwbVarArr = o(view, true).a;
        kwb kwbVar = kwbVarArr[i];
        if (kwbVar == null) {
            kwbVar = new kwb();
            kwbVarArr[i] = kwbVar;
        }
        kwb kwbVar2 = kwbVar;
        kwbVar2.c(i2, i3, i4, f, nvbVar);
        kwbVar2.g = i5;
        kwbVar2.i = porterDuffColorFilter;
        return kwbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, nvb nvbVar) {
        radioButton.b(svb.w0(i, nvbVar), svb.w0(i2, nvbVar));
        l(radioButton, 23, i, nvbVar);
        l(radioButton, 24, i2, nvbVar);
    }

    public static int P(int i, int i2, int i3, float f, nvb nvbVar) {
        int w0 = svb.w0(i, nvbVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return w0;
                        }
                        return jvb.b(w0);
                    }
                    return svb.v(w0, svb.w0(i2, nvbVar));
                }
                return qo2.f(f, w0, svb.w0(i2, nvbVar));
            }
            return svb.r1(f, w0);
        }
        return qo2.o(w0, (int) f);
    }

    public static void Q(View view, kg0 kg0Var, mwb mwbVar, mwb mwbVar2) {
        R(view, kg0Var, mwbVar, mwbVar2, null);
    }

    public static void R(View view, Drawable drawable, mwb mwbVar, mwb mwbVar2, nvb nvbVar) {
        view.setBackground(drawable);
        j(view, drawable, mwbVar, mwbVar2, nvbVar);
    }

    public static void S(View view, kwb kwbVar, int i) {
        Drawable drawable;
        byte b2 = kwbVar.l;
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
                        if (view instanceof ce9) {
                            ((ce9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = kwbVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != kwbVar.g) {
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

    public static kwb T(View view, int i, int i2, nvb nvbVar) {
        kwb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, nvbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(ao aoVar, int i, nvb nvbVar) {
        m(aoVar, i, -1, 0, 0.0f, nvbVar);
    }

    public static void V(tta ttaVar, int i) {
        W(ttaVar, i, null);
    }

    public static void W(tta ttaVar, int i, nvb nvbVar) {
        m(ttaVar, i, -1, 0, 0.0f, nvbVar);
    }

    public static void X(TextView textView, int i, nvb nvbVar) {
        m(textView, i, -1, 0, 0.0f, nvbVar);
    }

    public static void Y(TextView textView, mwb mwbVar, nvb nvbVar) {
        m(textView, mwbVar.a, mwbVar.b, mwbVar.c, mwbVar.d, nvbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable W0 = svb.W0(context, i, svb.w0(i2, null));
        view.setBackground(W0);
        if (W0 == null) {
            return;
        }
        kwb T = T(view, 22, i2, null);
        T.j = new WeakReference(W0);
        T.g = svb.x0(null, i2, false);
    }

    public static void a(a aVar, int i, nvb nvbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, nvbVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qwb.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, nvb nvbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, nvbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        pwb L = L(z, 0, null);
        try {
            List j = ul.j();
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

    public static void c(mc5 mc5Var, int i) {
        l(mc5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        pwb L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, nvb nvbVar) {
        l(aVar, 5, i, nvbVar);
    }

    public static mwb e(int i) {
        return new mwb(i, -1, 0.0f, 5);
    }

    public static void f(kwb kwbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(kwbVar.a));
        int i = kwbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static mwb g(int i, int i2) {
        return new mwb(i, -1, i2, 1);
    }

    public static void h(int i, nvb nvbVar, View view) {
        int P = P(i, -1, 0, 0.0f, nvbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, nvbVar, P, null);
    }

    public static void i(View view, mwb mwbVar, nvb nvbVar) {
        int i = mwbVar.a;
        int i2 = mwbVar.b;
        byte b2 = mwbVar.c;
        float f = mwbVar.d;
        int P = P(i, i2, b2, f, nvbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, nvbVar, P, null);
    }

    public static void j(View view, Drawable drawable, mwb mwbVar, mwb mwbVar2, nvb nvbVar) {
        lwb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (mwbVar != null) {
                kwb kwbVar = new kwb();
                o.e = kwbVar;
                kwbVar.c(mwbVar.a, mwbVar.b, mwbVar.c, mwbVar.d, nvbVar);
                kwbVar.g = t(drawable);
            }
            if (mwbVar2 != null) {
                kwb kwbVar2 = new kwb();
                o.f = kwbVar2;
                kwbVar2.c(mwbVar2.a, mwbVar2.b, mwbVar2.c, mwbVar2.d, nvbVar);
                kwbVar2.g = kwbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, nvb nvbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, nvbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        lwb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        kwb kwbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            kwb kwbVar2 = (kwb) o.b.get(size);
            Drawable drawable2 = (Drawable) kwbVar2.j.get();
            if (drawable2 == drawable) {
                kwbVar = kwbVar2;
            } else if (drawable2 == null || (!kwbVar2.k && drawable2.getColorFilter() != kwbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (kwbVar == null) {
            kwbVar = new kwb();
            kwbVar.j = new WeakReference(drawable);
            o.b.add(kwbVar);
        }
        kwb kwbVar3 = kwbVar;
        kwbVar3.c(i, i2, i3, f, nvbVar);
        kwbVar3.g = P;
        kwbVar3.i = porterDuffColorFilter;
        kwbVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        kwbVar3.k = z;
    }

    public static void l(View view, int i, int i2, nvb nvbVar) {
        kwb T = T(view, i, i2, nvbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, nvb nvbVar) {
        int P = P(i, i2, i3, f, nvbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof tta) {
            ((tta) view).setTextColor(P);
        } else {
            ((ao) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, nvbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, nvb nvbVar) {
        int P = P(i2, i3, i4, f, nvbVar);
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
        N(textView, i, i2, i3, i4, f, nvbVar, P, null);
    }

    public static lwb o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof lwb) {
            return (lwb) tag;
        }
        if (!z) {
            return null;
        }
        lwb lwbVar = new lwb();
        view.setTag(2131296711, lwbVar);
        return lwbVar;
    }

    public static mwb p(int i, int i2) {
        return new mwb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        pwb L = L(true, 1, hashSet);
        try {
            List j = ul.j();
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

    public static void s(ImageView imageView, int i, nvb nvbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, nvbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, nvbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, nvb nvbVar) {
        l(editTextBoldCursor, 30, i, nvbVar);
    }

    public static kwb w(int i, View view) {
        lwb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((kwb) o.c.get(i2)).l == i) {
                return (kwb) o.c.get(i2);
            }
        }
        kwb kwbVar = new kwb();
        kwbVar.l = i;
        o.c.add(kwbVar);
        return kwbVar;
    }

    public static void x(View view, Drawable drawable, int i, nvb nvbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, nvbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, nvb nvbVar) {
        l(editTextBoldCursor, 36, i, nvbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, nvb nvbVar) {
        l(editTextBoldCursor, 35, i, nvbVar);
    }
}
