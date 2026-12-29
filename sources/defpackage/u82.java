package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class u82 extends k22 implements rle, ax7, lc4 {
    public final fo0 M;
    public final FrameLayout N;
    public final ov O;
    public final y32 P;
    public final HashSet Q;
    public final r82 R;
    public final s82 S;
    public final h64 T;
    public final o22 U;
    public final u22 V;

    public u82(w22 w22Var, ule uleVar, Context context) {
        super(w22Var, uleVar, context);
        this.M = new fo0(0, this, i63.h, 380L, false);
        this.Q = new HashSet();
        this.S = new s82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        o22 o22Var = new o22(this.d, uleVar, context);
        this.U = o22Var;
        u22 u22Var = new u22(context, this.d, new md1(o22Var, (byte) 21));
        this.V = u22Var;
        o22Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        u uVar = new u(this, (byte) 12);
        l7 l7Var = o22Var.r;
        l7Var.addTextChangedListener(uVar);
        l7Var.setHint(fj6.M0(2131752599, null));
        frameLayout.addView(u22Var, euh.g());
        FrameLayout.LayoutParams d = euh.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(o22Var, d);
        h64 h64Var = new h64(context, uleVar);
        this.T = h64Var;
        h64Var.c();
        addView(h64Var, euh.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ov ovVar = new ov(this, context, uleVar, (byte) 11);
        this.O = ovVar;
        ovVar.z1();
        setBlur3Capture(ovVar);
        this.r = true;
        this.n = true;
        ex7.e().h(ovVar, ex7.r4, new ng2(this, (byte) 19));
        ovVar.setClipToPadding(false);
        getContext();
        y32 y32Var = new y32(this, nm.M(9.0f), ovVar, (byte) 4);
        this.P = y32Var;
        ovVar.setLayoutManager(y32Var);
        y32Var.P = false;
        ovVar.setHorizontalScrollBarEnabled(false);
        ovVar.setVerticalScrollBarEnabled(false);
        ovVar.setClipToPadding(false);
        addView(ovVar, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        r82 r82Var = new r82(this, context);
        this.R = r82Var;
        ovVar.setAdapter(r82Var);
        ane.l(ovVar, 21, yle.u5, uleVar);
        ovVar.setOnItemClickListener(new t(this, (byte) 10));
        ovVar.setOnScrollListener(new x(this, (byte) 24));
        FrameLayout.LayoutParams e = euh.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        e0();
    }

    public int getCurrentTop() {
        ov ovVar = this.O;
        if (ovVar.getChildCount() != 0) {
            int i = 0;
            View childAt = ovVar.getChildAt(0);
            mg9 mg9Var = (mg9) ovVar.J(childAt);
            if (mg9Var != null) {
                int paddingTop = ovVar.getPaddingTop();
                if (mg9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            this.V.setFadeAlpha(f);
        }
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        if (w22Var.B2.J() > nm.M(20.0f)) {
            i3 = nm.M(8.0f);
            w22Var.M = false;
        } else {
            if (w22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            w22Var.M = true;
        }
        this.O.y1(0, i3 + w22Var.W.c, 0, this.f);
    }

    @Override
    public final void T(k22 k22Var) {
        this.P.g1(0, 0);
    }

    @Override
    public final void W() {
        this.O.E0(0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.k5));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
    }

    public final void e0() {
        boolean z;
        int i = 0;
        if (this.O.getAdapter().b() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.T.setVisibility(i);
        f0();
    }

    public final void f0() {
        View childAt;
        h64 h64Var = this.T;
        if (h64Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        h64Var.setTranslationY((childAt.getTop() + (h64Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        ov ovVar = this.O;
        if (ovVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = ovVar.getChildAt(0);
        mg9 mg9Var = (mg9) ovVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - nm.M(8.0f);
        if (top > 0 && mg9Var != null && mg9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        fo0 fo0Var = this.M;
        if (top >= 0 && mg9Var != null && mg9Var.b() == 0) {
            fo0Var.a(false, true);
        } else {
            fo0Var.a(true, true);
            top = i;
        }
        this.N.setTranslationY(top);
        return nm.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return nm.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.O.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return 0;
    }

    @Override
    public ArrayList<cne> getThemeDescriptions() {
        ArrayList<cne> arrayList = new ArrayList<>();
        arrayList.add(new cne(this.T, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        arrayList.add(new cne(this.T, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        int i = yle.k5;
        arrayList.add(new cne(this.O, 0, new Class[]{t82.class}, new String[]{"nameTextView"}, (Drawable[]) null, (bne) null, i));
        return arrayList;
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.T);
        super.j(arrayList);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        f0();
    }

    @Override
    public final boolean s() {
        if (this.U.h()) {
            return true;
        }
        return false;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(kn0 kn0Var) {
        o22 o22Var = this.U;
        if (o22Var != null) {
            o22Var.setupBlurredBackground(kn0Var.c(o22Var, awg.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void V(float f, int i) {
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
