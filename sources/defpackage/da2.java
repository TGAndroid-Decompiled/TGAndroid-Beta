package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class da2 extends r32 implements c6c, r18, df4 {
    public final fo0 M;
    public final FrameLayout N;
    public final ev O;
    public final f52 P;
    public final HashSet Q;
    public final aa2 R;
    public final ba2 S;
    public final v84 T;
    public final v32 U;
    public final b42 V;

    public da2(d42 d42Var, f6c f6cVar, Context context) {
        super(d42Var, f6cVar, context);
        this.M = new fo0(0, this, i83.h, 380L, false);
        this.Q = new HashSet();
        this.S = new ba2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        v32 v32Var = new v32(this.d, f6cVar, context);
        this.U = v32Var;
        b42 b42Var = new b42(context, this.d, new wf1(v32Var, (byte) 19));
        this.V = b42Var;
        v32Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        d7 d7Var = new d7(this, (byte) 8);
        n7 n7Var = v32Var.r;
        n7Var.addTextChangedListener(d7Var);
        n7Var.setHint(on6.M0(2131752631, null));
        frameLayout.addView(b42Var, zdf.g());
        FrameLayout.LayoutParams d = zdf.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(v32Var, d);
        v84 v84Var = new v84(context, f6cVar);
        this.T = v84Var;
        v84Var.c();
        addView(v84Var, zdf.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ev evVar = new ev(this, context, f6cVar, (byte) 11);
        this.O = evVar;
        evVar.y1();
        setBlur3Capture(evVar);
        this.r = true;
        this.n = true;
        v18.e().h(evVar, v18.n4, new di2(this, (byte) 19));
        evVar.setClipToPadding(false);
        getContext();
        f52 f52Var = new f52(this, cm.M(9.0f), evVar, (byte) 4);
        this.P = f52Var;
        evVar.setLayoutManager(f52Var);
        f52Var.P = false;
        evVar.setHorizontalScrollBarEnabled(false);
        evVar.setVerticalScrollBarEnabled(false);
        evVar.setClipToPadding(false);
        addView(evVar, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        aa2 aa2Var = new aa2(this, context);
        this.R = aa2Var;
        evVar.setAdapter(aa2Var);
        m7c.l(evVar, 21, j6c.u5, f6cVar);
        evVar.setOnItemClickListener(new t(this, (byte) 9));
        evVar.setOnScrollListener(new x(this, (byte) 23));
        FrameLayout.LayoutParams e = zdf.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        d0();
    }

    public static int c0(da2 da2Var) {
        return da2Var.getCurrentTop();
    }

    public int getCurrentTop() {
        ev evVar = this.O;
        if (evVar.getChildCount() != 0) {
            int i = 0;
            View childAt = evVar.getChildAt(0);
            lm9 lm9Var = (lm9) evVar.J(childAt);
            if (lm9Var != null) {
                int paddingTop = evVar.getPaddingTop();
                if (lm9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            this.V.setFadeAlpha(f);
        }
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        d42 d42Var = this.d;
        if (d42Var.B2.J() > cm.M(20.0f)) {
            i3 = cm.M(8.0f);
            d42Var.M = false;
        } else {
            if (d42Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            d42Var.M = true;
        }
        this.O.x1(0, i3 + d42Var.W.c, 0, this.f);
    }

    @Override
    public final void T(r32 r32Var) {
        this.P.g1(0, 0);
    }

    @Override
    public final void V() {
        this.O.E0(0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.k5));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
    }

    public final void d0() {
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
        e0();
    }

    public final void e0() {
        View childAt;
        v84 v84Var = this.T;
        if (v84Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        v84Var.setTranslationY((childAt.getTop() + (v84Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        ev evVar = this.O;
        if (evVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = evVar.getChildAt(0);
        lm9 lm9Var = (lm9) evVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - cm.M(8.0f);
        if (top > 0 && lm9Var != null && lm9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        fo0 fo0Var = this.M;
        if (top >= 0 && lm9Var != null && lm9Var.b() == 0) {
            fo0Var.a(false, true);
        } else {
            fo0Var.a(true, true);
            top = i;
        }
        this.N.setTranslationY(top);
        return cm.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return cm.M(4.0f) + getListTopPadding();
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
    public ArrayList<o7c> getThemeDescriptions() {
        ArrayList<o7c> arrayList = new ArrayList<>();
        arrayList.add(new o7c(this.T, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        arrayList.add(new o7c(this.T, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b6));
        int i = j6c.k5;
        arrayList.add(new o7c(this.O, 0, new Class[]{ca2.class}, new String[]{"nameTextView"}, (Drawable[]) null, (n7c) null, i));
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
        e0();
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

    public void setupBlurredSearchField(jn0 jn0Var) {
        v32 v32Var = this.U;
        if (v32Var != null) {
            v32Var.setupBlurredBackground(jn0Var.c(v32Var, pfe.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void z0(float f, int i) {
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
