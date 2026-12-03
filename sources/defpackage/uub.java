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
public abstract class uub {
    public static final tub a = new tub();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, rtb rtbVar) {
        l(editTextBoldCursor, 34, i, rtbVar);
    }

    public static void B(View view, Drawable drawable, qub qubVar, rtb rtbVar) {
        view.setBackground(drawable);
        j(view, drawable, qubVar, null, rtbVar);
    }

    public static void C(TextView textView, int i, rtb rtbVar) {
        n(textView, 3, i, -1, 0, 0.0f, rtbVar);
    }

    public static void D(TextView textView, int i, rtb rtbVar) {
        n(textView, 1, i, -1, 0, 0.0f, rtbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, rtb rtbVar) {
        editTextBoldCursor.v(wtb.v0(i, rtbVar), wtb.v0(i2, rtbVar), wtb.v0(i3, rtbVar));
        T(editTextBoldCursor, 31, i, rtbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, rtbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, rtbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, rtb rtbVar) {
        n(textView, 2, i, -1, 0, 0.0f, rtbVar);
    }

    public static void H(RecyclerView recyclerView, int i, rtb rtbVar) {
        l(recyclerView, 21, i, rtbVar);
    }

    public static void I(int i, lc5 lc5Var) {
        l(lc5Var, 20, i, null);
    }

    public static void J(lc9 lc9Var, int i, rtb rtbVar) {
        l(lc9Var, 20, i, rtbVar);
    }

    public static qub K(float f, int i) {
        return new qub(i, -1, f, 2);
    }

    public static tub L(boolean z, int i, HashSet hashSet) {
        tub tubVar = a;
        if (tubVar.e) {
            tubVar = new tub();
        }
        tubVar.e = true;
        tubVar.b = z;
        tubVar.c = i;
        tubVar.d = hashSet;
        tubVar.a.clear();
        return tubVar;
    }

    public static qub M(int i) {
        return new qub(i, -1, 0.0f, 0);
    }

    public static oub N(View view, int i, int i2, int i3, int i4, float f, rtb rtbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        oub[] oubVarArr = o(view, true).a;
        oub oubVar = oubVarArr[i];
        if (oubVar == null) {
            oubVar = new oub();
            oubVarArr[i] = oubVar;
        }
        oub oubVar2 = oubVar;
        oubVar2.c(i2, i3, i4, f, rtbVar);
        oubVar2.g = i5;
        oubVar2.i = porterDuffColorFilter;
        return oubVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, rtb rtbVar) {
        radioButton.b(wtb.v0(i, rtbVar), wtb.v0(i2, rtbVar));
        l(radioButton, 23, i, rtbVar);
        l(radioButton, 24, i2, rtbVar);
    }

    public static int P(int i, int i2, int i3, float f, rtb rtbVar) {
        int v0 = wtb.v0(i, rtbVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return v0;
                        }
                        return ntb.b(v0);
                    }
                    return wtb.v(v0, wtb.v0(i2, rtbVar));
                }
                return lo2.f(f, v0, wtb.v0(i2, rtbVar));
            }
            return wtb.p1(f, v0);
        }
        return lo2.o(v0, (int) f);
    }

    public static void Q(View view, eg0 eg0Var, qub qubVar, qub qubVar2) {
        R(view, eg0Var, qubVar, qubVar2, null);
    }

    public static void R(View view, Drawable drawable, qub qubVar, qub qubVar2, rtb rtbVar) {
        view.setBackground(drawable);
        j(view, drawable, qubVar, qubVar2, rtbVar);
    }

    public static void S(View view, oub oubVar, int i) {
        Drawable drawable;
        byte b2 = oubVar.l;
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
                        if (view instanceof lc9) {
                            ((lc9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = oubVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != oubVar.g) {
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

    public static oub T(View view, int i, int i2, rtb rtbVar) {
        oub w = w(i, view);
        w.c(i2, -1, 0, 0.0f, rtbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(un unVar, int i, rtb rtbVar) {
        m(unVar, i, -1, 0, 0.0f, rtbVar);
    }

    public static void V(tra traVar, int i) {
        W(traVar, i, null);
    }

    public static void W(tra traVar, int i, rtb rtbVar) {
        m(traVar, i, -1, 0, 0.0f, rtbVar);
    }

    public static void X(TextView textView, int i, rtb rtbVar) {
        m(textView, i, -1, 0, 0.0f, rtbVar);
    }

    public static void Y(TextView textView, qub qubVar, rtb rtbVar) {
        m(textView, qubVar.a, qubVar.b, qubVar.c, qubVar.d, rtbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = wtb.V0(context, i, wtb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        oub T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = wtb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, rtb rtbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, rtbVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uub.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, rtb rtbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, rtbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        tub L = L(z, 0, null);
        try {
            List j = ol.j();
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

    public static void c(wb5 wb5Var, int i) {
        l(wb5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        tub L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, rtb rtbVar) {
        l(aVar, 5, i, rtbVar);
    }

    public static qub e(int i) {
        return new qub(i, -1, 0.0f, 5);
    }

    public static void f(oub oubVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(oubVar.a));
        int i = oubVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static qub g(int i, int i2) {
        return new qub(i, -1, i2, 1);
    }

    public static void h(int i, rtb rtbVar, View view) {
        int P = P(i, -1, 0, 0.0f, rtbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, rtbVar, P, null);
    }

    public static void i(View view, qub qubVar, rtb rtbVar) {
        int i = qubVar.a;
        int i2 = qubVar.b;
        byte b2 = qubVar.c;
        float f = qubVar.d;
        int P = P(i, i2, b2, f, rtbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, rtbVar, P, null);
    }

    public static void j(View view, Drawable drawable, qub qubVar, qub qubVar2, rtb rtbVar) {
        pub o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (qubVar != null) {
                oub oubVar = new oub();
                o.e = oubVar;
                oubVar.c(qubVar.a, qubVar.b, qubVar.c, qubVar.d, rtbVar);
                oubVar.g = t(drawable);
            }
            if (qubVar2 != null) {
                oub oubVar2 = new oub();
                o.f = oubVar2;
                oubVar2.c(qubVar2.a, qubVar2.b, qubVar2.c, qubVar2.d, rtbVar);
                oubVar2.g = oubVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, rtb rtbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, rtbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        pub o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        oub oubVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            oub oubVar2 = (oub) o.b.get(size);
            Drawable drawable2 = (Drawable) oubVar2.j.get();
            if (drawable2 == drawable) {
                oubVar = oubVar2;
            } else if (drawable2 == null || (!oubVar2.k && drawable2.getColorFilter() != oubVar2.i)) {
                o.b.remove(size);
            }
        }
        if (oubVar == null) {
            oubVar = new oub();
            oubVar.j = new WeakReference(drawable);
            o.b.add(oubVar);
        }
        oub oubVar3 = oubVar;
        oubVar3.c(i, i2, i3, f, rtbVar);
        oubVar3.g = P;
        oubVar3.i = porterDuffColorFilter;
        oubVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        oubVar3.k = z;
    }

    public static void l(View view, int i, int i2, rtb rtbVar) {
        oub T = T(view, i, i2, rtbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, rtb rtbVar) {
        int P = P(i, i2, i3, f, rtbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof tra) {
            ((tra) view).setTextColor(P);
        } else {
            ((un) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, rtbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, rtb rtbVar) {
        int P = P(i2, i3, i4, f, rtbVar);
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
        N(textView, i, i2, i3, i4, f, rtbVar, P, null);
    }

    public static pub o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof pub) {
            return (pub) tag;
        }
        if (!z) {
            return null;
        }
        pub pubVar = new pub();
        view.setTag(2131296711, pubVar);
        return pubVar;
    }

    public static qub p(int i, int i2) {
        return new qub(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        tub L = L(true, 1, hashSet);
        try {
            List j = ol.j();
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

    public static void s(ImageView imageView, int i, rtb rtbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, rtbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, rtbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, rtb rtbVar) {
        l(editTextBoldCursor, 30, i, rtbVar);
    }

    public static oub w(int i, View view) {
        pub o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((oub) o.c.get(i2)).l == i) {
                return (oub) o.c.get(i2);
            }
        }
        oub oubVar = new oub();
        oubVar.l = i;
        o.c.add(oubVar);
        return oubVar;
    }

    public static void x(View view, Drawable drawable, int i, rtb rtbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, rtbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, rtb rtbVar) {
        l(editTextBoldCursor, 36, i, rtbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, rtb rtbVar) {
        l(editTextBoldCursor, 35, i, rtbVar);
    }
}
