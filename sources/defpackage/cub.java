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
public abstract class cub {
    public static final bub a = new bub();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, atb atbVar) {
        l(editTextBoldCursor, 34, i, atbVar);
    }

    public static void B(View view, Drawable drawable, ytb ytbVar, atb atbVar) {
        view.setBackground(drawable);
        j(view, drawable, ytbVar, null, atbVar);
    }

    public static void C(TextView textView, int i, atb atbVar) {
        n(textView, 3, i, -1, 0, 0.0f, atbVar);
    }

    public static void D(TextView textView, int i, atb atbVar) {
        n(textView, 1, i, -1, 0, 0.0f, atbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, atb atbVar) {
        editTextBoldCursor.u(etb.v0(i, atbVar), etb.v0(i2, atbVar), etb.v0(i3, atbVar));
        T(editTextBoldCursor, 31, i, atbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, atbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, atbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, atb atbVar) {
        n(textView, 2, i, -1, 0, 0.0f, atbVar);
    }

    public static void H(RecyclerView recyclerView, int i, atb atbVar) {
        l(recyclerView, 21, i, atbVar);
    }

    public static void I(int i, rb5 rb5Var) {
        l(rb5Var, 20, i, null);
    }

    public static void J(ub9 ub9Var, int i, atb atbVar) {
        l(ub9Var, 20, i, atbVar);
    }

    public static ytb K(float f, int i) {
        return new ytb(i, -1, f, 2);
    }

    public static bub L(boolean z, int i, HashSet hashSet) {
        bub bubVar = a;
        if (bubVar.e) {
            bubVar = new bub();
        }
        bubVar.e = true;
        bubVar.b = z;
        bubVar.c = i;
        bubVar.d = hashSet;
        bubVar.a.clear();
        return bubVar;
    }

    public static ytb M(int i) {
        return new ytb(i, -1, 0.0f, 0);
    }

    public static wtb N(View view, int i, int i2, int i3, int i4, float f, atb atbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        wtb[] wtbVarArr = o(view, true).a;
        wtb wtbVar = wtbVarArr[i];
        if (wtbVar == null) {
            wtbVar = new wtb();
            wtbVarArr[i] = wtbVar;
        }
        wtb wtbVar2 = wtbVar;
        wtbVar2.c(i2, i3, i4, f, atbVar);
        wtbVar2.g = i5;
        wtbVar2.i = porterDuffColorFilter;
        return wtbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, atb atbVar) {
        radioButton.b(etb.v0(i, atbVar), etb.v0(i2, atbVar));
        l(radioButton, 23, i, atbVar);
        l(radioButton, 24, i2, atbVar);
    }

    public static int P(int i, int i2, int i3, float f, atb atbVar) {
        int v0 = etb.v0(i, atbVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return v0;
                        }
                        return wsb.b(v0);
                    }
                    return etb.v(v0, etb.v0(i2, atbVar));
                }
                return yn2.f(f, v0, etb.v0(i2, atbVar));
            }
            return etb.p1(f, v0);
        }
        return yn2.o(v0, (int) f);
    }

    public static void Q(View view, rf0 rf0Var, ytb ytbVar, ytb ytbVar2) {
        R(view, rf0Var, ytbVar, ytbVar2, null);
    }

    public static void R(View view, Drawable drawable, ytb ytbVar, ytb ytbVar2, atb atbVar) {
        view.setBackground(drawable);
        j(view, drawable, ytbVar, ytbVar2, atbVar);
    }

    public static void S(View view, wtb wtbVar, int i) {
        Drawable drawable;
        byte b2 = wtbVar.l;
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
                        if (view instanceof ub9) {
                            ((ub9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = wtbVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != wtbVar.g) {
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

    public static wtb T(View view, int i, int i2, atb atbVar) {
        wtb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, atbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(hn hnVar, int i, atb atbVar) {
        m(hnVar, i, -1, 0, 0.0f, atbVar);
    }

    public static void V(era eraVar, int i) {
        W(eraVar, i, null);
    }

    public static void W(era eraVar, int i, atb atbVar) {
        m(eraVar, i, -1, 0, 0.0f, atbVar);
    }

    public static void X(TextView textView, int i, atb atbVar) {
        m(textView, i, -1, 0, 0.0f, atbVar);
    }

    public static void Y(TextView textView, ytb ytbVar, atb atbVar) {
        m(textView, ytbVar.a, ytbVar.b, ytbVar.c, ytbVar.d, atbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = etb.V0(context, i, etb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        wtb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = etb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, atb atbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, atbVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cub.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, atb atbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, atbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        bub L = L(z, 0, null);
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

    public static void c(cb5 cb5Var, int i) {
        l(cb5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        bub L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, atb atbVar) {
        l(aVar, 5, i, atbVar);
    }

    public static ytb e(int i) {
        return new ytb(i, -1, 0.0f, 5);
    }

    public static void f(wtb wtbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtbVar.a));
        int i = wtbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static ytb g(int i, int i2) {
        return new ytb(i, -1, i2, 1);
    }

    public static void h(int i, atb atbVar, View view) {
        int P = P(i, -1, 0, 0.0f, atbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, atbVar, P, null);
    }

    public static void i(View view, ytb ytbVar, atb atbVar) {
        int i = ytbVar.a;
        int i2 = ytbVar.b;
        byte b2 = ytbVar.c;
        float f = ytbVar.d;
        int P = P(i, i2, b2, f, atbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, atbVar, P, null);
    }

    public static void j(View view, Drawable drawable, ytb ytbVar, ytb ytbVar2, atb atbVar) {
        xtb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (ytbVar != null) {
                wtb wtbVar = new wtb();
                o.e = wtbVar;
                wtbVar.c(ytbVar.a, ytbVar.b, ytbVar.c, ytbVar.d, atbVar);
                wtbVar.g = t(drawable);
            }
            if (ytbVar2 != null) {
                wtb wtbVar2 = new wtb();
                o.f = wtbVar2;
                wtbVar2.c(ytbVar2.a, ytbVar2.b, ytbVar2.c, ytbVar2.d, atbVar);
                wtbVar2.g = wtbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, atb atbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, atbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        xtb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        wtb wtbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            wtb wtbVar2 = (wtb) o.b.get(size);
            Drawable drawable2 = (Drawable) wtbVar2.j.get();
            if (drawable2 == drawable) {
                wtbVar = wtbVar2;
            } else if (drawable2 == null || (!wtbVar2.k && drawable2.getColorFilter() != wtbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (wtbVar == null) {
            wtbVar = new wtb();
            wtbVar.j = new WeakReference(drawable);
            o.b.add(wtbVar);
        }
        wtb wtbVar3 = wtbVar;
        wtbVar3.c(i, i2, i3, f, atbVar);
        wtbVar3.g = P;
        wtbVar3.i = porterDuffColorFilter;
        wtbVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        wtbVar3.k = z;
    }

    public static void l(View view, int i, int i2, atb atbVar) {
        wtb T = T(view, i, i2, atbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, atb atbVar) {
        int P = P(i, i2, i3, f, atbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof era) {
            ((era) view).setTextColor(P);
        } else {
            ((hn) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, atbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, atb atbVar) {
        int P = P(i2, i3, i4, f, atbVar);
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
        N(textView, i, i2, i3, i4, f, atbVar, P, null);
    }

    public static xtb o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof xtb) {
            return (xtb) tag;
        }
        if (!z) {
            return null;
        }
        xtb xtbVar = new xtb();
        view.setTag(2131296711, xtbVar);
        return xtbVar;
    }

    public static ytb p(int i, int i2) {
        return new ytb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        bub L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, atb atbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, atbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, atbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, atb atbVar) {
        l(editTextBoldCursor, 30, i, atbVar);
    }

    public static wtb w(int i, View view) {
        xtb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((wtb) o.c.get(i2)).l == i) {
                return (wtb) o.c.get(i2);
            }
        }
        wtb wtbVar = new wtb();
        wtbVar.l = i;
        o.c.add(wtbVar);
        return wtbVar;
    }

    public static void x(View view, Drawable drawable, int i, atb atbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, atbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, atb atbVar) {
        l(editTextBoldCursor, 36, i, atbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, atb atbVar) {
        l(editTextBoldCursor, 35, i, atbVar);
    }
}
