package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class g82 extends x12 implements xsb, kr7, y94 {
    public final qm0 J;
    public final FrameLayout K;
    public final eu L;
    public final l32 M;
    public final HashSet N;
    public final d82 O;
    public final e82 P;
    public final j44 Q;
    public final b22 R;
    public final h22 S;

    public g82(j22 j22Var, atb atbVar, Context context) {
        super(j22Var, atbVar, context);
        this.J = new qm0(0, this, q53.h, 380L, false);
        this.N = new HashSet();
        this.P = new e82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        b22 b22Var = new b22(this.d, atbVar, context);
        this.R = b22Var;
        h22 h22Var = new h22(context, this.d, new fe1(b22Var, (byte) 20));
        this.S = h22Var;
        b22Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        b7 b7Var = new b7(this, (byte) 9);
        l7 l7Var = b22Var.r;
        l7Var.addTextChangedListener(b7Var);
        l7Var.setHint(ue6.M0(2131752629, null));
        frameLayout.addView(h22Var, vxe.g());
        FrameLayout.LayoutParams d = vxe.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(b22Var, d);
        j44 j44Var = new j44(context, atbVar);
        this.Q = j44Var;
        j44Var.c();
        addView(j44Var, vxe.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        eu euVar = new eu(this, context, atbVar, (byte) 11);
        this.L = euVar;
        euVar.x1();
        setBlur3Capture(euVar);
        this.r = true;
        this.n = true;
        or7.e().h(euVar, or7.l4, new wf2(this, (byte) 19));
        euVar.setClipToPadding(false);
        getContext();
        l32 l32Var = new l32(this, gl.M(9.0f), euVar, (byte) 4);
        this.M = l32Var;
        euVar.setLayoutManager(l32Var);
        l32Var.P = false;
        euVar.setHorizontalScrollBarEnabled(false);
        euVar.setVerticalScrollBarEnabled(false);
        euVar.setClipToPadding(false);
        addView(euVar, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        d82 d82Var = new d82(this, context);
        this.O = d82Var;
        euVar.setAdapter(d82Var);
        cub.l(euVar, 21, etb.A5, atbVar);
        euVar.setOnItemClickListener(new u(this, (byte) 9));
        euVar.setOnScrollListener(new y(this, (byte) 23));
        FrameLayout.LayoutParams e = vxe.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        d0();
    }

    public static int c0(g82 g82Var) {
        return g82Var.getCurrentTop();
    }

    public int getCurrentTop() {
        eu euVar = this.L;
        if (euVar.getChildCount() != 0) {
            int i = 0;
            View childAt = euVar.getChildAt(0);
            eb9 eb9Var = (eb9) euVar.H(childAt);
            if (eb9Var != null) {
                int paddingTop = euVar.getPaddingTop();
                if (eb9Var.b() == 0 && childAt.getTop() >= 0) {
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
        j22 j22Var = this.d;
        if (j22Var.y2.Q() > gl.M(20.0f)) {
            i3 = gl.M(8.0f);
            j22Var.J = false;
        } else {
            if (j22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            j22Var.J = true;
        }
        this.L.w1(0, i3 + j22Var.T.c, 0, this.f);
    }

    @Override
    public final void T(x12 x12Var) {
        this.M.g1(0, 0);
    }

    @Override
    public final void V() {
        this.L.C0(0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.q5));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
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
        j44 j44Var = this.Q;
        if (j44Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        j44Var.setTranslationY((childAt.getTop() + (j44Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        eu euVar = this.L;
        if (euVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = euVar.getChildAt(0);
        eb9 eb9Var = (eb9) euVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - gl.M(8.0f);
        if (top > 0 && eb9Var != null && eb9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        qm0 qm0Var = this.J;
        if (top >= 0 && eb9Var != null && eb9Var.b() == 0) {
            qm0Var.a(false, true);
        } else {
            qm0Var.a(true, true);
            top = i;
        }
        this.K.setTranslationY(top);
        return gl.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(4.0f) + getListTopPadding();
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
    public ArrayList<eub> getThemeDescriptions() {
        ArrayList<eub> arrayList = new ArrayList<>();
        arrayList.add(new eub(this.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.c7));
        arrayList.add(new eub(this.Q, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h6));
        int i = etb.q5;
        arrayList.add(new eub(this.L, 0, new Class[]{f82.class}, new String[]{"nameTextView"}, (Drawable[]) null, (dub) null, i));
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

    public void setupBlurredSearchField(wl0 wl0Var) {
        b22 b22Var = this.R;
        if (b22Var != null) {
            b22Var.setupBlurredBackground(wl0Var.c(b22Var, izd.a(this.c), false));
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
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
