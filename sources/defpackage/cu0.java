package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class cu0 extends FrameLayout {
    public static final int K = 0;
    public boolean H;
    public final zt0 I;
    public final cya J;
    public hob a;
    public int b;
    public final wt0 c;
    public final mtc d;
    public final rh3 e;
    public final u42 f;
    public final ci5 h;
    public final xt0 n;
    public final yt0 r;
    public final plb s;
    public final w8 w;
    public final d81 x;
    public boolean y;

    public cu0(cya cyaVar, Context context) {
        super(context);
        this.J = cyaVar;
        this.b = Utilities.j(xwa.q1, 6, 2);
        this.f = new u42();
        this.y = false;
        this.H = false;
        mtc mtcVar = new mtc();
        this.d = mtcVar;
        mtcVar.O = new vt0(this, (byte) 0);
        mtcVar.x1(this.b);
        rh3 rh3Var = new rh3();
        this.e = rh3Var;
        rh3Var.n(280L);
        rh3Var.o(k93.h);
        rh3Var.m = false;
        wt0 wt0Var = new wt0(this, context);
        this.c = wt0Var;
        wt0Var.setScrollingTouchSlop(1);
        wt0Var.setPinnedSectionOffsetY(-cn.M(2.0f));
        wt0Var.setPadding(0, cn.M(2.0f), 0, 0);
        wt0Var.setItemAnimator(null);
        wt0Var.setClipToPadding(false);
        wt0Var.setSectionsType(2);
        wt0Var.setLayoutManager(mtcVar);
        addView(wt0Var, eff.c(-1.0f, -1));
        wt0Var.i(new mt(this, (byte) 1));
        wt0Var.setOnItemClickListener(new t(this, (byte) 8));
        wt0Var.setOnItemLongClickListener(new wg0(this, (byte) 13));
        xt0 xt0Var = new xt0(this, context);
        this.n = xt0Var;
        wt0Var.setAdapter(xt0Var);
        yt0 yt0Var = new yt0(this, context);
        this.r = yt0Var;
        yt0Var.x = false;
        plb plbVar = new plb(context, yt0Var, 1, null);
        this.s = plbVar;
        plbVar.setVisibility(8);
        plbVar.setAnimateLayoutChange(true);
        addView(plbVar, eff.c(-1.0f, -1));
        plbVar.setOnTouchListener(new s8((byte) 17));
        plbVar.e(true, false);
        plbVar.b.setVisibility(8);
        plbVar.d.setText(uo6.M0(2131746262, null));
        plbVar.e.setText(uo6.G(cq7.w1(cyaVar.b).r4.H2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = uo6.M0(2131746266, null);
        d81 d81Var = plbVar.f;
        d81Var.i(M0, false, true);
        d81Var.setVisibility(0);
        d81Var.setOnClickListener(new ut0(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.w = w8Var;
        int i = d7c.s6;
        z6c z6cVar = cyaVar.c;
        f8c.X(w8Var, i, z6cVar);
        w8Var.setText(uo6.M0(2131746267, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(cn.o());
        LinearLayout.LayoutParams t = eff.t(165, -2, 17, 0, 17, 0, 12);
        r7c r7cVar = plbVar.a;
        r7cVar.addView(w8Var, t);
        d81 d81Var2 = new d81(z6cVar, context, false);
        this.x = d81Var2;
        d81Var2.setMinWidth(cn.M(200.0f));
        r7cVar.addView(d81Var2, eff.r(-2, 44, 17));
        plbVar.addView(yt0Var, 0, eff.c(-1.0f, -1));
        wt0Var.setEmptyView(plbVar);
        wt0Var.a2 = true;
        wt0Var.b2 = false;
        new j76(new k40(this, (byte) 1)).h(wt0Var);
        zl2 zl2Var = new zl2(this);
        ci5 ci5Var = new ci5(wt0Var, zl2Var, gu0.K);
        this.h = ci5Var;
        gi5 gi5Var = new gi5(wt0Var, ci5Var, zl2Var);
        wt0Var.s3 = ci5Var;
        wt0Var.t3 = gi5Var;
        wt0Var.k(ci5Var.d);
        zt0 zt0Var = new zt0(context, z6cVar);
        this.I = zt0Var;
        addView(zt0Var, eff.e(-1, -2, 48));
    }

    public final void a(d1b d1bVar) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        ci5 ci5Var = this.h;
        if (ci5Var != null && ci5Var.g()) {
            d1bVar.d0 = false;
            d1bVar.c0 = false;
            d1bVar.e0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(d1bVar);
        int i = this.d.J;
        if (U >= 0 && U < i) {
            z = true;
        } else {
            z = false;
        }
        d1bVar.e0 = z;
        int i2 = U % i;
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        d1bVar.c0 = z2;
        if (i2 == i - 1) {
            z3 = true;
        }
        d1bVar.d0 = z3;
    }

    public final void b() {
        wt0 wt0Var = this.c;
        int childCount = wt0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = wt0Var.getChildAt(i);
            if (childAt instanceof d1b) {
                a((d1b) childAt);
                childAt.invalidate();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu0.c():void");
    }

    public final void d(int i) {
        if (i > 0) {
            int M = cn.M(2.0f);
            int i2 = this.d.J;
            int M2 = cn.M(2.0f);
            u42 u42Var = this.f;
            u42Var.b(i, M, i2, M2);
            int i3 = u42Var.d;
            int i4 = u42Var.e;
            wt0 wt0Var = this.c;
            if (wt0Var.getPaddingLeft() == i3 && wt0Var.getPaddingRight() == i4) {
                return;
            }
            wt0Var.setPadding(i3, wt0Var.getPaddingTop(), i4, wt0Var.getPaddingBottom());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        wt0 wt0Var = this.c;
        wt0Var.setPadding(wt0Var.getPaddingLeft(), wt0Var.i3, wt0Var.getPaddingRight(), this.I.getMeasuredHeight() + cn.M(42.0f));
    }

    public void setList(hob hobVar) {
        if (this.a != hobVar) {
            this.h.c();
            this.y = false;
            this.H = false;
            this.b = this.J.H;
        }
        this.a = hobVar;
        xt0 xt0Var = this.n;
        xt0Var.e = hobVar;
        xt0Var.M();
        xt0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, cn.M(280.0f)))) / 2.0f;
        this.s.setTranslationY(f);
        this.r.setTranslationY(-f);
    }
}
