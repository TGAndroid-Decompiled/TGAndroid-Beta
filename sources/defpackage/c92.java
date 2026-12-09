package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class c92 extends t22 implements fwb, zu7, ab4 {
    public final nn0 J;
    public final FrameLayout K;
    public final cv L;
    public final h42 M;
    public final HashSet N;
    public final z82 O;
    public final a92 P;
    public final n54 Q;
    public final x22 R;
    public final d32 S;

    public c92(f32 f32Var, iwb iwbVar, Context context) {
        super(f32Var, iwbVar, context);
        this.J = new nn0(0, this, t63.h, 380L, false);
        this.N = new HashSet();
        this.P = new a92(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        x22 x22Var = new x22(this.d, iwbVar, context);
        this.R = x22Var;
        d32 d32Var = new d32(context, this.d, new cf1(x22Var, (byte) 20));
        this.S = d32Var;
        x22Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        d7 d7Var = new d7(this, (byte) 9);
        n7 n7Var = x22Var.r;
        n7Var.addTextChangedListener(d7Var);
        n7Var.setHint(kh6.M0(2131752630, null));
        frameLayout.addView(d32Var, k1f.g());
        FrameLayout.LayoutParams d = k1f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(x22Var, d);
        n54 n54Var = new n54(context, iwbVar);
        this.Q = n54Var;
        n54Var.c();
        addView(n54Var, k1f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cv cvVar = new cv(this, context, iwbVar, (byte) 11);
        this.L = cvVar;
        cvVar.y1();
        setBlur3Capture(cvVar);
        this.r = true;
        this.n = true;
        dv7.e().h(cvVar, dv7.n4, new sg2(this, (byte) 19));
        cvVar.setClipToPadding(false);
        getContext();
        h42 h42Var = new h42(this, bm.M(9.0f), cvVar, (byte) 4);
        this.M = h42Var;
        cvVar.setLayoutManager(h42Var);
        h42Var.P = false;
        cvVar.setHorizontalScrollBarEnabled(false);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.setClipToPadding(false);
        addView(cvVar, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        z82 z82Var = new z82(this, context);
        this.O = z82Var;
        cvVar.setAdapter(z82Var);
        lxb.l(cvVar, 21, nwb.A5, iwbVar);
        cvVar.setOnItemClickListener(new u(this, (byte) 9));
        cvVar.setOnScrollListener(new y(this, (byte) 23));
        FrameLayout.LayoutParams e = k1f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        d0();
    }

    public static int c0(c92 c92Var) {
        return c92Var.getCurrentTop();
    }

    public int getCurrentTop() {
        cv cvVar = this.L;
        if (cvVar.getChildCount() != 0) {
            int i = 0;
            View childAt = cvVar.getChildAt(0);
            re9 re9Var = (re9) cvVar.H(childAt);
            if (re9Var != null) {
                int paddingTop = cvVar.getPaddingTop();
                if (re9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        f32 f32Var = this.d;
        if (f32Var.y2.J() > bm.M(20.0f)) {
            i3 = bm.M(8.0f);
            f32Var.J = false;
        } else {
            if (f32Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            f32Var.J = true;
        }
        this.L.x1(0, i3 + f32Var.T.c, 0, this.f);
    }

    @Override
    public final void T(t22 t22Var) {
        this.M.g1(0, 0);
    }

    @Override
    public final void V() {
        this.L.C0(0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.q5));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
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
        n54 n54Var = this.Q;
        if (n54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        n54Var.setTranslationY((childAt.getTop() + (n54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        cv cvVar = this.L;
        if (cvVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = cvVar.getChildAt(0);
        re9 re9Var = (re9) cvVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - bm.M(8.0f);
        if (top > 0 && re9Var != null && re9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        nn0 nn0Var = this.J;
        if (top >= 0 && re9Var != null && re9Var.b() == 0) {
            nn0Var.a(false, true);
        } else {
            nn0Var.a(true, true);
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
    public ArrayList<nxb> getThemeDescriptions() {
        ArrayList<nxb> arrayList = new ArrayList<>();
        arrayList.add(new nxb(this.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
        arrayList.add(new nxb(this.Q, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h6));
        int i = nwb.q5;
        arrayList.add(new nxb(this.L, 0, new Class[]{b92.class}, new String[]{"nameTextView"}, (Drawable[]) null, (mxb) null, i));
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

    public void setupBlurredSearchField(sm0 sm0Var) {
        x22 x22Var = this.R;
        if (x22Var != null) {
            x22Var.setupBlurredBackground(sm0Var.c(x22Var, v2e.a(this.c), false));
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0) {
            this.S.setFadeAlpha(f);
        }
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void D(float f, int i) {
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
