package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class n72 extends g12 implements tue, ss7, ka4 {
    public final zn0 M;
    public final FrameLayout N;
    public final pv O;
    public final u22 P;
    public final HashSet Q;
    public final k72 R;
    public final l72 S;
    public final j44 T;
    public final k12 U;
    public final q12 V;

    public n72(s12 s12Var, wue wueVar, Context context) {
        super(s12Var, wueVar, context);
        this.M = new zn0(0, this, t43.h, 380L, false);
        this.Q = new HashSet();
        this.S = new l72(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        k12 k12Var = new k12(this.d, wueVar, context);
        this.U = k12Var;
        q12 q12Var = new q12(context, this.d, new xc1(k12Var, (byte) 21));
        this.V = q12Var;
        k12Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        u uVar = new u(this, (byte) 13);
        n7 n7Var = k12Var.r;
        n7Var.addTextChangedListener(uVar);
        n7Var.setHint(rf6.M0(2131752599, null));
        frameLayout.addView(q12Var, g2i.g());
        FrameLayout.LayoutParams d = g2i.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(k12Var, d);
        j44 j44Var = new j44(context, wueVar);
        this.T = j44Var;
        j44Var.c();
        addView(j44Var, g2i.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        pv pvVar = new pv(this, context, wueVar, (byte) 11);
        this.O = pvVar;
        pvVar.z1();
        setBlur3Capture(pvVar);
        this.r = true;
        this.n = true;
        ws7.e().h(pvVar, ws7.r4, new af2(this, (byte) 19));
        pvVar.setClipToPadding(false);
        getContext();
        u22 u22Var = new u22(this, pm.M(9.0f), pvVar, (byte) 4);
        this.P = u22Var;
        pvVar.setLayoutManager(u22Var);
        u22Var.P = false;
        pvVar.setHorizontalScrollBarEnabled(false);
        pvVar.setVerticalScrollBarEnabled(false);
        pvVar.setClipToPadding(false);
        addView(pvVar, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        k72 k72Var = new k72(this, context);
        this.R = k72Var;
        pvVar.setAdapter(k72Var);
        bwe.l(pvVar, 21, ave.u5, wueVar);
        pvVar.setOnItemClickListener(new t(this, (byte) 10));
        pvVar.setOnScrollListener(new x(this, (byte) 24));
        FrameLayout.LayoutParams e = g2i.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        d0();
    }

    public int getCurrentTop() {
        pv pvVar = this.O;
        if (pvVar.getChildCount() != 0) {
            int i = 0;
            View childAt = pvVar.getChildAt(0);
            bb9 bb9Var = (bb9) pvVar.J(childAt);
            if (bb9Var != null) {
                int paddingTop = pvVar.getPaddingTop();
                if (bb9Var.b() == 0 && childAt.getTop() >= 0) {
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
        s12 s12Var = this.d;
        if (s12Var.B2.J() > pm.M(20.0f)) {
            i3 = pm.M(8.0f);
            s12Var.M = false;
        } else {
            if (s12Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            s12Var.M = true;
        }
        this.O.y1(0, i3 + s12Var.W.c, 0, this.f);
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            this.V.setFadeAlpha(f);
        }
    }

    @Override
    public final void T(g12 g12Var) {
        this.P.g1(0, 0);
    }

    @Override
    public final void V() {
        this.O.E0(0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.k5));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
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
        j44 j44Var = this.T;
        if (j44Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        j44Var.setTranslationY((childAt.getTop() + (j44Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        pv pvVar = this.O;
        if (pvVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = pvVar.getChildAt(0);
        bb9 bb9Var = (bb9) pvVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - pm.M(8.0f);
        if (top > 0 && bb9Var != null && bb9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        zn0 zn0Var = this.M;
        if (top >= 0 && bb9Var != null && bb9Var.b() == 0) {
            zn0Var.a(false, true);
        } else {
            zn0Var.a(true, true);
            top = i;
        }
        this.N.setTranslationY(top);
        return pm.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return pm.M(4.0f) + getListTopPadding();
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
    public ArrayList<dwe> getThemeDescriptions() {
        ArrayList<dwe> arrayList = new ArrayList<>();
        arrayList.add(new dwe(this.T, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        arrayList.add(new dwe(this.T, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        int i = ave.k5;
        arrayList.add(new dwe(this.O, 0, new Class[]{m72.class}, new String[]{"nameTextView"}, (Drawable[]) null, (cwe) null, i));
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

    public void setupBlurredSearchField(en0 en0Var) {
        k12 k12Var = this.U;
        if (k12Var != null) {
            k12Var.setupBlurredBackground(en0Var.c(k12Var, u3h.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void G0(float f, int i) {
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
