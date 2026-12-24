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
public final class j65 extends i01 {
    public static final Object Q1 = new Object();
    public final int A1;
    public final int B1;
    public final int C1;
    public final f81 D1;
    public final View E1;
    public final int F1;
    public final int G1;
    public final me H1;
    public final LinearLayout I1;
    public final di6 J1;
    public final GradientDrawable K1;
    public int L1;
    public float M1;
    public boolean N1;
    public boolean O1;
    public ValueAnimator P1;
    public final byte k1;
    public final ArrayList l1;
    public final ArrayList m1;
    public final HashSet n1;
    public rr1 o1;
    public boolean p1;
    public int q1;
    public String r1;
    public final HashSet s1;
    public final ew t1;
    public final j01 u1;
    public final TextView v1;
    public final TextView w1;
    public String x1;
    public boolean y1;
    public int z1;

    public j65(Activity activity, int i, String str, String str2, HashSet hashSet, final kyc kycVar, h8c h8cVar) {
        super(1, h8cVar, (Context) activity, true);
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        this.n1 = hashSet2;
        this.q1 = Integer.MAX_VALUE;
        this.s1 = new HashSet();
        this.x1 = "";
        this.y1 = false;
        this.z1 = 0;
        int M = cn.M(72.0f);
        this.F1 = M;
        int M2 = cn.M(99.0f);
        this.G1 = M2;
        this.L1 = cn.M(72.0f);
        this.k1 = i;
        hashSet2.addAll(hashSet);
        int u0 = l8c.u0(l8c.A6, h8cVar);
        this.A1 = u0;
        int i2 = l8c.s6;
        int u02 = l8c.u0(i2, h8cVar);
        this.B1 = u02;
        int u03 = l8c.u0(l8c.X5, h8cVar);
        this.C1 = u03;
        this.w0 = false;
        this.x0 = false;
        this.R0 = true;
        F(u03);
        me meVar = new me((byte) 23, activity, this);
        this.H1 = meVar;
        LinearLayout m = rl4.m(activity, 1);
        this.I1 = m;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = l8c.b5;
        this.K1 = new GradientDrawable(orientation, new int[]{l8c.u0(i3, this.K0), l8c.u0(i3, this.K0) & 16777215});
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setTextColor(u0);
        textView.setText(str);
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.v1 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setTextColor(u0);
        textView2.setGravity(17);
        textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        textView2.setText(xo6.M0(2131745676, null));
        int M3 = cn.M(14.0f);
        int q1 = l8c.q1(0.06f, u0);
        int q12 = l8c.q1(0.12f, u0);
        textView2.setBackground(l8c.h0(M3, M3, M3, M3, q1, q12, q12));
        anf.a(textView2);
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final j65 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                kyc kycVar2 = kycVar;
                j65 j65Var = this.b;
                switch (b) {
                    case 0:
                        j65Var.n1.clear();
                        j65Var.D0();
                        kycVar2.a(new HashSet());
                        j65Var.dismiss();
                        return;
                    default:
                        kycVar2.a(new HashSet(j65Var.n1));
                        j65Var.dismiss();
                        return;
                }
            }
        });
        frameLayout.addView(textView2, mgf.d(-2, 28.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        m.addView(frameLayout, mgf.o(-1, 56));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(l8c.Z(cn.M(20.0f), l8c.q1(0.06f, u0)));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232536);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(l8c.u0(i2, h8cVar), PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(imageView, mgf.d(24, 24.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 14.0f);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintTextColor(l8c.u0(i2, h8cVar));
        editTextBoldCursor.setHint(str2);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorColor(l8c.u0(l8c.xi, h8cVar));
        editTextBoldCursor.setCursorSize(cn.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 25));
        frameLayout2.addView(editTextBoldCursor, mgf.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        m.addView(frameLayout2, mgf.k(14.0f, 0.0f, 14.0f, 3.0f, -1, 40));
        ew ewVar = new ew(this, activity, h8cVar, (byte) 23);
        this.t1 = ewVar;
        di6 di6Var = new di6();
        this.J1 = di6Var;
        ewVar.setLayoutManager(di6Var);
        ewVar.setClipToPadding(false);
        ewVar.setOverScrollMode(2);
        ewVar.setPadding(0, M + M2, 0, cn.M(76.0f));
        j01 j01Var = new j01(this, (byte) 4);
        this.u1 = j01Var;
        ewVar.setAdapter(j01Var);
        ewVar.setItemAnimator(new a65(this));
        ewVar.l(new bt2(this, (byte) 15));
        ewVar.setOnItemClickListener(new ep4(this, (byte) 4));
        meVar.addView(ewVar, mgf.c(-1.0f, -1));
        meVar.addView(m, mgf.e(-1, -2, 48));
        m.setTranslationY(this.L1);
        TextView textView3 = new TextView(activity);
        this.w1 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(u02);
        textView3.setGravity(17);
        textView3.setText(xo6.M0(2131747733, null));
        textView3.setVisibility(8);
        meVar.addView(textView3, mgf.d(-1, -2.0f, 48, 24.0f, 180.0f, 24.0f, 0.0f));
        textView3.setTranslationY(this.L1);
        View view = new View(activity);
        this.E1 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{u03 & 16777215, u03, u03}));
        meVar.addView(view, mgf.e(-1, 84, 80));
        f81 f81Var = new f81(h8cVar, activity, true);
        f81Var.setRoundRadius(24);
        this.D1 = f81Var;
        f81Var.i(xo6.M0(2131749601, null), false, true);
        f81Var.setOnClickListener(new View.OnClickListener(this) {
            public final j65 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                kyc kycVar2 = kycVar;
                j65 j65Var = this.b;
                switch (b) {
                    case 0:
                        j65Var.n1.clear();
                        j65Var.D0();
                        kycVar2.a(new HashSet());
                        j65Var.dismiss();
                        return;
                    default:
                        kycVar2.a(new HashSet(j65Var.n1));
                        j65Var.dismiss();
                        return;
                }
            }
        });
        meVar.addView(f81Var, mgf.d(-1, 48.0f, 80, 14.0f, 0.0f, 14.0f, 14.0f));
        meVar.setTag(2131296353, new k00(f81Var, (byte) 11));
        this.Q = meVar;
        F0(false);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        int i;
        B0();
        if (this.m1.isEmpty() && !this.l1.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        this.w1.setVisibility(i);
        this.u1.f();
    }

    public final void B0() {
        int i;
        boolean z;
        String str;
        ArrayList arrayList = this.m1;
        arrayList.clear();
        ArrayList arrayList2 = this.l1;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            f65 f65Var = (f65) obj;
            if (TextUtils.isEmpty(this.x1) || ((str = f65Var.b) != null && str.toLowerCase().contains(this.x1))) {
                arrayList.add(f65Var);
            }
        }
        if (C0() && (i = this.z1) != 0) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            this.y1 = z;
            Collections.sort(arrayList, new Comparator(this) {
                public final j65 b;

                {
                    this.b = this;
                }

                @Override
                public final int compare(Object obj2, Object obj3) {
                    boolean z2;
                    byte b = r2;
                    j65 j65Var = this.b;
                    f65 f65Var2 = (f65) obj2;
                    f65 f65Var3 = (f65) obj3;
                    switch (b) {
                        case 0:
                            double d = f65Var2.h;
                            boolean z3 = false;
                            if (d >= 0.0d) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            double d2 = f65Var3.h;
                            if (d2 >= 0.0d) {
                                z3 = true;
                            }
                            if (z2 != z3) {
                                if (!z2) {
                                    return 1;
                                }
                                return -1;
                            } else if (!z2) {
                                return Integer.compare(f65Var2.i, f65Var3.i);
                            } else {
                                if (j65Var.y1) {
                                    return Double.compare(d2, d);
                                }
                                return Double.compare(d, d2);
                            }
                        default:
                            HashSet hashSet = j65Var.n1;
                            return Boolean.compare(hashSet.contains(Long.valueOf(f65Var3.a)), hashSet.contains(Long.valueOf(f65Var2.a)));
                    }
                }
            });
        }
        Collections.sort(arrayList, new Comparator(this) {
            public final j65 b;

            {
                this.b = this;
            }

            @Override
            public final int compare(Object obj2, Object obj3) {
                boolean z2;
                byte b = r2;
                j65 j65Var = this.b;
                f65 f65Var2 = (f65) obj2;
                f65 f65Var3 = (f65) obj3;
                switch (b) {
                    case 0:
                        double d = f65Var2.h;
                        boolean z3 = false;
                        if (d >= 0.0d) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        double d2 = f65Var3.h;
                        if (d2 >= 0.0d) {
                            z3 = true;
                        }
                        if (z2 != z3) {
                            if (!z2) {
                                return 1;
                            }
                            return -1;
                        } else if (!z2) {
                            return Integer.compare(f65Var2.i, f65Var3.i);
                        } else {
                            if (j65Var.y1) {
                                return Double.compare(d2, d);
                            }
                            return Double.compare(d, d2);
                        }
                    default:
                        HashSet hashSet = j65Var.n1;
                        return Boolean.compare(hashSet.contains(Long.valueOf(f65Var3.a)), hashSet.contains(Long.valueOf(f65Var2.a)));
                }
            }
        });
    }

    public final boolean C0() {
        byte b = this.k1;
        if (b == 0 || b == 1) {
            return true;
        }
        return false;
    }

    public final void D0() {
        F0(true);
        this.p1 = true;
        G0();
        z55 z55Var = new z55(this, (byte) 0);
        ew ewVar = this.t1;
        ewVar.post(z55Var);
        for (int i = 0; i < ewVar.getChildCount(); i++) {
            View childAt = ewVar.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if ((childAt instanceof g65) && U > 0) {
                int i2 = U - 1;
                ArrayList arrayList = this.m1;
                if (i2 < arrayList.size()) {
                    ((g65) childAt).a.a(this.n1.contains(Long.valueOf(((f65) arrayList.get(i2)).a)), true);
                }
            }
        }
        for (int i3 = 0; i3 < ewVar.getChildCount(); i3++) {
            View childAt2 = ewVar.getChildAt(i3);
            if (childAt2 instanceof h65) {
                ((h65) childAt2).a.a(z0(), true);
            }
        }
    }

    public final void E0(ArrayList arrayList) {
        ArrayList arrayList2 = this.l1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((f65) arrayList2.get(i)).i = i;
        }
        A0();
    }

    public final void F0(boolean z) {
        float f;
        float f2;
        boolean isEmpty = this.n1.isEmpty();
        TextView textView = this.v1;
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
            scaleX.scaleY(f4).setDuration(320L).setInterpolator(m93.h).start();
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

    public final void G0() {
        ArrayList arrayList = this.m1;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(Long.valueOf(((f65) obj).a));
        }
        B0();
        if (arrayList2.isEmpty() != arrayList.isEmpty()) {
            this.u1.f();
        } else {
            v28.a(new z82(this, arrayList2, (byte) 3), true).b(new ei3(this));
        }
    }

    public final void H0() {
        int i;
        View view;
        int i2;
        ew ewVar = this.t1;
        int childCount = ewVar.getChildCount();
        int i3 = this.F1;
        int i4 = 0;
        if (childCount > 0) {
            int i5 = 0;
            while (true) {
                if (i5 < childCount) {
                    view = ewVar.getChildAt(i5);
                    if (RecyclerView.U(view) == 0) {
                        break;
                    }
                    i5++;
                } else {
                    view = null;
                    break;
                }
            }
            if (view != null) {
                i4 = Math.max(0, Math.min(i3, view.getTop() - this.G1));
                i2 = ewVar.getPaddingTop() - view.getTop();
            } else {
                i2 = 1073741823;
            }
            int i6 = i4;
            i4 = i2;
            i = i6;
        } else {
            i = i3;
        }
        float x = yz6.x(i4 - i3, cn.M(14.0f), 1.0f, 0.0f);
        if (i != this.L1 || x != this.M1) {
            this.L1 = i;
            this.M1 = x;
            float f = i;
            this.I1.setTranslationY(f);
            this.w1.setTranslationY(f);
            this.H1.invalidate();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override
    public final void dismiss() {
        me meVar = this.H1;
        if (meVar != null) {
            meVar.setTag(2131296353, null);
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
        viewGroup.setBackground(new vs5(this, (byte) 3));
    }

    public final boolean z0() {
        ArrayList arrayList = this.m1;
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!this.n1.contains(Long.valueOf(((f65) obj).a))) {
                return false;
            }
        }
        return true;
    }
}
