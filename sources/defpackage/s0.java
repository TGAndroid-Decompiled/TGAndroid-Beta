package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
public final class s0 extends oy0 {
    public final FrameLayout S1;
    public final FrameLayout T1;
    public final de0 U1;
    public final ju3 V1;
    public final ju3 W1;
    public final FrameLayout X1;
    public final xg2 Y1;
    public final FrameLayout Z1;
    public final FrameLayout a2;
    public final d51 b2;
    public Long c2;
    public r0 d2;
    public TL_aicompose.TL_aiComposeTone e2;
    public h f2;
    public h g2;
    public int h2;
    public ccc i2;
    public int j2;

    public s0(Context context, kqb kqbVar) {
        super(context, null, true, false, 2, kqbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i = pqb.G6;
        nrb.s(imageView, i, kqbVar, PorterDuff.Mode.SRC_ATOP);
        hf0 f0 = pqb.f0(pqb.p1(0.1f, pqb.v0(i, this.J0)), 1, -1);
        jrb K = nrb.K(0.1f, i);
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, K, kqbVar);
        this.o1.addView(imageView, que.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        g1f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final s0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s0 s0Var = this.b;
                switch (b) {
                    case 0:
                        s0Var.dismiss();
                        return;
                    case 1:
                        s0Var.Z0();
                        return;
                    default:
                        xg2 xg2Var = s0Var.Y1;
                        xg2Var.a(!xg2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T1 = frameLayout2;
        int M = gl.M(100.0f);
        int i2 = pqb.d6;
        ShapeDrawable K2 = pqb.K(M, pqb.v0(i2, kqbVar));
        jrb M2 = nrb.M(i2);
        frameLayout2.setBackground(K2);
        nrb.j(frameLayout2, K2, M2, null, kqbVar);
        g1f.a(frameLayout2);
        frameLayout.addView(frameLayout2, que.e(100, 100, 17));
        de0 de0Var = new de0(context);
        this.U1 = de0Var;
        b1();
        frameLayout2.addView(de0Var, que.e(64, 64, 17));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final s0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s0 s0Var = this.b;
                switch (b) {
                    case 0:
                        s0Var.dismiss();
                        return;
                    case 1:
                        s0Var.Z0();
                        return;
                    default:
                        xg2 xg2Var = s0Var.Y1;
                        xg2Var.a(!xg2Var.a.q, true);
                        return;
                }
            }
        });
        ju3 ju3Var = new ju3(context, sc6.M0(2131754962, null), false, false, ce7.s1(this.a).l4.b0.f(), kqbVar);
        this.V1 = ju3Var;
        ju3Var.d.addTextChangedListener(new o0(this, (byte) 0));
        ju3 ju3Var2 = new ju3(context, sc6.M0(2131754969, null), true, false, ce7.s1(this.a).l4.c0.f(), kqbVar);
        this.W1 = ju3Var2;
        ju3Var2.setShowLimitWhenNear(Math.max(100, ce7.s1(this.a).l4.c0.f() / 2));
        ju3Var2.d.addTextChangedListener(new o0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = pqb.i6;
        hf0 Y = pqb.Y(pqb.v0(i3, kqbVar), 24, 24);
        jrb M3 = nrb.M(i3);
        linearLayout.setBackground(Y);
        nrb.j(linearLayout, Y, null, M3, kqbVar);
        xg2 xg2Var = new xg2(24, kqbVar, context);
        this.Y1 = xg2Var;
        xg2Var.b(pqb.h7, pqb.j7, pqb.k7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(xg2Var, que.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        nrb.X(textView, pqb.q5, kqbVar);
        ks2.r(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, que.t(-2, -2, 16, 9, 0, 0, 0));
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final s0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s0 s0Var = this.b;
                switch (b) {
                    case 0:
                        s0Var.dismiss();
                        return;
                    case 1:
                        s0Var.Z0();
                        return;
                    default:
                        xg2 xg2Var2 = s0Var.Y1;
                        xg2Var2.a(!xg2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        frameLayout3.addView(linearLayout, que.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = pqb.a7;
        this.b0 = i4;
        s0(pqb.v0(i4, this.J0));
        l99 l99Var = this.n1;
        int i5 = this.u0;
        l99Var.setPadding(i5, 0, i5, gl.M(66.0f));
        this.n1.setClipToPadding(false);
        this.n1.u1();
        this.n1.setOnItemClickListener(new l0(this, kqbVar, (byte) 0));
        this.F1 = false;
        this.E1 = gl.M(12.0f);
        this.u1 = 0.35f;
        this.Q0 = true;
        this.I1 = true;
        p0 p0Var = new p0(this);
        p0Var.m = false;
        p0Var.C = false;
        p0Var.o(t43.h);
        p0Var.n(350L);
        this.n1.setItemAnimator(p0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Z1 = frameLayout4;
        frameLayout4.setPadding(gl.M(12.0f), gl.M(6.0f), gl.M(12.0f), gl.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{pqb.p1(0.0f, pqb.v0(i4, this.J0)), pqb.v0(i4, this.J0), pqb.v0(i4, this.J0)}));
        FrameLayout.LayoutParams e = que.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.u0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.a2 = frameLayout5;
        FrameLayout.LayoutParams d = que.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.u0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        d51 i10 = mqb.i(24, kqbVar, context, true);
        this.b2 = i10;
        i10.setText(sc6.M0(2131754978, null));
        i10.setOnClickListener(new t(this, kqbVar, (byte) 1));
        frameLayout4.addView(i10, que.e(-1, 48, 119));
        a1();
        this.i2.O(false);
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, true, new c(this, (byte) 2), this.J0);
        this.i2 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        int i;
        if (this.e2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return sc6.M0(i, null);
    }

    public final void Z0() {
        if (this.d2 != null) {
            return;
        }
        q0 q0Var = new q0(this, getContext(), Integer.valueOf(gl.M(150.0f)), this.J0, r6);
        q0Var.setSelected(this.c2);
        q0Var.setSaveState(1);
        r0 r0Var = new r0(this, q0Var);
        this.d2 = r0Var;
        o3a[] o3aVarArr = {r0Var};
        r0Var.showAsDropDown(this.T1, gl.M(150.0f), -gl.M(390.0f), 80);
        o3aVarArr[0].a();
    }

    public final void a1() {
        boolean z;
        if (this.c2 != null && this.V1.getText().length() > 0 && this.W1.getText().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.b2.setEnabled(z);
    }

    public final void b1() {
        this.h2 = 0;
        Long l = this.c2;
        de0 de0Var = this.U1;
        if (l == null) {
            de0Var.setImageResource(2131231894);
            de0Var.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.W5, this.J0), PorterDuff.Mode.SRC_IN));
            return;
        }
        de0Var.setAnimatedEmojiDrawable(new vl(4, this.a, this.c2.longValue()));
        de0Var.setColorFilter(null);
        de0Var.setEmojiColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.j5, this.J0), PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void n0(float f) {
        super.n0(f);
        this.Z1.setTranslationY(f);
    }

    @Override
    public final void p0() {
        int i;
        try {
            super.p0();
            int v0 = pqb.v0(pqb.a7, this.J0);
            if (v0 != this.j2) {
                this.j2 = v0;
                s0(v0);
                this.Z1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{pqb.p1(0.0f, v0), v0, v0}));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        de0 de0Var = this.U1;
        if (de0Var != null) {
            try {
                if (this.c2 == null) {
                    i = pqb.W5;
                } else {
                    i = pqb.j5;
                }
                int v02 = pqb.v0(i, this.J0);
                if (v02 != this.h2) {
                    this.h2 = v02;
                    if (this.c2 == null) {
                        de0Var.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
                    } else {
                        de0Var.setEmojiColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                yc4.g(e2, true);
            }
        }
    }
}
