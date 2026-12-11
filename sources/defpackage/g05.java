package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class g05 extends vy0 {
    public static final Object N1 = new Object();
    public final l61 A1;
    public final View B1;
    public final int C1;
    public final int D1;
    public final jd E1;
    public final LinearLayout F1;
    public final pa6 G1;
    public final GradientDrawable H1;
    public int I1;
    public float J1;
    public boolean K1;
    public boolean L1;
    public ValueAnimator M1;
    public final byte h1;
    public final ArrayList i1;
    public final ArrayList j1;
    public final HashSet k1;
    public yp1 l1;
    public boolean m1;
    public int n1;
    public String o1;
    public final HashSet p1;
    public final bv q1;
    public final wy0 r1;
    public final TextView s1;
    public final TextView t1;
    public String u1;
    public boolean v1;
    public int w1;
    public final int x1;
    public final int y1;
    public final int z1;

    public g05(Activity activity, int i, String str, String str2, HashSet hashSet, final xkc xkcVar, ewb ewbVar) {
        super(1, ewbVar, (Context) activity, true);
        this.i1 = new ArrayList();
        this.j1 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        this.k1 = hashSet2;
        this.n1 = Integer.MAX_VALUE;
        this.p1 = new HashSet();
        this.u1 = "";
        this.v1 = false;
        this.w1 = 0;
        int M = am.M(72.0f);
        this.C1 = M;
        int M2 = am.M(99.0f);
        this.D1 = M2;
        this.I1 = am.M(72.0f);
        this.h1 = i;
        hashSet2.addAll(hashSet);
        int w0 = jwb.w0(jwb.G6, ewbVar);
        this.x1 = w0;
        int i2 = jwb.y6;
        int w02 = jwb.w0(i2, ewbVar);
        this.y1 = w02;
        int w03 = jwb.w0(jwb.d6, ewbVar);
        this.z1 = w03;
        this.t0 = false;
        this.u0 = false;
        this.O0 = true;
        G(w03);
        jd jdVar = new jd((byte) 23, activity, this);
        this.E1 = jdVar;
        LinearLayout l = ku2.l(activity, 1);
        this.F1 = l;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = jwb.h5;
        this.H1 = new GradientDrawable(orientation, new int[]{jwb.w0(i3, this.H0), jwb.w0(i3, this.H0) & 16777215});
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        textView.setTextColor(w0);
        textView.setText(str);
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.s1 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.o());
        textView2.setTextColor(w0);
        textView2.setGravity(17);
        textView2.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        textView2.setText(jh6.M0(2131745773, null));
        int M3 = am.M(14.0f);
        int r1 = jwb.r1(0.06f, w0);
        int r12 = jwb.r1(0.12f, w0);
        textView2.setBackground(jwb.i0(M3, M3, M3, M3, r1, r12, r12));
        n7f.a(textView2);
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final g05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                xkc xkcVar2 = xkcVar;
                g05 g05Var = this.b;
                switch (b) {
                    case 0:
                        g05Var.k1.clear();
                        g05Var.C0();
                        xkcVar2.a(new HashSet());
                        g05Var.dismiss();
                        return;
                    default:
                        xkcVar2.a(new HashSet(g05Var.k1));
                        g05Var.dismiss();
                        return;
                }
            }
        });
        frameLayout.addView(textView2, b1f.d(-2, 28.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        l.addView(frameLayout, b1f.o(-1, 56));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(jwb.b0(am.M(20.0f), jwb.r1(0.06f, w0)));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232531);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(jwb.w0(i2, ewbVar), PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(imageView, b1f.d(24, 24.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 14.0f);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setTextColor(w0);
        editTextBoldCursor.setHintTextColor(jwb.w0(i2, ewbVar));
        editTextBoldCursor.setHint(str2);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorColor(jwb.w0(jwb.Di, ewbVar));
        editTextBoldCursor.setCursorSize(am.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 24));
        frameLayout2.addView(editTextBoldCursor, b1f.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        l.addView(frameLayout2, b1f.k(14.0f, 0.0f, 14.0f, 3.0f, -1, 40));
        bv bvVar = new bv(this, activity, ewbVar, (byte) 23);
        this.q1 = bvVar;
        pa6 pa6Var = new pa6();
        this.G1 = pa6Var;
        bvVar.setLayoutManager(pa6Var);
        bvVar.setClipToPadding(false);
        bvVar.setOverScrollMode(2);
        bvVar.setPadding(0, M + M2, 0, am.M(76.0f));
        wy0 wy0Var = new wy0(this, (byte) 4);
        this.r1 = wy0Var;
        bvVar.setAdapter(wy0Var);
        bvVar.setItemAnimator(new xz4(this));
        bvVar.j(new pq2(this, (byte) 14));
        bvVar.setOnItemClickListener(new lk4(this, (byte) 3));
        jdVar.addView(bvVar, b1f.c(-1.0f, -1));
        jdVar.addView(l, b1f.e(-1, -2, 48));
        l.setTranslationY(this.I1);
        TextView textView3 = new TextView(activity);
        this.t1 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(w02);
        textView3.setGravity(17);
        textView3.setText(jh6.M0(2131747829, null));
        textView3.setVisibility(8);
        jdVar.addView(textView3, b1f.d(-1, -2.0f, 48, 24.0f, 180.0f, 24.0f, 0.0f));
        textView3.setTranslationY(this.I1);
        View view = new View(activity);
        this.B1 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{w03 & 16777215, w03, w03}));
        jdVar.addView(view, b1f.e(-1, 84, 80));
        l61 l61Var = new l61(ewbVar, activity, true);
        l61Var.setRoundRadius(24);
        this.A1 = l61Var;
        l61Var.i(jh6.M0(2131749680, null), false, true);
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final g05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                xkc xkcVar2 = xkcVar;
                g05 g05Var = this.b;
                switch (b) {
                    case 0:
                        g05Var.k1.clear();
                        g05Var.C0();
                        xkcVar2.a(new HashSet());
                        g05Var.dismiss();
                        return;
                    default:
                        xkcVar2.a(new HashSet(g05Var.k1));
                        g05Var.dismiss();
                        return;
                }
            }
        });
        jdVar.addView(l61Var, b1f.d(-1, 48.0f, 80, 14.0f, 0.0f, 14.0f, 14.0f));
        jdVar.setTag(2131296353, new cz(l61Var, (byte) 10));
        this.N = jdVar;
        E0(false);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        int i;
        boolean z;
        String str;
        ArrayList arrayList = this.j1;
        arrayList.clear();
        ArrayList arrayList2 = this.i1;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            c05 c05Var = (c05) obj;
            if (TextUtils.isEmpty(this.u1) || ((str = c05Var.b) != null && str.toLowerCase().contains(this.u1))) {
                arrayList.add(c05Var);
            }
        }
        if (B0() && (i = this.w1) != 0) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            this.v1 = z;
            Collections.sort(arrayList, new Comparator(this) {
                public final g05 b;

                {
                    this.b = this;
                }

                @Override
                public final int compare(Object obj2, Object obj3) {
                    boolean z2;
                    byte b = r2;
                    g05 g05Var = this.b;
                    c05 c05Var2 = (c05) obj2;
                    c05 c05Var3 = (c05) obj3;
                    switch (b) {
                        case 0:
                            double d = c05Var2.h;
                            boolean z3 = false;
                            if (d >= 0.0d) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            double d2 = c05Var3.h;
                            if (d2 >= 0.0d) {
                                z3 = true;
                            }
                            if (z2 != z3) {
                                if (!z2) {
                                    return 1;
                                }
                                return -1;
                            } else if (!z2) {
                                return Integer.compare(c05Var2.i, c05Var3.i);
                            } else {
                                if (g05Var.v1) {
                                    return Double.compare(d2, d);
                                }
                                return Double.compare(d, d2);
                            }
                        default:
                            HashSet hashSet = g05Var.k1;
                            return Boolean.compare(hashSet.contains(Long.valueOf(c05Var3.a)), hashSet.contains(Long.valueOf(c05Var2.a)));
                    }
                }
            });
        }
        Collections.sort(arrayList, new Comparator(this) {
            public final g05 b;

            {
                this.b = this;
            }

            @Override
            public final int compare(Object obj2, Object obj3) {
                boolean z2;
                byte b = r2;
                g05 g05Var = this.b;
                c05 c05Var2 = (c05) obj2;
                c05 c05Var3 = (c05) obj3;
                switch (b) {
                    case 0:
                        double d = c05Var2.h;
                        boolean z3 = false;
                        if (d >= 0.0d) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        double d2 = c05Var3.h;
                        if (d2 >= 0.0d) {
                            z3 = true;
                        }
                        if (z2 != z3) {
                            if (!z2) {
                                return 1;
                            }
                            return -1;
                        } else if (!z2) {
                            return Integer.compare(c05Var2.i, c05Var3.i);
                        } else {
                            if (g05Var.v1) {
                                return Double.compare(d2, d);
                            }
                            return Double.compare(d, d2);
                        }
                    default:
                        HashSet hashSet = g05Var.k1;
                        return Boolean.compare(hashSet.contains(Long.valueOf(c05Var3.a)), hashSet.contains(Long.valueOf(c05Var2.a)));
                }
            }
        });
    }

    public final boolean B0() {
        byte b = this.h1;
        if (b == 0 || b == 1) {
            return true;
        }
        return false;
    }

    public final void C0() {
        E0(true);
        this.m1 = true;
        F0();
        wz4 wz4Var = new wz4(this, (byte) 0);
        bv bvVar = this.q1;
        bvVar.post(wz4Var);
        for (int i = 0; i < bvVar.getChildCount(); i++) {
            View childAt = bvVar.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if ((childAt instanceof d05) && S > 0) {
                int i2 = S - 1;
                ArrayList arrayList = this.j1;
                if (i2 < arrayList.size()) {
                    ((d05) childAt).a.a(this.k1.contains(Long.valueOf(((c05) arrayList.get(i2)).a)), true);
                }
            }
        }
        for (int i3 = 0; i3 < bvVar.getChildCount(); i3++) {
            View childAt2 = bvVar.getChildAt(i3);
            if (childAt2 instanceof e05) {
                ((e05) childAt2).a.a(y0(), true);
            }
        }
    }

    public final void D0(ArrayList arrayList) {
        ArrayList arrayList2 = this.i1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((c05) arrayList2.get(i)).i = i;
        }
        z0();
    }

    public final void E0(boolean z) {
        float f;
        float f2;
        boolean isEmpty = this.k1.isEmpty();
        TextView textView = this.s1;
        textView.setEnabled(!isEmpty);
        textView.animate().cancel();
        float f3 = 0.0f;
        float f4 = 0.6f;
        if (z) {
            ViewPropertyAnimator animate = textView.animate();
            if (!isEmpty) {
                f3 = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f3);
            if (!isEmpty) {
                f2 = 1.0f;
            } else {
                f2 = 0.6f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!isEmpty) {
                f4 = 1.0f;
            }
            scaleX.scaleY(f4).setDuration(320L).setInterpolator(r63.h).start();
            return;
        }
        if (!isEmpty) {
            f3 = 1.0f;
        }
        textView.setAlpha(f3);
        if (!isEmpty) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        textView.setScaleX(f);
        if (!isEmpty) {
            f4 = 1.0f;
        }
        textView.setScaleY(f4);
    }

    public final void F0() {
        ArrayList arrayList = this.j1;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(Long.valueOf(((c05) obj).a));
        }
        A0();
        if (arrayList2.isEmpty() != arrayList.isEmpty()) {
            this.r1.f();
        } else {
            m58.a(new a72(this, arrayList2, (byte) 3), true).b(new av4(this));
        }
    }

    public final void G0() {
        int i;
        View view;
        int i2;
        bv bvVar = this.q1;
        int childCount = bvVar.getChildCount();
        int i3 = this.C1;
        int i4 = 0;
        if (childCount > 0) {
            int i5 = 0;
            while (true) {
                if (i5 < childCount) {
                    view = bvVar.getChildAt(i5);
                    if (RecyclerView.S(view) == 0) {
                        break;
                    }
                    i5++;
                } else {
                    view = null;
                    break;
                }
            }
            if (view != null) {
                i4 = Math.max(0, Math.min(i3, view.getTop() - this.D1));
                i2 = bvVar.getPaddingTop() - view.getTop();
            } else {
                i2 = 1073741823;
            }
            int i6 = i4;
            i4 = i2;
            i = i6;
        } else {
            i = i3;
        }
        float w = xz6.w(i4 - i3, am.M(14.0f), 1.0f, 0.0f);
        if (i != this.I1 || w != this.J1) {
            this.I1 = i;
            this.J1 = w;
            float f = i;
            this.F1.setTranslationY(f);
            this.t1.setTranslationY(f);
            this.E1.invalidate();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override
    public final void dismiss() {
        jd jdVar = this.E1;
        if (jdVar != null) {
            jdVar.setTag(2131296353, null);
        }
        super.dismiss();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setBackground(new wl5(this, (byte) 3));
    }

    public final boolean y0() {
        ArrayList arrayList = this.j1;
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!this.k1.contains(Long.valueOf(((c05) obj).a))) {
                return false;
            }
        }
        return true;
    }

    public final void z0() {
        int i;
        A0();
        if (this.j1.isEmpty() && !this.i1.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        this.t1.setVisibility(i);
        this.r1.f();
    }
}
