package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class du0 extends FrameLayout {
    public static final int K = 0;
    public boolean H;
    public final au0 I;
    public final cza J;
    public gpb a;
    public int b;
    public final xt0 c;
    public final vuc d;
    public final th3 e;
    public final w42 f;
    public final gi5 h;
    public final yt0 n;
    public final zt0 r;
    public final omb s;
    public final w8 w;
    public final f81 x;
    public boolean y;

    public du0(cza czaVar, Context context) {
        super(context);
        this.J = czaVar;
        this.b = Utilities.j(yxa.q1, 6, 2);
        this.f = new w42();
        this.y = false;
        this.H = false;
        vuc vucVar = new vuc();
        this.d = vucVar;
        vucVar.O = new wt0(this, (byte) 0);
        vucVar.x1(this.b);
        th3 th3Var = new th3();
        this.e = th3Var;
        th3Var.n(280L);
        th3Var.o(m93.h);
        th3Var.m = false;
        xt0 xt0Var = new xt0(this, context);
        this.c = xt0Var;
        xt0Var.setScrollingTouchSlop(1);
        xt0Var.setPinnedSectionOffsetY(-cn.M(2.0f));
        xt0Var.setPadding(0, cn.M(2.0f), 0, 0);
        xt0Var.setItemAnimator(null);
        xt0Var.setClipToPadding(false);
        xt0Var.setSectionsType(2);
        xt0Var.setLayoutManager(vucVar);
        addView(xt0Var, mgf.c(-1.0f, -1));
        xt0Var.i(new mt(this, (byte) 1));
        xt0Var.setOnItemClickListener(new t(this, (byte) 8));
        xt0Var.setOnItemLongClickListener(new wg0(this, (byte) 13));
        yt0 yt0Var = new yt0(this, context);
        this.n = yt0Var;
        xt0Var.setAdapter(yt0Var);
        zt0 zt0Var = new zt0(this, context);
        this.r = zt0Var;
        zt0Var.x = false;
        omb ombVar = new omb(context, zt0Var, 1, null);
        this.s = ombVar;
        ombVar.setVisibility(8);
        ombVar.setAnimateLayoutChange(true);
        addView(ombVar, mgf.c(-1.0f, -1));
        ombVar.setOnTouchListener(new s8((byte) 17));
        ombVar.e(true, false);
        ombVar.b.setVisibility(8);
        ombVar.d.setText(xo6.M0(2131746259, null));
        ombVar.e.setText(xo6.G(pq7.v1(czaVar.b).r4.H2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = xo6.M0(2131746263, null);
        f81 f81Var = ombVar.f;
        f81Var.i(M0, false, true);
        f81Var.setVisibility(0);
        f81Var.setOnClickListener(new vt0(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.w = w8Var;
        int i = l8c.s6;
        h8c h8cVar = czaVar.c;
        n9c.X(w8Var, i, h8cVar);
        w8Var.setText(xo6.M0(2131746264, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(cn.o());
        LinearLayout.LayoutParams t = mgf.t(165, -2, 17, 0, 17, 0, 12);
        z8c z8cVar = ombVar.a;
        z8cVar.addView(w8Var, t);
        f81 f81Var2 = new f81(h8cVar, context, false);
        this.x = f81Var2;
        f81Var2.setMinWidth(cn.M(200.0f));
        z8cVar.addView(f81Var2, mgf.r(-2, 44, 17));
        ombVar.addView(zt0Var, 0, mgf.c(-1.0f, -1));
        xt0Var.setEmptyView(ombVar);
        xt0Var.a2 = true;
        xt0Var.b2 = false;
        new m76(new k40(this, (byte) 1)).h(xt0Var);
        bm2 bm2Var = new bm2(this);
        gi5 gi5Var = new gi5(xt0Var, bm2Var, hu0.K);
        this.h = gi5Var;
        ki5 ki5Var = new ki5(xt0Var, gi5Var, bm2Var);
        xt0Var.s3 = gi5Var;
        xt0Var.t3 = ki5Var;
        xt0Var.k(gi5Var.d);
        au0 au0Var = new au0(context, h8cVar);
        this.I = au0Var;
        addView(au0Var, mgf.e(-1, -2, 48));
    }

    public final void a(d2b d2bVar) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        gi5 gi5Var = this.h;
        if (gi5Var != null && gi5Var.g()) {
            d2bVar.d0 = false;
            d2bVar.c0 = false;
            d2bVar.e0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(d2bVar);
        int i = this.d.J;
        if (U >= 0 && U < i) {
            z = true;
        } else {
            z = false;
        }
        d2bVar.e0 = z;
        int i2 = U % i;
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        d2bVar.c0 = z2;
        if (i2 == i - 1) {
            z3 = true;
        }
        d2bVar.d0 = z3;
    }

    public final void b() {
        xt0 xt0Var = this.c;
        int childCount = xt0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = xt0Var.getChildAt(i);
            if (childAt instanceof d2b) {
                a((d2b) childAt);
                childAt.invalidate();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.du0.c():void");
    }

    public final void d(int i) {
        if (i > 0) {
            int M = cn.M(2.0f);
            int i2 = this.d.J;
            int M2 = cn.M(2.0f);
            w42 w42Var = this.f;
            w42Var.b(i, M, i2, M2);
            int i3 = w42Var.d;
            int i4 = w42Var.e;
            xt0 xt0Var = this.c;
            if (xt0Var.getPaddingLeft() == i3 && xt0Var.getPaddingRight() == i4) {
                return;
            }
            xt0Var.setPadding(i3, xt0Var.getPaddingTop(), i4, xt0Var.getPaddingBottom());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        xt0 xt0Var = this.c;
        xt0Var.setPadding(xt0Var.getPaddingLeft(), xt0Var.i3, xt0Var.getPaddingRight(), this.I.getMeasuredHeight() + cn.M(42.0f));
    }

    public void setList(gpb gpbVar) {
        if (this.a != gpbVar) {
            this.h.c();
            this.y = false;
            this.H = false;
            this.b = this.J.H;
        }
        this.a = gpbVar;
        yt0 yt0Var = this.n;
        yt0Var.e = gpbVar;
        yt0Var.M();
        yt0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, cn.M(280.0f)))) / 2.0f;
        this.s.setTranslationY(f);
        this.r.setTranslationY(-f);
    }
}
