package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class ab2 extends o42 implements e8c, f38, hg4 {
    public final fp0 M;
    public final FrameLayout N;
    public final ew O;
    public final c62 P;
    public final HashSet Q;
    public final xa2 R;
    public final ya2 S;
    public final ca4 T;
    public final s42 U;
    public final y42 V;

    public ab2(a52 a52Var, h8c h8cVar, Context context) {
        super(a52Var, h8cVar, context);
        this.M = new fp0(0, this, m93.h, 380L, false);
        this.Q = new HashSet();
        this.S = new ya2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        s42 s42Var = new s42(this.d, h8cVar, context);
        this.U = s42Var;
        y42 y42Var = new y42(context, this.d, new af1(s42Var, (byte) 21));
        this.V = y42Var;
        s42Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        d7 d7Var = new d7(this, (byte) 9);
        n7 n7Var = s42Var.r;
        n7Var.addTextChangedListener(d7Var);
        n7Var.setHint(xo6.M0(2131752599, null));
        frameLayout.addView(y42Var, mgf.g());
        FrameLayout.LayoutParams d = mgf.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(s42Var, d);
        ca4 ca4Var = new ca4(context, h8cVar);
        this.T = ca4Var;
        ca4Var.c();
        addView(ca4Var, mgf.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ew ewVar = new ew(this, context, h8cVar, (byte) 11);
        this.O = ewVar;
        ewVar.z1();
        setBlur3Capture(ewVar);
        this.r = true;
        this.n = true;
        j38.e().h(ewVar, j38.r4, new hj2(this, (byte) 19));
        ewVar.setClipToPadding(false);
        getContext();
        c62 c62Var = new c62(this, cn.M(9.0f), ewVar, (byte) 4);
        this.P = c62Var;
        ewVar.setLayoutManager(c62Var);
        c62Var.P = false;
        ewVar.setHorizontalScrollBarEnabled(false);
        ewVar.setVerticalScrollBarEnabled(false);
        ewVar.setClipToPadding(false);
        addView(ewVar, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        xa2 xa2Var = new xa2(this, context);
        this.R = xa2Var;
        ewVar.setAdapter(xa2Var);
        n9c.l(ewVar, 21, l8c.u5, h8cVar);
        ewVar.setOnItemClickListener(new t(this, (byte) 10));
        ewVar.setOnScrollListener(new x(this, (byte) 24));
        FrameLayout.LayoutParams e = mgf.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        d0();
    }

    public static int c0(ab2 ab2Var) {
        return ab2Var.getCurrentTop();
    }

    public int getCurrentTop() {
        ew ewVar = this.O;
        if (ewVar.getChildCount() != 0) {
            int i = 0;
            View childAt = ewVar.getChildAt(0);
            eo9 eo9Var = (eo9) ewVar.J(childAt);
            if (eo9Var != null) {
                int paddingTop = ewVar.getPaddingTop();
                if (eo9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        a52 a52Var = this.d;
        if (a52Var.B2.J() > cn.M(20.0f)) {
            i3 = cn.M(8.0f);
            a52Var.M = false;
        } else {
            if (a52Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            a52Var.M = true;
        }
        this.O.y1(0, i3 + a52Var.W.c, 0, this.f);
    }

    @Override
    public final void T(o42 o42Var) {
        this.P.g1(0, 0);
    }

    @Override
    public final void V() {
        this.O.E0(0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.k5));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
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
        ca4 ca4Var = this.T;
        if (ca4Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        ca4Var.setTranslationY((childAt.getTop() + (ca4Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        ew ewVar = this.O;
        if (ewVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = ewVar.getChildAt(0);
        eo9 eo9Var = (eo9) ewVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - cn.M(8.0f);
        if (top > 0 && eo9Var != null && eo9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        fp0 fp0Var = this.M;
        if (top >= 0 && eo9Var != null && eo9Var.b() == 0) {
            fp0Var.a(false, true);
        } else {
            fp0Var.a(true, true);
            top = i;
        }
        this.N.setTranslationY(top);
        return cn.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return cn.M(4.0f) + getListTopPadding();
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
    public ArrayList<p9c> getThemeDescriptions() {
        ArrayList<p9c> arrayList = new ArrayList<>();
        arrayList.add(new p9c(this.T, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.W6));
        arrayList.add(new p9c(this.T, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b6));
        int i = l8c.k5;
        arrayList.add(new p9c(this.O, 0, new Class[]{za2.class}, new String[]{"nameTextView"}, (Drawable[]) null, (o9c) null, i));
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

    public void setupBlurredSearchField(ko0 ko0Var) {
        s42 s42Var = this.U;
        if (s42Var != null) {
            s42Var.setupBlurredBackground(ko0Var.c(s42Var, fie.a(this.c), false));
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            this.V.setFadeAlpha(f);
        }
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void v0(float f, int i) {
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
