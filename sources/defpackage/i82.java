package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class i82 extends g22 implements tqb, kp7, v94 {
    public final g82 E;
    public final g44 F;
    public final k22 G;
    public final fn0 n;
    public final FrameLayout r;
    public final fv s;
    public final r32 w;
    public final HashSet x;
    public final f82 y;

    public i82(o22 o22Var, wqb wqbVar, Context context) {
        super(o22Var, wqbVar, context);
        this.n = new fn0(0, this, r53.h, 380L, false);
        this.x = new HashSet();
        this.E = new g82(this, context);
        n22 n22Var = new n22(brb.d6, wqbVar, context);
        n22Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        k22 k22Var = new k22(this.b, wqbVar, context);
        this.G = k22Var;
        k22Var.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        b7 b7Var = new b7(this, (byte) 10);
        l7 l7Var = k22Var.r;
        l7Var.addTextChangedListener(b7Var);
        l7Var.setHint(nd6.M0(2131752605, null));
        frameLayout.addView(n22Var, dve.g());
        FrameLayout.LayoutParams d = dve.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += hm.m;
        frameLayout.addView(k22Var, d);
        g44 g44Var = new g44(context, wqbVar);
        this.F = g44Var;
        g44Var.c();
        addView(g44Var, dve.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        fv fvVar = new fv(this, context, wqbVar, (byte) 11);
        this.s = fvVar;
        fvVar.t1();
        setBlur3Capture(fvVar);
        this.d = fvVar;
        this.h = true;
        this.f = true;
        op7.e().h(fvVar, op7.l4, new zf2(this, (byte) 19));
        fvVar.setClipToPadding(false);
        getContext();
        r32 r32Var = new r32(this, hm.L(9.0f), fvVar, (byte) 4);
        this.w = r32Var;
        fvVar.setLayoutManager(r32Var);
        r32Var.P = false;
        fvVar.setHorizontalScrollBarEnabled(false);
        fvVar.setVerticalScrollBarEnabled(false);
        fvVar.setClipToPadding(false);
        addView(fvVar, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        f82 f82Var = new f82(this, context);
        this.y = f82Var;
        fvVar.setAdapter(f82Var);
        asb.l(fvVar, 21, brb.A5, wqbVar);
        fvVar.setOnItemClickListener(new u(this, (byte) 10));
        fvVar.setOnScrollListener(new y(this, (byte) 23));
        FrameLayout.LayoutParams e = dve.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += hm.m;
        addView(frameLayout, e);
        P();
    }

    public static int O(i82 i82Var) {
        return i82Var.getCurrentTop();
    }

    public int getCurrentTop() {
        fv fvVar = this.s;
        if (fvVar.getChildCount() != 0) {
            int i = 0;
            View childAt = fvVar.getChildAt(0);
            e99 e99Var = (e99) fvVar.H(childAt);
            if (e99Var != null) {
                int paddingTop = fvVar.getPaddingTop();
                if (e99Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void C(int i, int i2) {
        int i3;
        o22 o22Var = this.b;
        if (o22Var.o3.Q() > hm.L(20.0f)) {
            i3 = hm.L(8.0f);
            o22Var.r0 = false;
        } else {
            if (!hm.O1()) {
                Point point = hm.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    o22Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            o22Var.r0 = true;
        }
        this.s.s1(0, i3 + hm.m, 0, this.e);
    }

    @Override
    public final void H(g22 g22Var) {
        this.w.g1(0, 0);
    }

    @Override
    public final void J() {
        this.s.A0(0);
    }

    public final void P() {
        boolean z;
        int i = 0;
        if (this.s.getAdapter().b() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.F.setVisibility(i);
        Q();
    }

    public final void Q() {
        View childAt;
        g44 g44Var = this.F;
        if (g44Var.getVisibility() != 0 || (childAt = this.s.getChildAt(0)) == null) {
            return;
        }
        g44Var.setTranslationY((childAt.getTop() + (g44Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.q5));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        fv fvVar = this.s;
        if (fvVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = fvVar.getChildAt(0);
        e99 e99Var = (e99) fvVar.H(childAt);
        int top = (childAt.getTop() - hm.m) - hm.L(8.0f);
        if (top > 0 && e99Var != null && e99Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        fn0 fn0Var = this.n;
        if (top >= 0 && e99Var != null && e99Var.b() == 0) {
            fn0Var.a(false, true);
        } else {
            fn0Var.a(true, true);
            top = i;
        }
        this.r.setTranslationY(top);
        return hm.L(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return hm.L(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.s.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return 0;
    }

    @Override
    public ArrayList<csb> getThemeDescriptions() {
        ArrayList<csb> arrayList = new ArrayList<>();
        arrayList.add(new csb(this.F, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
        arrayList.add(new csb(this.F, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h6));
        int i = brb.q5;
        arrayList.add(new csb(this.s, 0, new Class[]{h82.class}, new String[]{"nameTextView"}, (Drawable[]) null, (bsb) null, i));
        return arrayList;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Q();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    public void setupBlurredSearchField(lm0 lm0Var) {
        k22 k22Var = this.G;
        if (k22Var != null) {
            k22Var.setupBlurredBackground(lm0Var.c(k22Var, swd.a(this.a), false));
        }
    }

    @Override
    public final void p() {
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void X(float f, int i) {
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
    }
}
