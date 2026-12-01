package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
public final class rr0 extends FrameLayout {
    public final z7b E;
    public final t8 F;
    public final o51 G;
    public final ox5 H;
    public boolean I;
    public boolean J;
    public final or0 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public float Q;
    public float R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public final Rect W;
    public qab a;
    public final ala a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final jr0 f;
    public final rec h;
    public final fd3 n;
    public final yma r;
    public final lr0 s;
    public final mr0 w;
    public final qr0 x;
    public final nr0 y;

    public rr0(ala alaVar, Context context) {
        super(context);
        this.a0 = alaVar;
        this.d = Utilities.j(vja.q1, 6, 2);
        this.e = Utilities.j(vja.q1, 6, 2);
        this.I = false;
        this.J = false;
        this.W = new Rect();
        rec recVar = new rec();
        this.h = recVar;
        recVar.O = new ir0(this, (byte) 1);
        recVar.x1(this.d);
        fd3 fd3Var = new fd3();
        this.n = fd3Var;
        fd3Var.n(280L);
        fd3Var.o(q53.h);
        fd3Var.m = false;
        jr0 jr0Var = new jr0(this, context);
        this.f = jr0Var;
        jr0Var.setScrollingTouchSlop(1);
        jr0Var.setPinnedSectionOffsetY(-gl.M(2.0f));
        jr0Var.setPadding(0, 0, 0, 0);
        jr0Var.setItemAnimator(null);
        jr0Var.setClipToPadding(false);
        jr0Var.setSectionsType(2);
        jr0Var.setLayoutManager(recVar);
        addView(jr0Var, uxe.c(-1.0f, -1));
        jr0Var.i(new kr0(this, (byte) 0));
        jr0Var.setOnItemClickListener(new u(this, (byte) 7));
        jr0Var.setOnItemLongClickListener(new ng0(this, (byte) 11));
        ?? tb9Var = new tb9(context, null);
        this.r = tb9Var;
        lr0 lr0Var = new lr0(this, (byte) 0);
        this.s = lr0Var;
        tb9Var.setLayoutManager(lr0Var);
        tb9Var.i(new kr0(this, (byte) 1));
        lr0Var.x1(this.e);
        tb9Var.setVisibility(8);
        addView((View) tb9Var, uxe.c(-1.0f, -1));
        mr0 mr0Var = new mr0(this, context);
        this.w = mr0Var;
        jr0Var.setAdapter(mr0Var);
        qr0 qr0Var = new qr0(this, getContext());
        mr0Var.f = qr0Var;
        this.x = qr0Var;
        tb9Var.setAdapter(qr0Var);
        nr0 nr0Var = new nr0(this, context);
        this.y = nr0Var;
        nr0Var.x = false;
        z7b z7bVar = new z7b(context, nr0Var, 1, null);
        this.E = z7bVar;
        z7bVar.setVisibility(8);
        z7bVar.setAnimateLayoutChange(true);
        addView(z7bVar, uxe.c(-1.0f, -1));
        z7bVar.setOnTouchListener(new p8((byte) 18));
        z7bVar.e(true, false);
        z7bVar.b.setVisibility(8);
        z7bVar.d.setText(ve6.M0(2131746417, null));
        z7bVar.e.setText(ve6.G(fg7.s1(alaVar.b).l4.B2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = ve6.M0(2131746421, null);
        o51 o51Var = z7bVar.f;
        o51Var.i(M0, false, true);
        o51Var.setVisibility(0);
        o51Var.setOnClickListener(new hr0(this, (byte) 0));
        t8 t8Var = new t8(this, context);
        this.F = t8Var;
        int i = ctb.y6;
        ysb ysbVar = alaVar.c;
        aub.X(t8Var, i, ysbVar);
        t8Var.setText(ve6.M0(2131746422, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(gl.o());
        LinearLayout.LayoutParams t = uxe.t(165, -2, 17, 0, 17, 0, 12);
        qtb qtbVar = z7bVar.a;
        qtbVar.addView(t8Var, t);
        o51 o51Var2 = new o51(ysbVar, context, false);
        this.G = o51Var2;
        o51Var2.setMinWidth(gl.M(200.0f));
        qtbVar.addView(o51Var2, uxe.r(-2, 44, 17));
        z7bVar.addView(nr0Var, 0, uxe.c(-1.0f, -1));
        jr0Var.setEmptyView(z7bVar);
        jr0Var.X1 = true;
        jr0Var.Y1 = false;
        ox5 ox5Var = new ox5(new c20(this, (byte) 1));
        this.H = ox5Var;
        ox5Var.h(jr0Var);
        or0 or0Var = new or0(context, ysbVar);
        this.K = or0Var;
        addView(or0Var, uxe.e(-1, -2, 48));
    }

    public final void a() {
        boolean z;
        if (this.b) {
            float f = this.c;
            float f2 = 1.0f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            yma ymaVar = this.r;
            jr0 jr0Var = this.f;
            if (i == 0) {
                this.b = false;
                int i2 = this.e;
                this.d = i2;
                this.a0.E = i2;
                vja.E(i2);
                mr0 mr0Var = this.w;
                int b = mr0Var.b();
                ymaVar.setVisibility(8);
                int i3 = this.d;
                rec recVar = this.h;
                recVar.x1(i3);
                jr0Var.c0();
                jr0Var.invalidate();
                if (mr0Var.b() == b) {
                    gl.W3(jr0Var);
                } else {
                    mr0Var.f();
                }
                int i4 = this.T;
                if (i4 >= 0) {
                    View m = this.s.m(i4);
                    if (m != null) {
                        this.U = m.getTop();
                    }
                    recVar.g1(this.T, (-jr0Var.getPaddingTop()) + this.U);
                }
            } else if (f == 0.0f) {
                this.b = false;
                ymaVar.setVisibility(8);
                jr0Var.invalidate();
            } else {
                if (f > 0.2f) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
                ofFloat.addUpdateListener(new me0(this, (byte) 1));
                ofFloat.addListener(new y7((byte) 7, this, z));
                ofFloat.setInterpolator(q53.f);
                ofFloat.setDuration(200L);
                ofFloat.start();
            }
        }
    }

    public final void b(boolean z) {
        int i;
        int i2;
        if (!this.b && !this.a0.H.F1) {
            int i3 = this.d;
            if (!z) {
                i = 1;
            } else {
                i = -1;
            }
            int i4 = i3 + i;
            if (i4 > 6) {
                if (!z) {
                    i4 = 9;
                } else {
                    i4 = 6;
                }
            }
            if (this.I) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            int j = Utilities.j(i4, 6, i2);
            this.e = j;
            if (j != this.d && !this.I) {
                yma ymaVar = this.r;
                ymaVar.setVisibility(0);
                ymaVar.setAdapter(this.x);
                ymaVar.setPadding(ymaVar.getPaddingLeft(), 0, ymaVar.getPaddingRight(), this.K.getMeasuredHeight() + gl.M(42.0f));
                lr0 lr0Var = this.s;
                lr0Var.x1(j);
                ymaVar.c0();
                lr0Var.O = new ir0(this, (byte) 0);
                gl.W3(this.f);
                this.b = true;
                this.c = 0.0f;
                int i5 = this.T;
                if (i5 >= 0) {
                    lr0Var.g1(i5, this.U - ymaVar.getPaddingTop());
                }
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr0.c():void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        jr0 jr0Var = this.f;
        jr0Var.setPadding(jr0Var.getPaddingLeft(), jr0Var.f3, jr0Var.getPaddingRight(), this.K.getMeasuredHeight() + gl.M(42.0f));
    }

    public void setList(qab qabVar) {
        if (this.a != qabVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = qabVar;
        mr0 mr0Var = this.w;
        mr0Var.e = qabVar;
        if (mr0Var != mr0Var.s.x) {
            mr0Var.M();
        }
        mr0Var.f();
        qr0 qr0Var = this.x;
        qr0Var.e = qabVar;
        if (qr0Var != qr0Var.s.x) {
            qr0Var.M();
        }
        qr0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, gl.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
