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
public final class l72 extends k12 implements hqb, ap7, b94 {
    public final j72 E;
    public final k34 F;
    public final o12 G;
    public final fm0 n;
    public final FrameLayout r;
    public final fu s;
    public final v22 w;
    public final HashSet x;
    public final i72 y;

    public l72(s12 s12Var, kqb kqbVar, Context context) {
        super(s12Var, kqbVar, context);
        this.n = new fm0(0, this, t43.h, 380L, false);
        this.x = new HashSet();
        this.E = new j72(this, context);
        r12 r12Var = new r12(pqb.d6, kqbVar, context);
        r12Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        o12 o12Var = new o12(this.b, kqbVar, context);
        this.G = o12Var;
        o12Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        b7 b7Var = new b7(this, (byte) 9);
        l7 l7Var = o12Var.r;
        l7Var.addTextChangedListener(b7Var);
        l7Var.setHint(sc6.M0(2131752629, null));
        frameLayout.addView(r12Var, que.g());
        FrameLayout.LayoutParams d = que.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += gl.m;
        frameLayout.addView(o12Var, d);
        k34 k34Var = new k34(context, kqbVar);
        this.F = k34Var;
        k34Var.c();
        addView(k34Var, que.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        fu fuVar = new fu(this, context, kqbVar, (byte) 11);
        this.s = fuVar;
        fuVar.u1();
        setBlur3Capture(fuVar);
        this.d = fuVar;
        this.h = true;
        this.f = true;
        ep7.e().h(fuVar, ep7.l4, new cf2(this, (byte) 19));
        fuVar.setClipToPadding(false);
        getContext();
        v22 v22Var = new v22(this, gl.M(9.0f), fuVar, (byte) 4);
        this.w = v22Var;
        fuVar.setLayoutManager(v22Var);
        v22Var.P = false;
        fuVar.setHorizontalScrollBarEnabled(false);
        fuVar.setVerticalScrollBarEnabled(false);
        fuVar.setClipToPadding(false);
        addView(fuVar, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        i72 i72Var = new i72(this, context);
        this.y = i72Var;
        fuVar.setAdapter(i72Var);
        nrb.l(fuVar, 21, pqb.A5, kqbVar);
        fuVar.setOnItemClickListener(new u(this, (byte) 9));
        fuVar.setOnScrollListener(new y(this, (byte) 22));
        FrameLayout.LayoutParams e = que.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += gl.m;
        addView(frameLayout, e);
        P();
    }

    public static int O(l72 l72Var) {
        return l72Var.getCurrentTop();
    }

    public int getCurrentTop() {
        fu fuVar = this.s;
        if (fuVar.getChildCount() != 0) {
            int i = 0;
            View childAt = fuVar.getChildAt(0);
            v89 v89Var = (v89) fuVar.H(childAt);
            if (v89Var != null) {
                int paddingTop = fuVar.getPaddingTop();
                if (v89Var.b() == 0 && childAt.getTop() >= 0) {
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
        s12 s12Var = this.b;
        if (s12Var.o3.Q() > gl.M(20.0f)) {
            i3 = gl.M(8.0f);
            s12Var.r0 = false;
        } else {
            if (!gl.P1()) {
                Point point = gl.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    s12Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            s12Var.r0 = true;
        }
        this.s.t1(0, i3 + gl.m, 0, this.e);
    }

    @Override
    public final void H(k12 k12Var) {
        this.w.g1(0, 0);
    }

    @Override
    public final void J() {
        this.s.B0(0);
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
        k34 k34Var = this.F;
        if (k34Var.getVisibility() != 0 || (childAt = this.s.getChildAt(0)) == null) {
            return;
        }
        k34Var.setTranslationY((childAt.getTop() + (k34Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.q5));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        fu fuVar = this.s;
        if (fuVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = fuVar.getChildAt(0);
        v89 v89Var = (v89) fuVar.H(childAt);
        int top = (childAt.getTop() - gl.m) - gl.M(8.0f);
        if (top > 0 && v89Var != null && v89Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        fm0 fm0Var = this.n;
        if (top >= 0 && v89Var != null && v89Var.b() == 0) {
            fm0Var.a(false, true);
        } else {
            fm0Var.a(true, true);
            top = i;
        }
        this.r.setTranslationY(top);
        return gl.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(4.0f) + getListTopPadding();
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
    public ArrayList<prb> getThemeDescriptions() {
        ArrayList<prb> arrayList = new ArrayList<>();
        arrayList.add(new prb(this.F, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        arrayList.add(new prb(this.F, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h6));
        int i = pqb.q5;
        arrayList.add(new prb(this.s, 0, new Class[]{k72.class}, new String[]{"nameTextView"}, (Drawable[]) null, (orb) null, i));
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

    public void setupBlurredSearchField(ll0 ll0Var) {
        o12 o12Var = this.G;
        if (o12Var != null) {
            o12Var.setupBlurredBackground(ll0Var.c(o12Var, awd.a(this.a), false));
        }
    }

    @Override
    public final void p() {
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void v0(float f, int i) {
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
    }
}
