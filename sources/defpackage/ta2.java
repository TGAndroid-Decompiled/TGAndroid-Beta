package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class ta2 extends h42 implements hrd, a38, ag4 {
    public final bp0 M;
    public final FrameLayout N;
    public final cw O;
    public final v52 P;
    public final HashSet Q;
    public final qa2 R;
    public final ra2 S;
    public final w94 T;
    public final l42 U;
    public final r42 V;

    public ta2(t42 t42Var, krd krdVar, Context context) {
        super(t42Var, krdVar, context);
        this.M = new bp0(0, this, d93.h, 380L, false);
        this.Q = new HashSet();
        this.S = new ra2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        l42 l42Var = new l42(this.d, krdVar, context);
        this.U = l42Var;
        r42 r42Var = new r42(context, this.d, new ue1(l42Var, (byte) 21));
        this.V = r42Var;
        l42Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        d7 d7Var = new d7(this, (byte) 9);
        n7 n7Var = l42Var.r;
        n7Var.addTextChangedListener(d7Var);
        n7Var.setHint(qo6.M0(2131752599, null));
        frameLayout.addView(r42Var, tzg.g());
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(l42Var, d);
        w94 w94Var = new w94(context, krdVar);
        this.T = w94Var;
        w94Var.c();
        addView(w94Var, tzg.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cw cwVar = new cw(this, context, krdVar, (byte) 11);
        this.O = cwVar;
        cwVar.z1();
        setBlur3Capture(cwVar);
        this.r = true;
        this.n = true;
        e38.e().h(cwVar, e38.r4, new yi2(this, (byte) 19));
        cwVar.setClipToPadding(false);
        getContext();
        v52 v52Var = new v52(this, an.M(9.0f), cwVar, (byte) 4);
        this.P = v52Var;
        cwVar.setLayoutManager(v52Var);
        v52Var.P = false;
        cwVar.setHorizontalScrollBarEnabled(false);
        cwVar.setVerticalScrollBarEnabled(false);
        cwVar.setClipToPadding(false);
        addView(cwVar, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        qa2 qa2Var = new qa2(this, context);
        this.R = qa2Var;
        cwVar.setAdapter(qa2Var);
        qsd.l(cwVar, 21, ord.u5, krdVar);
        cwVar.setOnItemClickListener(new t(this, (byte) 10));
        cwVar.setOnScrollListener(new x(this, (byte) 24));
        FrameLayout.LayoutParams e = tzg.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        d0();
    }

    public static int c0(ta2 ta2Var) {
        return ta2Var.getCurrentTop();
    }

    public int getCurrentTop() {
        cw cwVar = this.O;
        if (cwVar.getChildCount() != 0) {
            int i = 0;
            View childAt = cwVar.getChildAt(0);
            yn9 yn9Var = (yn9) cwVar.J(childAt);
            if (yn9Var != null) {
                int paddingTop = cwVar.getPaddingTop();
                if (yn9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void L(int i, int i2) {
        int i3;
        t42 t42Var = this.d;
        if (t42Var.B2.J() > an.M(20.0f)) {
            i3 = an.M(8.0f);
            t42Var.M = false;
        } else {
            if (t42Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            t42Var.M = true;
        }
        this.O.y1(0, i3 + t42Var.W.c, 0, this.f);
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            this.V.setFadeAlpha(f);
        }
    }

    @Override
    public final void T(h42 h42Var) {
        this.P.g1(0, 0);
    }

    @Override
    public final void V() {
        this.O.E0(0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.k5));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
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
        f0();
    }

    public final void f0() {
        View childAt;
        w94 w94Var = this.T;
        if (w94Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        w94Var.setTranslationY((childAt.getTop() + (w94Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        cw cwVar = this.O;
        if (cwVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = cwVar.getChildAt(0);
        yn9 yn9Var = (yn9) cwVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - an.M(8.0f);
        if (top > 0 && yn9Var != null && yn9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        bp0 bp0Var = this.M;
        if (top >= 0 && yn9Var != null && yn9Var.b() == 0) {
            bp0Var.a(false, true);
        } else {
            bp0Var.a(true, true);
            top = i;
        }
        this.N.setTranslationY(top);
        return an.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return an.M(4.0f) + getListTopPadding();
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
    public ArrayList<ssd> getThemeDescriptions() {
        ArrayList<ssd> arrayList = new ArrayList<>();
        arrayList.add(new ssd(this.T, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
        arrayList.add(new ssd(this.T, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b6));
        int i = ord.k5;
        arrayList.add(new ssd(this.O, 0, new Class[]{sa2.class}, new String[]{"nameTextView"}, (Drawable[]) null, (rsd) null, i));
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

    public void setupBlurredSearchField(go0 go0Var) {
        l42 l42Var = this.U;
        if (l42Var != null) {
            l42Var.setupBlurredBackground(go0Var.c(l42Var, r1g.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void e0(float f, int i) {
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
