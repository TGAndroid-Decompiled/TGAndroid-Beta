package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class a92 extends p22 implements vxb, nv7, pb4 {
    public final on0 J;
    public final FrameLayout K;
    public final cv L;
    public final d42 M;
    public final HashSet N;
    public final x82 O;
    public final y82 P;
    public final b64 Q;
    public final t22 R;
    public final z22 S;

    public a92(b32 b32Var, yxb yxbVar, Context context) {
        super(b32Var, yxbVar, context);
        this.J = new on0(0, this, f73.h, 380L, false);
        this.N = new HashSet();
        this.P = new y82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        t22 t22Var = new t22(this.d, yxbVar, context);
        this.R = t22Var;
        z22 z22Var = new z22(context, this.d, new ff1(t22Var, (byte) 19));
        this.S = z22Var;
        t22Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        d7 d7Var = new d7(this, (byte) 8);
        n7 n7Var = t22Var.r;
        n7Var.addTextChangedListener(d7Var);
        n7Var.setHint(hi6.M0(2131752631, null));
        frameLayout.addView(z22Var, h3f.g());
        FrameLayout.LayoutParams d = h3f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(t22Var, d);
        b64 b64Var = new b64(context, yxbVar);
        this.Q = b64Var;
        b64Var.c();
        addView(b64Var, h3f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cv cvVar = new cv(this, context, yxbVar, (byte) 12);
        this.L = cvVar;
        cvVar.y1();
        setBlur3Capture(cvVar);
        this.r = true;
        this.n = true;
        rv7.e().h(cvVar, rv7.n4, new ah2(this, (byte) 20));
        cvVar.setClipToPadding(false);
        getContext();
        d42 d42Var = new d42(this, bm.M(9.0f), cvVar, (byte) 4);
        this.M = d42Var;
        cvVar.setLayoutManager(d42Var);
        d42Var.P = false;
        cvVar.setHorizontalScrollBarEnabled(false);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.setClipToPadding(false);
        addView(cvVar, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        x82 x82Var = new x82(this, context);
        this.O = x82Var;
        cvVar.setAdapter(x82Var);
        ezb.l(cvVar, 21, cyb.u5, yxbVar);
        cvVar.setOnItemClickListener(new u(this, (byte) 9));
        cvVar.setOnScrollListener(new y(this, (byte) 23));
        FrameLayout.LayoutParams e = h3f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        e0();
    }

    public static int d0(a92 a92Var) {
        return a92Var.getCurrentTop();
    }

    public int getCurrentTop() {
        cv cvVar = this.L;
        if (cvVar.getChildCount() != 0) {
            int i = 0;
            View childAt = cvVar.getChildAt(0);
            nf9 nf9Var = (nf9) cvVar.I(childAt);
            if (nf9Var != null) {
                int paddingTop = cvVar.getPaddingTop();
                if (nf9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void O(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        if (b32Var.y2.J() > bm.M(20.0f)) {
            i3 = bm.M(8.0f);
            b32Var.J = false;
        } else {
            if (b32Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            b32Var.J = true;
        }
        this.L.x1(0, i3 + b32Var.T.c, 0, this.f);
    }

    @Override
    public final void U(p22 p22Var) {
        this.M.g1(0, 0);
    }

    @Override
    public final void W() {
        this.L.D0(0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.O7));
        hashSet.add(Integer.valueOf(cyb.N7));
        hashSet.add(Integer.valueOf(cyb.M7));
        hashSet.add(Integer.valueOf(cyb.L7));
        hashSet.add(Integer.valueOf(cyb.K7));
        hashSet.add(Integer.valueOf(cyb.J7));
        hashSet.add(Integer.valueOf(cyb.I7));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.k5));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
    }

    public final void e0() {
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
        f0();
    }

    public final void f0() {
        View childAt;
        b64 b64Var = this.Q;
        if (b64Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        b64Var.setTranslationY((childAt.getTop() + (b64Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        cv cvVar = this.L;
        if (cvVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = cvVar.getChildAt(0);
        nf9 nf9Var = (nf9) cvVar.I(childAt);
        int top = (childAt.getTop() - this.d.T.c) - bm.M(8.0f);
        if (top > 0 && nf9Var != null && nf9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        on0 on0Var = this.J;
        if (top >= 0 && nf9Var != null && nf9Var.b() == 0) {
            on0Var.a(false, true);
        } else {
            on0Var.a(true, true);
            top = i;
        }
        this.K.setTranslationY(top);
        return bm.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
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
    public ArrayList<gzb> getThemeDescriptions() {
        ArrayList<gzb> arrayList = new ArrayList<>();
        arrayList.add(new gzb(this.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.W6));
        arrayList.add(new gzb(this.Q, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.b6));
        int i = cyb.k5;
        arrayList.add(new gzb(this.L, 0, new Class[]{z82.class}, new String[]{"nameTextView"}, (Drawable[]) null, (fzb) null, i));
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
        f0();
    }

    @Override
    public final boolean s() {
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

    public void setupBlurredSearchField(tm0 tm0Var) {
        t22 t22Var = this.R;
        if (t22Var != null) {
            t22Var.setupBlurredBackground(tm0Var.c(t22Var, q4e.a(this.c), false));
        }
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        if (i == 0) {
            this.S.setFadeAlpha(f);
        }
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void E(float f, int i) {
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
