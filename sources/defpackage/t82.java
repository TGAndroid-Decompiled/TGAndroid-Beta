package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class t82 extends k22 implements ptb, as7, ta4 {
    public final cn0 J;
    public final FrameLayout K;
    public final ru L;
    public final y32 M;
    public final HashSet N;
    public final q82 O;
    public final r82 P;
    public final e54 Q;
    public final o22 R;
    public final u22 S;

    public t82(w22 w22Var, stb stbVar, Context context) {
        super(w22Var, stbVar, context);
        this.J = new cn0(0, this, j63.h, 380L, false);
        this.N = new HashSet();
        this.P = new r82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        o22 o22Var = new o22(this.d, stbVar, context);
        this.R = o22Var;
        u22 u22Var = new u22(context, this.d, new re1(o22Var, (byte) 20));
        this.S = u22Var;
        o22Var.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        b7 b7Var = new b7(this, (byte) 9);
        l7 l7Var = o22Var.r;
        l7Var.addTextChangedListener(b7Var);
        l7Var.setHint(pf6.M0(2131752629, null));
        frameLayout.addView(u22Var, tye.g());
        FrameLayout.LayoutParams d = tye.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(o22Var, d);
        e54 e54Var = new e54(context, stbVar);
        this.Q = e54Var;
        e54Var.c();
        addView(e54Var, tye.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ru ruVar = new ru(this, context, stbVar, (byte) 11);
        this.L = ruVar;
        ruVar.y1();
        setBlur3Capture(ruVar);
        this.r = true;
        this.n = true;
        es7.e().h(ruVar, es7.l4, new jg2(this, (byte) 19));
        ruVar.setClipToPadding(false);
        getContext();
        y32 y32Var = new y32(this, ol.M(9.0f), ruVar, (byte) 4);
        this.M = y32Var;
        ruVar.setLayoutManager(y32Var);
        y32Var.P = false;
        ruVar.setHorizontalScrollBarEnabled(false);
        ruVar.setVerticalScrollBarEnabled(false);
        ruVar.setClipToPadding(false);
        addView(ruVar, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        q82 q82Var = new q82(this, context);
        this.O = q82Var;
        ruVar.setAdapter(q82Var);
        vub.l(ruVar, 21, xtb.A5, stbVar);
        ruVar.setOnItemClickListener(new u(this, (byte) 9));
        ruVar.setOnScrollListener(new y(this, (byte) 23));
        FrameLayout.LayoutParams e = tye.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        d0();
    }

    public static int c0(t82 t82Var) {
        return t82Var.getCurrentTop();
    }

    public int getCurrentTop() {
        ru ruVar = this.L;
        if (ruVar.getChildCount() != 0) {
            int i = 0;
            View childAt = ruVar.getChildAt(0);
            wb9 wb9Var = (wb9) ruVar.H(childAt);
            if (wb9Var != null) {
                int paddingTop = ruVar.getPaddingTop();
                if (wb9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            this.S.setFadeAlpha(f);
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        if (w22Var.y2.R() > ol.M(20.0f)) {
            i3 = ol.M(8.0f);
            w22Var.J = false;
        } else {
            if (w22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            w22Var.J = true;
        }
        this.L.x1(0, i3 + w22Var.T.c, 0, this.f);
    }

    @Override
    public final void T(k22 k22Var) {
        this.M.g1(0, 0);
    }

    @Override
    public final void V() {
        this.L.C0(0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.q5));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
    }

    public final void d0() {
        boolean z;
        int i = 0;
        if (this.L.getAdapter().b() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.Q.setVisibility(i);
        e0();
    }

    public final void e0() {
        View childAt;
        e54 e54Var = this.Q;
        if (e54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        e54Var.setTranslationY((childAt.getTop() + (e54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        ru ruVar = this.L;
        if (ruVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = ruVar.getChildAt(0);
        wb9 wb9Var = (wb9) ruVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - ol.M(8.0f);
        if (top > 0 && wb9Var != null && wb9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        cn0 cn0Var = this.J;
        if (top >= 0 && wb9Var != null && wb9Var.b() == 0) {
            cn0Var.a(false, true);
        } else {
            cn0Var.a(true, true);
            top = i;
        }
        this.K.setTranslationY(top);
        return ol.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return ol.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.L.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return 0;
    }

    @Override
    public ArrayList<xub> getThemeDescriptions() {
        ArrayList<xub> arrayList = new ArrayList<>();
        arrayList.add(new xub(this.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.c7));
        arrayList.add(new xub(this.Q, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.h6));
        int i = xtb.q5;
        arrayList.add(new xub(this.L, 0, new Class[]{s82.class}, new String[]{"nameTextView"}, (Drawable[]) null, (wub) null, i));
        return arrayList;
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.Q);
        super.j(arrayList);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e0();
    }

    @Override
    public final boolean r() {
        if (this.R.h()) {
            return true;
        }
        return false;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(im0 im0Var) {
        o22 o22Var = this.R;
        if (o22Var != null) {
            o22Var.setupBlurredBackground(im0Var.c(o22Var, i0e.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void G(float f, int i) {
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
