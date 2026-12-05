package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class t82 extends k22 implements evb, nt7, sa4 {
    public final dn0 J;
    public final FrameLayout K;
    public final su L;
    public final y32 M;
    public final HashSet N;
    public final q82 O;
    public final r82 P;
    public final f54 Q;
    public final o22 R;
    public final u22 S;

    public t82(w22 w22Var, hvb hvbVar, Context context) {
        super(w22Var, hvbVar, context);
        this.J = new dn0(0, this, j63.h, 380L, false);
        this.N = new HashSet();
        this.P = new r82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        o22 o22Var = new o22(this.d, hvbVar, context);
        this.R = o22Var;
        u22 u22Var = new u22(context, this.d, new se1(o22Var, (byte) 20));
        this.S = u22Var;
        o22Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        c7 c7Var = new c7(this, (byte) 9);
        m7 m7Var = o22Var.r;
        m7Var.addTextChangedListener(c7Var);
        m7Var.setHint(ag6.M0(2131752629, null));
        frameLayout.addView(u22Var, j0f.g());
        FrameLayout.LayoutParams d = j0f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(o22Var, d);
        f54 f54Var = new f54(context, hvbVar);
        this.Q = f54Var;
        f54Var.c();
        addView(f54Var, j0f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        su suVar = new su(this, context, hvbVar, (byte) 11);
        this.L = suVar;
        suVar.x1();
        setBlur3Capture(suVar);
        this.r = true;
        this.n = true;
        rt7.e().h(suVar, rt7.n4, new jg2(this, (byte) 19));
        suVar.setClipToPadding(false);
        getContext();
        y32 y32Var = new y32(this, pl.M(9.0f), suVar, (byte) 4);
        this.M = y32Var;
        suVar.setLayoutManager(y32Var);
        y32Var.P = false;
        suVar.setHorizontalScrollBarEnabled(false);
        suVar.setVerticalScrollBarEnabled(false);
        suVar.setClipToPadding(false);
        addView(suVar, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        q82 q82Var = new q82(this, context);
        this.O = q82Var;
        suVar.setAdapter(q82Var);
        jwb.l(suVar, 21, lvb.A5, hvbVar);
        suVar.setOnItemClickListener(new u(this, (byte) 9));
        suVar.setOnScrollListener(new y(this, (byte) 23));
        FrameLayout.LayoutParams e = j0f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        d0();
    }

    public static int c0(t82 t82Var) {
        return t82Var.getCurrentTop();
    }

    public int getCurrentTop() {
        su suVar = this.L;
        if (suVar.getChildCount() != 0) {
            int i = 0;
            View childAt = suVar.getChildAt(0);
            dd9 dd9Var = (dd9) suVar.H(childAt);
            if (dd9Var != null) {
                int paddingTop = suVar.getPaddingTop();
                if (dd9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            this.S.setFadeAlpha(f);
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        if (w22Var.y2.R() > pl.M(20.0f)) {
            i3 = pl.M(8.0f);
            w22Var.J = false;
        } else {
            if (w22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            w22Var.J = true;
        }
        this.L.w1(0, i3 + w22Var.T.c, 0, this.f);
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
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.q5));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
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
        dd9 dd9Var = (dd9) suVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - pl.M(8.0f);
        if (top > 0 && dd9Var != null && dd9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        dn0 dn0Var = this.J;
        if (top >= 0 && dd9Var != null && dd9Var.b() == 0) {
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
    public ArrayList<lwb> getThemeDescriptions() {
        ArrayList<lwb> arrayList = new ArrayList<>();
        arrayList.add(new lwb(this.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.c7));
        arrayList.add(new lwb(this.Q, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h6));
        int i = lvb.q5;
        arrayList.add(new lwb(this.L, 0, new Class[]{s82.class}, new String[]{"nameTextView"}, (Drawable[]) null, (kwb) null, i));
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
        o22 o22Var = this.R;
        if (o22Var != null) {
            o22Var.setupBlurredBackground(jm0Var.c(o22Var, x1e.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void J(float f, int i) {
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
