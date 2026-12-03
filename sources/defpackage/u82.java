package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class u82 extends l22 implements ptb, as7, ta4 {
    public final dn0 J;
    public final FrameLayout K;
    public final su L;
    public final z32 M;
    public final HashSet N;
    public final r82 O;
    public final s82 P;
    public final f54 Q;
    public final p22 R;
    public final v22 S;

    public u82(x22 x22Var, stb stbVar, Context context) {
        super(x22Var, stbVar, context);
        this.J = new dn0(0, this, k63.h, 380L, false);
        this.N = new HashSet();
        this.P = new s82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        p22 p22Var = new p22(this.d, stbVar, context);
        this.R = p22Var;
        v22 v22Var = new v22(context, this.d, new se1(p22Var, (byte) 20));
        this.S = v22Var;
        p22Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        b7 b7Var = new b7(this, (byte) 9);
        l7 l7Var = p22Var.r;
        l7Var.addTextChangedListener(b7Var);
        l7Var.setHint(qf6.M0(2131752629, null));
        frameLayout.addView(v22Var, sye.g());
        FrameLayout.LayoutParams d = sye.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(p22Var, d);
        f54 f54Var = new f54(context, stbVar);
        this.Q = f54Var;
        f54Var.c();
        addView(f54Var, sye.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        su suVar = new su(this, context, stbVar, (byte) 11);
        this.L = suVar;
        suVar.y1();
        setBlur3Capture(suVar);
        this.r = true;
        this.n = true;
        es7.e().h(suVar, es7.l4, new kg2(this, (byte) 19));
        suVar.setClipToPadding(false);
        getContext();
        z32 z32Var = new z32(this, pl.M(9.0f), suVar, (byte) 4);
        this.M = z32Var;
        suVar.setLayoutManager(z32Var);
        z32Var.P = false;
        suVar.setHorizontalScrollBarEnabled(false);
        suVar.setVerticalScrollBarEnabled(false);
        suVar.setClipToPadding(false);
        addView(suVar, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        r82 r82Var = new r82(this, context);
        this.O = r82Var;
        suVar.setAdapter(r82Var);
        uub.l(suVar, 21, wtb.A5, stbVar);
        suVar.setOnItemClickListener(new u(this, (byte) 9));
        suVar.setOnScrollListener(new y(this, (byte) 23));
        FrameLayout.LayoutParams e = sye.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        d0();
    }

    public static int c0(u82 u82Var) {
        return u82Var.getCurrentTop();
    }

    public int getCurrentTop() {
        su suVar = this.L;
        if (suVar.getChildCount() != 0) {
            int i = 0;
            View childAt = suVar.getChildAt(0);
            wb9 wb9Var = (wb9) suVar.H(childAt);
            if (wb9Var != null) {
                int paddingTop = suVar.getPaddingTop();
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
        x22 x22Var = this.d;
        if (x22Var.y2.R() > pl.M(20.0f)) {
            i3 = pl.M(8.0f);
            x22Var.J = false;
        } else {
            if (x22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            x22Var.J = true;
        }
        this.L.x1(0, i3 + x22Var.T.c, 0, this.f);
    }

    @Override
    public final void T(l22 l22Var) {
        this.M.g1(0, 0);
    }

    @Override
    public final void V() {
        this.L.C0(0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.q5));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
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
        f54 f54Var = this.Q;
        if (f54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        f54Var.setTranslationY((childAt.getTop() + (f54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        su suVar = this.L;
        if (suVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = suVar.getChildAt(0);
        wb9 wb9Var = (wb9) suVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - pl.M(8.0f);
        if (top > 0 && wb9Var != null && wb9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        dn0 dn0Var = this.J;
        if (top >= 0 && wb9Var != null && wb9Var.b() == 0) {
            dn0Var.a(false, true);
        } else {
            dn0Var.a(true, true);
            top = i;
        }
        this.K.setTranslationY(top);
        return pl.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return pl.M(4.0f) + getListTopPadding();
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
    public ArrayList<wub> getThemeDescriptions() {
        ArrayList<wub> arrayList = new ArrayList<>();
        arrayList.add(new wub(this.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.Q, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
        int i = wtb.q5;
        arrayList.add(new wub(this.L, 0, new Class[]{t82.class}, new String[]{"nameTextView"}, (Drawable[]) null, (vub) null, i));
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

    public void setupBlurredSearchField(jm0 jm0Var) {
        p22 p22Var = this.R;
        if (p22Var != null) {
            p22Var.setupBlurredBackground(jm0Var.c(p22Var, h0e.a(this.c), false));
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
