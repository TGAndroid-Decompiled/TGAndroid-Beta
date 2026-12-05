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
public abstract class jwb {
    public static final iwb a = new iwb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, hvb hvbVar) {
        l(editTextBoldCursor, 34, i, hvbVar);
    }

    public static void B(View view, Drawable drawable, fwb fwbVar, hvb hvbVar) {
        view.setBackground(drawable);
        j(view, drawable, fwbVar, null, hvbVar);
    }

    public static void C(TextView textView, int i, hvb hvbVar) {
        n(textView, 3, i, -1, 0, 0.0f, hvbVar);
    }

    public static void D(TextView textView, int i, hvb hvbVar) {
        n(textView, 1, i, -1, 0, 0.0f, hvbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, hvb hvbVar) {
        editTextBoldCursor.v(lvb.v0(i, hvbVar), lvb.v0(i2, hvbVar), lvb.v0(i3, hvbVar));
        T(editTextBoldCursor, 31, i, hvbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, hvbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, hvbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, hvb hvbVar) {
        n(textView, 2, i, -1, 0, 0.0f, hvbVar);
    }

    public static void H(RecyclerView recyclerView, int i, hvb hvbVar) {
        l(recyclerView, 21, i, hvbVar);
    }

    public static void I(int i, vc5 vc5Var) {
        l(vc5Var, 20, i, null);
    }

    public static void J(td9 td9Var, int i, hvb hvbVar) {
        l(td9Var, 20, i, hvbVar);
    }

    public static fwb K(float f, int i) {
        return new fwb(i, -1, f, 2);
    }

    public static iwb L(boolean z, int i, HashSet hashSet) {
        iwb iwbVar = a;
        if (iwbVar.e) {
            iwbVar = new iwb();
        }
        iwbVar.e = true;
        iwbVar.b = z;
        iwbVar.c = i;
        iwbVar.d = hashSet;
        iwbVar.a.clear();
        return iwbVar;
    }

    public static fwb M(int i) {
        return new fwb(i, -1, 0.0f, 0);
    }

    public static dwb N(View view, int i, int i2, int i3, int i4, float f, hvb hvbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        dwb[] dwbVarArr = o(view, true).a;
        dwb dwbVar = dwbVarArr[i];
        if (dwbVar == null) {
            dwbVar = new dwb();
            dwbVarArr[i] = dwbVar;
        }
        dwb dwbVar2 = dwbVar;
        dwbVar2.c(i2, i3, i4, f, hvbVar);
        dwbVar2.g = i5;
        dwbVar2.i = porterDuffColorFilter;
        return dwbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, hvb hvbVar) {
        radioButton.b(lvb.v0(i, hvbVar), lvb.v0(i2, hvbVar));
        l(radioButton, 23, i, hvbVar);
        l(radioButton, 24, i2, hvbVar);
    }

    public static int P(int i, int i2, int i3, float f, hvb hvbVar) {
        int v0 = lvb.v0(i, hvbVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return v0;
                        }
                        return dvb.b(v0);
                    }
                    return lvb.v(v0, lvb.v0(i2, hvbVar));
                }
                return mo2.f(f, v0, lvb.v0(i2, hvbVar));
            }
            return lvb.p1(f, v0);
        }
        return mo2.o(v0, (int) f);
    }

    public static void Q(View view, fg0 fg0Var, fwb fwbVar, fwb fwbVar2) {
        R(view, fg0Var, fwbVar, fwbVar2, null);
    }

    public static void R(View view, Drawable drawable, fwb fwbVar, fwb fwbVar2, hvb hvbVar) {
        view.setBackground(drawable);
        j(view, drawable, fwbVar, fwbVar2, hvbVar);
    }

    public static void S(View view, dwb dwbVar, int i) {
        Drawable drawable;
        byte b2 = dwbVar.l;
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
                        if (view instanceof td9) {
                            ((td9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = dwbVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != dwbVar.g) {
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

    public static dwb T(View view, int i, int i2, hvb hvbVar) {
        dwb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, hvbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(vn vnVar, int i, hvb hvbVar) {
        m(vnVar, i, -1, 0, 0.0f, hvbVar);
    }

    public static void V(gta gtaVar, int i) {
        W(gtaVar, i, null);
    }

    public static void W(gta gtaVar, int i, hvb hvbVar) {
        m(gtaVar, i, -1, 0, 0.0f, hvbVar);
    }

    public static void X(TextView textView, int i, hvb hvbVar) {
        m(textView, i, -1, 0, 0.0f, hvbVar);
    }

    public static void Y(TextView textView, fwb fwbVar, hvb hvbVar) {
        m(textView, fwbVar.a, fwbVar.b, fwbVar.c, fwbVar.d, hvbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = lvb.V0(context, i, lvb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        dwb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = lvb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, hvb hvbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, hvbVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jwb.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, hvb hvbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, hvbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        iwb L = L(z, 0, null);
        try {
            List j = pl.j();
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

    public static void c(gc5 gc5Var, int i) {
        l(gc5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        iwb L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, hvb hvbVar) {
        l(aVar, 5, i, hvbVar);
    }

    public static fwb e(int i) {
        return new fwb(i, -1, 0.0f, 5);
    }

    public static void f(dwb dwbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(dwbVar.a));
        int i = dwbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static fwb g(int i, int i2) {
        return new fwb(i, -1, i2, 1);
    }

    public static void h(int i, hvb hvbVar, View view) {
        int P = P(i, -1, 0, 0.0f, hvbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, hvbVar, P, null);
    }

    public static void i(View view, fwb fwbVar, hvb hvbVar) {
        int i = fwbVar.a;
        int i2 = fwbVar.b;
        byte b2 = fwbVar.c;
        float f = fwbVar.d;
        int P = P(i, i2, b2, f, hvbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, hvbVar, P, null);
    }

    public static void j(View view, Drawable drawable, fwb fwbVar, fwb fwbVar2, hvb hvbVar) {
        ewb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (fwbVar != null) {
                dwb dwbVar = new dwb();
                o.e = dwbVar;
                dwbVar.c(fwbVar.a, fwbVar.b, fwbVar.c, fwbVar.d, hvbVar);
                dwbVar.g = t(drawable);
            }
            if (fwbVar2 != null) {
                dwb dwbVar2 = new dwb();
                o.f = dwbVar2;
                dwbVar2.c(fwbVar2.a, fwbVar2.b, fwbVar2.c, fwbVar2.d, hvbVar);
                dwbVar2.g = dwbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, hvb hvbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, hvbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        ewb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        dwb dwbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            dwb dwbVar2 = (dwb) o.b.get(size);
            Drawable drawable2 = (Drawable) dwbVar2.j.get();
            if (drawable2 == drawable) {
                dwbVar = dwbVar2;
            } else if (drawable2 == null || (!dwbVar2.k && drawable2.getColorFilter() != dwbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (dwbVar == null) {
            dwbVar = new dwb();
            dwbVar.j = new WeakReference(drawable);
            o.b.add(dwbVar);
        }
        dwb dwbVar3 = dwbVar;
        dwbVar3.c(i, i2, i3, f, hvbVar);
        dwbVar3.g = P;
        dwbVar3.i = porterDuffColorFilter;
        dwbVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        dwbVar3.k = z;
    }

    public static void l(View view, int i, int i2, hvb hvbVar) {
        dwb T = T(view, i, i2, hvbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, hvb hvbVar) {
        int P = P(i, i2, i3, f, hvbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof gta) {
            ((gta) view).setTextColor(P);
        } else {
            ((vn) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, hvbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, hvb hvbVar) {
        int P = P(i2, i3, i4, f, hvbVar);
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
        N(textView, i, i2, i3, i4, f, hvbVar, P, null);
    }

    public static ewb o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof ewb) {
            return (ewb) tag;
        }
        if (!z) {
            return null;
        }
        ewb ewbVar = new ewb();
        view.setTag(2131296711, ewbVar);
        return ewbVar;
    }

    public static fwb p(int i, int i2) {
        return new fwb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        iwb L = L(true, 1, hashSet);
        try {
            List j = pl.j();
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

    public static void s(ImageView imageView, int i, hvb hvbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, hvbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, hvbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, hvb hvbVar) {
        l(editTextBoldCursor, 30, i, hvbVar);
    }

    public static dwb w(int i, View view) {
        ewb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((dwb) o.c.get(i2)).l == i) {
                return (dwb) o.c.get(i2);
            }
        }
        dwb dwbVar = new dwb();
        dwbVar.l = i;
        o.c.add(dwbVar);
        return dwbVar;
    }

    public static void x(View view, Drawable drawable, int i, hvb hvbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, hvbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, hvb hvbVar) {
        l(editTextBoldCursor, 36, i, hvbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, hvb hvbVar) {
        l(editTextBoldCursor, 35, i, hvbVar);
    }
}
