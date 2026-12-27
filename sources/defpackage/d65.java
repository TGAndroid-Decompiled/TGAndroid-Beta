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
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d65 extends d01 {
    public static final int U1 = 0;
    public final z71 A1;
    public final View B1;
    public final int C1;
    public final int D1;
    public final mz4 E1;
    public final HashMap F1;
    public cp5 G1;
    public int H1;
    public int I1;
    public ValueAnimator J1;
    public final me K1;
    public final LinearLayout L1;
    public final xh6 M1;
    public final GradientDrawable N1;
    public int O1;
    public float P1;
    public boolean Q1;
    public boolean R1;
    public ValueAnimator S1;
    public boolean T1;
    public final byte k1;
    public final ArrayList l1;
    public final ArrayList m1;
    public final HashSet n1;
    public int o1;
    public String p1;
    public final cw q1;
    public final zc r1;
    public final TextView s1;
    public final TextView t1;
    public String u1;
    public boolean v1;
    public int w1;
    public final int x1;
    public final int y1;
    public final int z1;

    public d65(Activity activity, int i, String str, String str2, HashSet hashSet, final qhe qheVar, krd krdVar) {
        super(1, krdVar, (Context) activity, true);
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        this.n1 = hashSet2;
        this.o1 = Integer.MAX_VALUE;
        this.u1 = "";
        this.v1 = false;
        this.w1 = 0;
        int M = an.M(72.0f);
        this.C1 = M;
        this.D1 = an.M(99.0f);
        this.F1 = new HashMap();
        this.O1 = an.M(72.0f);
        this.k1 = i;
        hashSet2.addAll(hashSet);
        int u0 = ord.u0(ord.A6, krdVar);
        this.x1 = u0;
        int i2 = ord.s6;
        int u02 = ord.u0(i2, krdVar);
        this.y1 = u02;
        int u03 = ord.u0(ord.X5, krdVar);
        this.z1 = u03;
        this.w0 = false;
        this.x0 = false;
        this.R0 = true;
        E(u03);
        me meVar = new me((byte) 23, activity, this);
        this.K1 = meVar;
        LinearLayout m = kl4.m(activity, 1);
        this.L1 = m;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = ord.b5;
        this.N1 = new GradientDrawable(orientation, new int[]{ord.u0(i3, this.K0), ord.u0(i3, this.K0) & 16777215});
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setTextColor(u0);
        textView.setText(str);
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.s1 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setTextColor(u0);
        textView2.setGravity(17);
        textView2.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        textView2.setText(qo6.M0(2131745679, null));
        int M2 = an.M(14.0f);
        int q1 = ord.q1(0.06f, u0);
        int q12 = ord.q1(0.12f, u0);
        textView2.setBackground(ord.h0(M2, M2, M2, M2, q1, q12, q12));
        m6h.a(textView2);
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final d65 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                qhe qheVar2 = qheVar;
                d65 d65Var = this.b;
                switch (b) {
                    case 0:
                        d65Var.T1 = false;
                        d65Var.n1.clear();
                        d65Var.C0();
                        qheVar2.a(new HashSet());
                        d65Var.dismiss();
                        return;
                    default:
                        qheVar2.a(new HashSet(d65Var.n1));
                        d65Var.dismiss();
                        return;
                }
            }
        });
        frameLayout.addView(textView2, tzg.d(-2, 28.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        m.addView(frameLayout, tzg.o(-1, 56));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(ord.Z(an.M(20.0f), ord.q1(0.06f, u0)));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232536);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(ord.u0(i2, krdVar), PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(imageView, tzg.d(24, 24.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 14.0f);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintTextColor(ord.u0(i2, krdVar));
        editTextBoldCursor.setHint(str2);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorColor(ord.u0(ord.xi, krdVar));
        editTextBoldCursor.setCursorSize(an.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 25));
        frameLayout2.addView(editTextBoldCursor, tzg.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        m.addView(frameLayout2, tzg.k(14.0f, 0.0f, 14.0f, 3.0f, -1, 40));
        cw cwVar = new cw(this, activity, krdVar, (byte) 23);
        this.q1 = cwVar;
        xh6 xh6Var = new xh6();
        this.M1 = xh6Var;
        cwVar.setLayoutManager(xh6Var);
        cwVar.setClipToPadding(false);
        cwVar.setOverScrollMode(2);
        cwVar.setPadding(0, B0() + M, 0, an.M(76.0f));
        zc zcVar = new zc(this, (byte) 7);
        this.r1 = zcVar;
        cwVar.setAdapter(zcVar);
        cwVar.setItemAnimator(new u55(this));
        cwVar.l(new ts2(this, (byte) 15));
        cwVar.setOnItemClickListener(new uo4(this, (byte) 4));
        meVar.addView(cwVar, tzg.c(-1.0f, -1));
        meVar.addView(m, tzg.e(-1, -2, 48));
        m.setTranslationY(this.O1);
        if (i == 0) {
            mz4 mz4Var = new mz4(activity, this.a);
            this.E1 = mz4Var;
            mz4Var.setOverScrollMode(2);
            mz4Var.setVerticalFadingEdgeEnabled(true);
            mz4Var.setFadingEdgeLength(an.M(12.0f));
            mz4Var.setDelegate(new t55(this, (byte) 0));
            mz4Var.setTranslationY(an.M(96.0f) + this.O1);
            meVar.addView(mz4Var, tzg.d(-1, 144.0f, 48, 1.0f, 0.0f, 1.0f, 0.0f));
        }
        TextView textView3 = new TextView(activity);
        this.t1 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(u02);
        textView3.setGravity(17);
        textView3.setText(qo6.M0(2131747736, null));
        textView3.setVisibility(8);
        meVar.addView(textView3, tzg.d(-1, -2.0f, 48, 24.0f, 180.0f, 24.0f, 0.0f));
        textView3.setTranslationY(this.O1);
        View view = new View(activity);
        this.B1 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{u03 & 16777215, u03, u03}));
        meVar.addView(view, tzg.e(-1, 84, 80));
        z71 z71Var = new z71(krdVar, activity, true);
        z71Var.setRoundRadius(24);
        this.A1 = z71Var;
        z71Var.i(qo6.M0(2131749600, null), false, true);
        z71Var.setOnClickListener(new View.OnClickListener(this) {
            public final d65 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                qhe qheVar2 = qheVar;
                d65 d65Var = this.b;
                switch (b) {
                    case 0:
                        d65Var.T1 = false;
                        d65Var.n1.clear();
                        d65Var.C0();
                        qheVar2.a(new HashSet());
                        d65Var.dismiss();
                        return;
                    default:
                        qheVar2.a(new HashSet(d65Var.n1));
                        d65Var.dismiss();
                        return;
                }
            }
        });
        meVar.addView(z71Var, tzg.d(-1, 48.0f, 80, 14.0f, 0.0f, 14.0f, 14.0f));
        meVar.setTag(2131296353, new i00(z71Var, (byte) 11));
        this.Q = meVar;
        F0(false);
    }

    public final void A0() {
        int i;
        String str;
        ArrayList arrayList = this.m1;
        arrayList.clear();
        ArrayList arrayList2 = this.l1;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            z55 z55Var = (z55) obj;
            if (TextUtils.isEmpty(this.u1) || ((str = z55Var.b) != null && str.toLowerCase().contains(this.u1))) {
                arrayList.add(z55Var);
            }
        }
        if (this.k1 == 0 && (i = this.w1) != 0) {
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            this.v1 = z;
            Collections.sort(arrayList, new c21(this, (byte) 6));
        }
        this.t1.setVisibility((!arrayList.isEmpty() || arrayList2.isEmpty()) ? 8 : 8);
        this.r1.f();
    }

    public final int B0() {
        return this.D1 + this.H1;
    }

    public final void C0() {
        cw cwVar;
        boolean z;
        F0(true);
        H0();
        int i = 0;
        while (true) {
            cwVar = this.q1;
            if (i >= cwVar.getChildCount()) {
                break;
            }
            View childAt = cwVar.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if ((childAt instanceof a65) && U > 0) {
                int i2 = U - 1;
                ArrayList arrayList = this.m1;
                if (i2 < arrayList.size()) {
                    v55 v55Var = ((a65) childAt).a;
                    Long valueOf = Long.valueOf(((z55) arrayList.get(i2)).a);
                    HashSet hashSet = this.n1;
                    if (!hashSet.contains(valueOf) && (this.k1 != 0 || !hashSet.isEmpty() || this.T1)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    v55Var.a(z, true);
                }
            }
            i++;
        }
        for (int i3 = 0; i3 < cwVar.getChildCount(); i3++) {
            View childAt2 = cwVar.getChildAt(i3);
            if (childAt2 instanceof b65) {
                ((b65) childAt2).a.a(z0(), true);
            }
        }
    }

    public final void D0(ArrayList arrayList) {
        ArrayList arrayList2 = this.l1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((z55) arrayList2.get(i)).j = i;
        }
        A0();
        H0();
        mz4 mz4Var = this.E1;
        if (mz4Var != null && !this.q1.isLaidOut()) {
            mz4Var.measure(g19.g(2.0f, an.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(144.0f), 1073741824));
        }
    }

    public final void E0(int i) {
        int U;
        int top;
        int i2;
        int i3 = i - this.H1;
        if (i3 == 0) {
            return;
        }
        int B0 = B0() + this.O1;
        this.H1 = i;
        int B02 = B0() + this.C1;
        cw cwVar = this.q1;
        View childAt = cwVar.getChildAt(0);
        if (childAt == null) {
            top = 0;
            U = -1;
        } else {
            U = RecyclerView.U(childAt);
            top = childAt.getTop();
        }
        cwVar.setPadding(0, B02, 0, cwVar.getPaddingBottom());
        if (U != -1) {
            if (U == 0) {
                i2 = B0 - top;
            } else {
                i2 = 1073741823;
            }
            if (i2 > 0) {
                i3 = Math.min(0, i2 + i3);
            }
            this.M1.g1(U, (top + i3) - B02);
        }
        for (int i4 = 0; i4 < cwVar.getChildCount(); i4++) {
            if (cwVar.getChildAt(i4) instanceof y55) {
                cwVar.getChildAt(i4).forceLayout();
            }
        }
        this.t1.setTranslationY(this.O1 + this.H1);
        this.K1.invalidate();
    }

    public final void F0(boolean z) {
        float f;
        float f2;
        boolean isEmpty = this.n1.isEmpty();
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
            scaleX.scaleY(f4).setDuration(320L).setInterpolator(d93.h).start();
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
        int i;
        View view;
        int i2;
        cw cwVar = this.q1;
        int childCount = cwVar.getChildCount();
        int i3 = this.C1;
        int i4 = 0;
        if (childCount > 0) {
            int i5 = 0;
            while (true) {
                if (i5 < childCount) {
                    view = cwVar.getChildAt(i5);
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
                i4 = Math.max(0, Math.min(i3, view.getTop() - B0()));
                i2 = cwVar.getPaddingTop() - view.getTop();
            } else {
                i2 = 1073741823;
            }
            int i6 = i4;
            i4 = i2;
            i = i6;
        } else {
            i = i3;
        }
        float y = qz6.y(i4 - i3, an.M(14.0f), 1.0f, 0.0f);
        if (i != this.O1 || y != this.P1) {
            this.O1 = i;
            this.P1 = y;
            this.L1.setTranslationY(i);
            this.t1.setTranslationY(this.H1 + i);
            mz4 mz4Var = this.E1;
            if (mz4Var != null) {
                mz4Var.setTranslationY(an.M(96.0f) + i);
            }
            this.K1.invalidate();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    public final void H0() {
        mz4 mz4Var = this.E1;
        if (mz4Var != null) {
            HashSet hashSet = this.n1;
            boolean isEmpty = hashSet.isEmpty();
            HashMap hashMap = this.F1;
            if (isEmpty) {
                if (!hashMap.isEmpty()) {
                    hashMap.clear();
                    this.G1 = null;
                    mz4Var.b();
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList(hashMap.keySet());
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                Long l = (Long) obj;
                if (!hashSet.contains(l)) {
                    cp5 cp5Var = (cp5) hashMap.remove(l);
                    if (this.G1 == cp5Var) {
                        this.G1 = null;
                    }
                    mz4Var.c(cp5Var);
                }
            }
            ArrayList arrayList2 = this.l1;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                z55 z55Var = (z55) obj2;
                if (z55Var.d != null && hashSet.contains(Long.valueOf(z55Var.a)) && !hashMap.containsKey(Long.valueOf(z55Var.a))) {
                    cp5 cp5Var2 = new cp5(getContext(), z55Var.d, null, false, this.K0);
                    cp5Var2.setOnClickListener(new pk3(this, (byte) 27));
                    hashMap.put(Long.valueOf(z55Var.a), cp5Var2);
                    mz4Var.a(cp5Var2);
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        me meVar = this.K1;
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
        viewGroup.setBackground(new ms5(this, (byte) 3));
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final boolean z0() {
        HashSet hashSet = this.n1;
        byte b = this.k1;
        if (b == 0) {
            if (b == 0 && hashSet.isEmpty() && !this.T1) {
                return true;
            }
            return false;
        }
        ArrayList arrayList = this.m1;
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!hashSet.contains(Long.valueOf(((z55) obj).a))) {
                return false;
            }
        }
        return true;
    }
}
