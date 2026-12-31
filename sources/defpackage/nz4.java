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
public final class nz4 extends sy0 {
    public static final int U1 = 0;
    public final k61 A1;
    public final View B1;
    public final int C1;
    public final int D1;
    public final zs4 E1;
    public final HashMap F1;
    public sg5 G1;
    public int H1;
    public int I1;
    public ValueAnimator J1;
    public final ke K1;
    public final LinearLayout L1;
    public final l86 M1;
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
    public final pv q1;
    public final xc r1;
    public final TextView s1;
    public final TextView t1;
    public String u1;
    public boolean v1;
    public int w1;
    public final int x1;
    public final int y1;
    public final int z1;

    public nz4(Activity activity, int i, String str, String str2, HashSet hashSet, final yjf yjfVar, wue wueVar) {
        super(1, wueVar, (Context) activity, true);
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        this.n1 = hashSet2;
        this.o1 = Integer.MAX_VALUE;
        this.u1 = "";
        this.v1 = false;
        this.w1 = 0;
        int M = pm.M(72.0f);
        this.C1 = M;
        this.D1 = pm.M(99.0f);
        this.F1 = new HashMap();
        this.O1 = pm.M(72.0f);
        this.k1 = i;
        hashSet2.addAll(hashSet);
        int u0 = ave.u0(ave.A6, wueVar);
        this.x1 = u0;
        int i2 = ave.s6;
        int u02 = ave.u0(i2, wueVar);
        this.y1 = u02;
        int u03 = ave.u0(ave.X5, wueVar);
        this.z1 = u03;
        this.w0 = false;
        this.x0 = false;
        this.R0 = true;
        E(u03);
        ke keVar = new ke((byte) 24, activity, this);
        this.K1 = keVar;
        LinearLayout n = of4.n(activity, 1);
        this.L1 = n;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = ave.b5;
        this.N1 = new GradientDrawable(orientation, new int[]{ave.u0(i3, this.K0), ave.u0(i3, this.K0) & 16777215});
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setTextColor(u0);
        textView.setText(str);
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.s1 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setTextColor(u0);
        textView2.setGravity(17);
        textView2.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        textView2.setText(rf6.M0(2131745646, null));
        int M2 = pm.M(14.0f);
        int q1 = ave.q1(0.06f, u0);
        int q12 = ave.q1(0.12f, u0);
        textView2.setBackground(ave.h0(M2, M2, M2, M2, q1, q12, q12));
        u8i.a(textView2);
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final nz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                yjf yjfVar2 = yjfVar;
                nz4 nz4Var = this.b;
                switch (b) {
                    case 0:
                        nz4Var.T1 = false;
                        nz4Var.n1.clear();
                        nz4Var.B0();
                        yjfVar2.a(new HashSet());
                        nz4Var.dismiss();
                        return;
                    default:
                        yjfVar2.a(new HashSet(nz4Var.n1));
                        nz4Var.dismiss();
                        return;
                }
            }
        });
        frameLayout.addView(textView2, g2i.d(-2, 28.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        n.addView(frameLayout, g2i.o(-1, 56));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(ave.Z(pm.M(20.0f), ave.q1(0.06f, u0)));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232536);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(ave.u0(i2, wueVar), PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(imageView, g2i.d(24, 24.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 14.0f);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintTextColor(ave.u0(i2, wueVar));
        editTextBoldCursor.setHint(str2);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorColor(ave.u0(ave.xi, wueVar));
        editTextBoldCursor.setCursorSize(pm.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new ez4(this, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, g2i.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        n.addView(frameLayout2, g2i.k(14.0f, 0.0f, 14.0f, 3.0f, -1, 40));
        pv pvVar = new pv(this, activity, wueVar, (byte) 23);
        this.q1 = pvVar;
        l86 l86Var = new l86();
        this.M1 = l86Var;
        pvVar.setLayoutManager(l86Var);
        pvVar.setClipToPadding(false);
        pvVar.setOverScrollMode(2);
        pvVar.setPadding(0, A0() + M, 0, pm.M(76.0f));
        xc xcVar = new xc(this, (byte) 11);
        this.r1 = xcVar;
        pvVar.setAdapter(xcVar);
        pvVar.setItemAnimator(new fz4(this));
        pvVar.l(new qo2(this, (byte) 16));
        pvVar.setOnItemClickListener(new si4(this, (byte) 4));
        keVar.addView(pvVar, g2i.c(-1.0f, -1));
        keVar.addView(n, g2i.e(-1, -2, 48));
        n.setTranslationY(this.O1);
        if (i == 0) {
            zs4 zs4Var = new zs4(activity, this.a);
            this.E1 = zs4Var;
            zs4Var.setOverScrollMode(2);
            zs4Var.setVerticalFadingEdgeEnabled(true);
            zs4Var.setFadingEdgeLength(pm.M(12.0f));
            zs4Var.setDelegate(new dz4(this, (byte) 0));
            zs4Var.setTranslationY(pm.M(96.0f) + this.O1);
            keVar.addView(zs4Var, g2i.d(-1, 144.0f, 48, 1.0f, 0.0f, 1.0f, 0.0f));
        }
        TextView textView3 = new TextView(activity);
        this.t1 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(u02);
        textView3.setGravity(17);
        textView3.setText(rf6.M0(2131747703, null));
        textView3.setVisibility(8);
        keVar.addView(textView3, g2i.d(-1, -2.0f, 48, 24.0f, 180.0f, 24.0f, 0.0f));
        textView3.setTranslationY(this.O1);
        View view = new View(activity);
        this.B1 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{u03 & 16777215, u03, u03}));
        keVar.addView(view, g2i.e(-1, 84, 80));
        k61 k61Var = new k61(wueVar, activity, true);
        k61Var.setRoundRadius(24);
        this.A1 = k61Var;
        k61Var.i(rf6.M0(2131749600, null), false, true);
        k61Var.setOnClickListener(new View.OnClickListener(this) {
            public final nz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                yjf yjfVar2 = yjfVar;
                nz4 nz4Var = this.b;
                switch (b) {
                    case 0:
                        nz4Var.T1 = false;
                        nz4Var.n1.clear();
                        nz4Var.B0();
                        yjfVar2.a(new HashSet());
                        nz4Var.dismiss();
                        return;
                    default:
                        yjfVar2.a(new HashSet(nz4Var.n1));
                        nz4Var.dismiss();
                        return;
                }
            }
        });
        keVar.addView(k61Var, g2i.d(-1, 48.0f, 80, 14.0f, 0.0f, 14.0f, 14.0f));
        keVar.setTag(2131296353, new pz(k61Var, (byte) 11));
        this.Q = keVar;
        E0(false);
    }

    public final int A0() {
        return this.D1 + this.H1;
    }

    public final void B0() {
        pv pvVar;
        boolean z;
        E0(true);
        H0();
        int i = 0;
        while (true) {
            pvVar = this.q1;
            if (i >= pvVar.getChildCount()) {
                break;
            }
            View childAt = pvVar.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if ((childAt instanceof lz4) && U > 0) {
                int i2 = U - 1;
                ArrayList arrayList = this.m1;
                if (i2 < arrayList.size()) {
                    gz4 gz4Var = ((lz4) childAt).a;
                    Long valueOf = Long.valueOf(((kz4) arrayList.get(i2)).a);
                    HashSet hashSet = this.n1;
                    if (!hashSet.contains(valueOf) && (this.k1 != 0 || !hashSet.isEmpty() || this.T1)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    gz4Var.a(z, true);
                }
            }
            i++;
        }
        for (int i3 = 0; i3 < pvVar.getChildCount(); i3++) {
            View childAt2 = pvVar.getChildAt(i3);
            if (childAt2 instanceof mz4) {
                ((mz4) childAt2).a.a(y0(), true);
            }
        }
    }

    public final void C0(ArrayList arrayList) {
        ArrayList arrayList2 = this.l1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((kz4) arrayList2.get(i)).j = i;
        }
        z0();
        H0();
        zs4 zs4Var = this.E1;
        if (zs4Var != null && !this.q1.isLaidOut()) {
            zs4Var.measure(qp8.g(2.0f, pm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(144.0f), 1073741824));
        }
    }

    public final void D0(int i) {
        int U;
        int top;
        int i2;
        int i3 = i - this.H1;
        if (i3 == 0) {
            return;
        }
        int A0 = A0() + this.O1;
        this.H1 = i;
        int A02 = A0() + this.C1;
        pv pvVar = this.q1;
        View childAt = pvVar.getChildAt(0);
        if (childAt == null) {
            top = 0;
            U = -1;
        } else {
            U = RecyclerView.U(childAt);
            top = childAt.getTop();
        }
        pvVar.setPadding(0, A02, 0, pvVar.getPaddingBottom());
        if (U != -1) {
            if (U == 0) {
                i2 = A0 - top;
            } else {
                i2 = 1073741823;
            }
            if (i2 > 0) {
                i3 = Math.min(0, i2 + i3);
            }
            this.M1.g1(U, (top + i3) - A02);
        }
        for (int i4 = 0; i4 < pvVar.getChildCount(); i4++) {
            if (pvVar.getChildAt(i4) instanceof jz4) {
                pvVar.getChildAt(i4).forceLayout();
            }
        }
        this.t1.setTranslationY(this.O1 + this.H1);
        this.K1.invalidate();
    }

    public final void E0(boolean z) {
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
            scaleX.scaleY(f4).setDuration(320L).setInterpolator(t43.h).start();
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
        int i;
        View view;
        int i2;
        pv pvVar = this.q1;
        int childCount = pvVar.getChildCount();
        int i3 = this.C1;
        int i4 = 0;
        if (childCount > 0) {
            int i5 = 0;
            while (true) {
                if (i5 < childCount) {
                    view = pvVar.getChildAt(i5);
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
                i4 = Math.max(0, Math.min(i3, view.getTop() - A0()));
                i2 = pvVar.getPaddingTop() - view.getTop();
            } else {
                i2 = 1073741823;
            }
            int i6 = i4;
            i4 = i2;
            i = i6;
        } else {
            i = i3;
        }
        float z = zo6.z(i4 - i3, pm.M(14.0f), 1.0f, 0.0f);
        if (i != this.O1 || z != this.P1) {
            this.O1 = i;
            this.P1 = z;
            this.L1.setTranslationY(i);
            this.t1.setTranslationY(this.H1 + i);
            zs4 zs4Var = this.E1;
            if (zs4Var != null) {
                zs4Var.setTranslationY(pm.M(96.0f) + i);
            }
            this.K1.invalidate();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    public final void H0() {
        zs4 zs4Var = this.E1;
        if (zs4Var != null) {
            HashSet hashSet = this.n1;
            boolean isEmpty = hashSet.isEmpty();
            HashMap hashMap = this.F1;
            if (isEmpty) {
                if (!hashMap.isEmpty()) {
                    hashMap.clear();
                    this.G1 = null;
                    zs4Var.b();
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
                    sg5 sg5Var = (sg5) hashMap.remove(l);
                    if (this.G1 == sg5Var) {
                        this.G1 = null;
                    }
                    zs4Var.c(sg5Var);
                }
            }
            ArrayList arrayList2 = this.l1;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                kz4 kz4Var = (kz4) obj2;
                if (kz4Var.d != null && hashSet.contains(Long.valueOf(kz4Var.a)) && !hashMap.containsKey(Long.valueOf(kz4Var.a))) {
                    sg5 sg5Var2 = new sg5(getContext(), kz4Var.d, null, false, this.K0);
                    sg5Var2.setOnClickListener(new dg3(this, (byte) 27));
                    hashMap.put(Long.valueOf(kz4Var.a), sg5Var2);
                    zs4Var.a(sg5Var2);
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        ke keVar = this.K1;
        if (keVar != null) {
            keVar.setTag(2131296353, null);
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
        viewGroup.setBackground(new vj5(this, (byte) 3));
    }

    public final boolean y0() {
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
            if (!hashSet.contains(Long.valueOf(((kz4) obj).a))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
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
            kz4 kz4Var = (kz4) obj;
            if (TextUtils.isEmpty(this.u1) || ((str = kz4Var.b) != null && str.toLowerCase().contains(this.u1))) {
                arrayList.add(kz4Var);
            }
        }
        if (this.k1 == 0 && (i = this.w1) != 0) {
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            this.v1 = z;
            Collections.sort(arrayList, new q01(this, (byte) 6));
        }
        this.t1.setVisibility((!arrayList.isEmpty() || arrayList2.isEmpty()) ? 8 : 8);
        this.r1.f();
    }
}
