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
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class g05 extends vy0 {
    public static final Object M1 = new Object();
    public final View A1;
    public final int B1;
    public final int C1;
    public final kd D1;
    public final LinearLayout E1;
    public final ra6 F1;
    public final GradientDrawable G1;
    public int H1;
    public float I1;
    public boolean J1;
    public boolean K1;
    public ValueAnimator L1;
    public final byte h1;
    public final ArrayList i1;
    public final ArrayList j1;
    public final HashSet k1;
    public aq1 l1;
    public int m1;
    public String n1;
    public final HashSet o1;
    public final cv p1;
    public final wy0 q1;
    public final TextView r1;
    public final TextView s1;
    public String t1;
    public boolean u1;
    public int v1;
    public final int w1;
    public final int x1;
    public final int y1;
    public final l61 z1;

    public g05(Activity activity, int i, String str, String str2, HashSet hashSet, final glc glcVar, iwb iwbVar) {
        super(1, iwbVar, (Context) activity, true);
        int i2;
        this.i1 = new ArrayList();
        this.j1 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        this.k1 = hashSet2;
        this.m1 = Integer.MAX_VALUE;
        this.o1 = new HashSet();
        this.t1 = "";
        this.u1 = false;
        this.v1 = 0;
        int M = bm.M(72.0f);
        this.B1 = M;
        int M2 = bm.M(99.0f);
        this.C1 = M2;
        this.H1 = bm.M(72.0f);
        this.h1 = i;
        hashSet2.addAll(hashSet);
        int w0 = nwb.w0(nwb.G6, iwbVar);
        this.w1 = w0;
        int i3 = nwb.y6;
        int w02 = nwb.w0(i3, iwbVar);
        this.x1 = w02;
        int w03 = nwb.w0(nwb.d6, iwbVar);
        this.y1 = w03;
        this.t0 = false;
        this.u0 = false;
        this.O0 = true;
        H(w03);
        kd kdVar = new kd((byte) 23, activity, this);
        this.D1 = kdVar;
        LinearLayout l = lu2.l(activity, 1);
        this.E1 = l;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i4 = nwb.h5;
        this.G1 = new GradientDrawable(orientation, new int[]{nwb.w0(i4, this.H0), nwb.w0(i4, this.H0) & 16777215});
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setTextColor(w0);
        textView.setText(str);
        frameLayout.addView(textView, k1f.d(-2, -2.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setTextColor(w0);
        textView2.setGravity(17);
        textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        textView2.setText(kh6.M0(2131745781, null));
        int M3 = bm.M(14.0f);
        int r1 = nwb.r1(0.06f, w0);
        int r12 = nwb.r1(0.12f, w0);
        textView2.setBackground(nwb.i0(M3, M3, M3, M3, r1, r12, r12));
        w7f.a(textView2);
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final g05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                glc glcVar2 = glcVar;
                g05 g05Var = this.b;
                switch (b) {
                    case 0:
                        g05Var.k1.clear();
                        g05Var.C0();
                        glcVar2.a(new HashSet());
                        g05Var.dismiss();
                        return;
                    default:
                        glcVar2.a(new HashSet(g05Var.k1));
                        g05Var.dismiss();
                        return;
                }
            }
        });
        frameLayout.addView(textView2, k1f.d(-2, 28.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        l.addView(frameLayout, k1f.o(-1, 56));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(nwb.b0(bm.M(20.0f), nwb.r1(0.06f, w0)));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232531);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(nwb.w0(i3, iwbVar), PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(imageView, k1f.d(24, 24.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 14.0f);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setTextColor(w0);
        editTextBoldCursor.setHintTextColor(nwb.w0(i3, iwbVar));
        editTextBoldCursor.setHint(str2);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorColor(nwb.w0(nwb.Di, iwbVar));
        editTextBoldCursor.setCursorSize(bm.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 25));
        frameLayout2.addView(editTextBoldCursor, k1f.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        l.addView(frameLayout2, k1f.k(14.0f, 0.0f, 14.0f, 3.0f, -1, 40));
        cv cvVar = new cv(this, activity, iwbVar, (byte) 23);
        this.p1 = cvVar;
        ra6 ra6Var = new ra6();
        this.F1 = ra6Var;
        cvVar.setLayoutManager(ra6Var);
        cvVar.setClipToPadding(false);
        cvVar.setOverScrollMode(2);
        cvVar.setPadding(0, M + M2, 0, bm.M(76.0f));
        wy0 wy0Var = new wy0(this, (byte) 4);
        this.q1 = wy0Var;
        cvVar.setAdapter(wy0Var);
        cvVar.setItemAnimator(new xz4(this));
        cvVar.j(new qq2(this, (byte) 14));
        cvVar.setOnItemClickListener(new lk4(this, (byte) 3));
        kdVar.addView(cvVar, k1f.c(-1.0f, -1));
        kdVar.addView(l, k1f.e(-1, -2, 48));
        l.setTranslationY(this.H1);
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(w02);
        textView3.setGravity(17);
        textView3.setText(kh6.M0(2131747837, null));
        textView3.setVisibility(8);
        kdVar.addView(textView3, k1f.d(-1, -2.0f, 48, 24.0f, 180.0f, 24.0f, 0.0f));
        textView3.setTranslationY(this.H1);
        View view = new View(activity);
        this.A1 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{w03 & 16777215, w03, w03}));
        kdVar.addView(view, k1f.e(-1, 84, 80));
        l61 l61Var = new l61(iwbVar, activity, true);
        l61Var.setRoundRadius(24);
        this.z1 = l61Var;
        l61Var.i(kh6.M0(2131749681, null), false, true);
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final g05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                glc glcVar2 = glcVar;
                g05 g05Var = this.b;
                switch (b) {
                    case 0:
                        g05Var.k1.clear();
                        g05Var.C0();
                        glcVar2.a(new HashSet());
                        g05Var.dismiss();
                        return;
                    default:
                        glcVar2.a(new HashSet(g05Var.k1));
                        g05Var.dismiss();
                        return;
                }
            }
        });
        kdVar.addView(l61Var, k1f.d(-1, 48.0f, 80, 14.0f, 0.0f, 14.0f, 14.0f));
        this.N = kdVar;
        if (hashSet2.isEmpty()) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        textView2.setVisibility(i2);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        int i;
        String str;
        ArrayList arrayList = this.j1;
        arrayList.clear();
        ArrayList arrayList2 = this.i1;
        int size = arrayList2.size();
        boolean z = false;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            c05 c05Var = (c05) obj;
            if (TextUtils.isEmpty(this.t1) || ((str = c05Var.b) != null && str.toLowerCase().contains(this.t1))) {
                arrayList.add(c05Var);
            }
        }
        if (B0() && (i = this.v1) != 0) {
            if (i == 1) {
                z = true;
            }
            this.u1 = z;
            Collections.sort(arrayList, new s01(this, (byte) 6));
        }
    }

    public final boolean B0() {
        byte b = this.h1;
        if (b == 0 || b == 1) {
            return true;
        }
        return false;
    }

    public final void C0() {
        int i;
        cv cvVar;
        HashSet hashSet = this.k1;
        if (hashSet.isEmpty()) {
            i = 4;
        } else {
            i = 0;
        }
        this.r1.setVisibility(i);
        int i2 = 0;
        while (true) {
            cvVar = this.p1;
            if (i2 >= cvVar.getChildCount()) {
                break;
            }
            View childAt = cvVar.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if ((childAt instanceof d05) && S > 0) {
                int i3 = S - 1;
                ArrayList arrayList = this.j1;
                if (i3 < arrayList.size()) {
                    ((d05) childAt).a.a(hashSet.contains(Long.valueOf(((c05) arrayList.get(i3)).a)), true);
                }
            }
            i2++;
        }
        for (int i4 = 0; i4 < cvVar.getChildCount(); i4++) {
            View childAt2 = cvVar.getChildAt(i4);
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

    public final void E0() {
        int i;
        View view;
        int i2;
        cv cvVar = this.p1;
        int childCount = cvVar.getChildCount();
        int i3 = this.B1;
        int i4 = 0;
        if (childCount > 0) {
            int i5 = 0;
            while (true) {
                if (i5 < childCount) {
                    view = cvVar.getChildAt(i5);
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
                i4 = Math.max(0, Math.min(i3, view.getTop() - this.C1));
                i2 = cvVar.getPaddingTop() - view.getTop();
            } else {
                i2 = 1073741823;
            }
            int i6 = i4;
            i4 = i2;
            i = i6;
        } else {
            i = i3;
        }
        float w = j07.w(i4 - i3, bm.M(14.0f), 1.0f, 0.0f);
        if (i != this.H1 || w != this.I1) {
            this.H1 = i;
            this.I1 = w;
            float f = i;
            this.E1.setTranslationY(f);
            this.s1.setTranslationY(f);
            this.D1.invalidate();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setBackground(new xl5(this, (byte) 3));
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
        this.s1.setVisibility(i);
        this.q1.f();
    }
}
