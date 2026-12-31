package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class qs0 extends FrameLayout {
    public static final int K = 0;
    public boolean H;
    public final os0 I;
    public final rja J;
    public f8b a;
    public int b;
    public final ks0 c;
    public final ngf d;
    public final ad3 e;
    public final o12 f;
    public final bb5 h;
    public final ls0 n;
    public final ms0 r;
    public final r5b s;
    public final w8 w;
    public final k61 x;
    public boolean y;

    public qs0(rja rjaVar, Context context) {
        super(context);
        this.J = rjaVar;
        this.b = Utilities.j(oia.q1, 6, 2);
        this.f = new o12();
        this.y = false;
        this.H = false;
        ngf ngfVar = new ngf();
        this.d = ngfVar;
        ngfVar.O = new rv(this, (byte) 1);
        ngfVar.x1(this.b);
        ad3 ad3Var = new ad3();
        this.e = ad3Var;
        ad3Var.n(280L);
        ad3Var.o(t43.h);
        ad3Var.m = false;
        ks0 ks0Var = new ks0(this, context);
        this.c = ks0Var;
        ks0Var.setScrollingTouchSlop(1);
        ks0Var.setPinnedSectionOffsetY(-pm.M(2.0f));
        ks0Var.setPadding(0, pm.M(2.0f), 0, 0);
        ks0Var.setItemAnimator(null);
        ks0Var.setClipToPadding(false);
        ks0Var.setSectionsType(2);
        ks0Var.setLayoutManager(ngfVar);
        addView(ks0Var, g2i.c(-1.0f, -1));
        ks0Var.i(new ys(this, (byte) 2));
        ks0Var.setOnItemClickListener(new t(this, (byte) 8));
        ks0Var.setOnItemLongClickListener(new uf0(this, (byte) 13));
        ls0 ls0Var = new ls0(this, context);
        this.n = ls0Var;
        ks0Var.setAdapter(ls0Var);
        ms0 ms0Var = new ms0(this, context);
        this.r = ms0Var;
        ms0Var.x = false;
        r5b r5bVar = new r5b(context, ms0Var, 1, null);
        this.s = r5bVar;
        r5bVar.setVisibility(8);
        r5bVar.setAnimateLayoutChange(true);
        addView(r5bVar, g2i.c(-1.0f, -1));
        r5bVar.setOnTouchListener(new s8((byte) 17));
        r5bVar.e(true, false);
        r5bVar.b.setVisibility(8);
        r5bVar.d.setText(rf6.M0(2131746229, null));
        r5bVar.e.setText(rf6.G(gg7.w1(rjaVar.b).r4.K2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = rf6.M0(2131746233, null);
        k61 k61Var = r5bVar.f;
        k61Var.i(M0, false, true);
        k61Var.setVisibility(0);
        k61Var.setOnClickListener(new js0(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.w = w8Var;
        int i = ave.s6;
        wue wueVar = rjaVar.c;
        bwe.X(w8Var, i, wueVar);
        w8Var.setText(rf6.M0(2131746234, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(pm.o());
        LinearLayout.LayoutParams t = g2i.t(165, -2, 17, 0, 17, 0, 12);
        nve nveVar = r5bVar.a;
        nveVar.addView(w8Var, t);
        k61 k61Var2 = new k61(wueVar, context, false);
        this.x = k61Var2;
        k61Var2.setMinWidth(pm.M(200.0f));
        nveVar.addView(k61Var2, g2i.r(-2, 44, 17));
        r5bVar.addView(ms0Var, 0, g2i.c(-1.0f, -1));
        ks0Var.setEmptyView(r5bVar);
        ks0Var.a2 = true;
        ks0Var.b2 = false;
        new cy5(new o30(this, (byte) 1)).h(ks0Var);
        uh2 uh2Var = new uh2(this);
        bb5 bb5Var = new bb5(ks0Var, uh2Var, us0.K);
        this.h = bb5Var;
        fb5 fb5Var = new fb5(ks0Var, bb5Var, uh2Var);
        ks0Var.s3 = bb5Var;
        ks0Var.t3 = fb5Var;
        ks0Var.k(bb5Var.d);
        os0 os0Var = new os0(context, wueVar);
        this.I = os0Var;
        addView(os0Var, g2i.e(-1, -2, 48));
    }

    public final void a(wla wlaVar) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        bb5 bb5Var = this.h;
        if (bb5Var != null && bb5Var.g()) {
            wlaVar.d0 = false;
            wlaVar.c0 = false;
            wlaVar.e0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(wlaVar);
        int i = this.d.J;
        if (U >= 0 && U < i) {
            z = true;
        } else {
            z = false;
        }
        wlaVar.e0 = z;
        int i2 = U % i;
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        wlaVar.c0 = z2;
        if (i2 == i - 1) {
            z3 = true;
        }
        wlaVar.d0 = z3;
    }

    public final void b() {
        ks0 ks0Var = this.c;
        int childCount = ks0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ks0Var.getChildAt(i);
            if (childAt instanceof wla) {
                a((wla) childAt);
                childAt.invalidate();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs0.c():void");
    }

    public final void d(int i) {
        if (i > 0) {
            int M = pm.M(2.0f);
            int i2 = this.d.J;
            int M2 = pm.M(2.0f);
            o12 o12Var = this.f;
            o12Var.b(i, M, i2, M2);
            int i3 = o12Var.d;
            int i4 = o12Var.e;
            ks0 ks0Var = this.c;
            if (ks0Var.getPaddingLeft() == i3 && ks0Var.getPaddingRight() == i4) {
                return;
            }
            ks0Var.setPadding(i3, ks0Var.getPaddingTop(), i4, ks0Var.getPaddingBottom());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ks0 ks0Var = this.c;
        ks0Var.setPadding(ks0Var.getPaddingLeft(), ks0Var.i3, ks0Var.getPaddingRight(), this.I.getMeasuredHeight() + pm.M(42.0f));
    }

    public void setList(f8b f8bVar) {
        if (this.a != f8bVar) {
            this.h.c();
            this.y = false;
            this.H = false;
            this.b = this.J.H;
        }
        this.a = f8bVar;
        ls0 ls0Var = this.n;
        ls0Var.e = f8bVar;
        ls0Var.M();
        ls0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, pm.M(280.0f)))) / 2.0f;
        this.s.setTranslationY(f);
        this.r.setTranslationY(-f);
    }
}
