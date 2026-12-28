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
public final class r0 extends d01 {
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final cg0 T1;
    public final px3 U1;
    public final px3 V1;
    public final FrameLayout W1;
    public final ji2 X1;
    public final FrameLayout Y1;
    public final FrameLayout Z1;
    public final v61 a2;
    public Long b2;
    public q0 c2;
    public npb d2;
    public g e2;
    public g f2;
    public int g2;
    public o4f h2;
    public int i2;

    public r0(Context context, wie wieVar) {
        super(context, null, true, false, 2, wieVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        int i = aje.A6;
        cke.s(imageView, i, wieVar, PorterDuff.Mode.SRC_ATOP);
        wu9 d0 = aje.d0(aje.q1(0.1f, aje.u0(i, this.K0)), 1, -1);
        yje K = cke.K(0.1f, i);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, K, wieVar);
        this.n1.addView(imageView, nqh.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        cxh.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r0 r0Var = this.b;
                switch (b) {
                    case 0:
                        r0Var.dismiss();
                        return;
                    case 1:
                        r0Var.U0();
                        return;
                    default:
                        ji2 ji2Var = r0Var.X1;
                        ji2Var.a(!ji2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        int M = nm.M(100.0f);
        int i2 = aje.X5;
        ShapeDrawable I = aje.I(M, aje.u0(i2, wieVar));
        yje M2 = cke.M(i2);
        frameLayout2.setBackground(I);
        cke.j(frameLayout2, I, M2, null, wieVar);
        cxh.a(frameLayout2);
        frameLayout.addView(frameLayout2, nqh.e(100, 100, 17));
        cg0 cg0Var = new cg0(context);
        this.T1 = cg0Var;
        W0();
        frameLayout2.addView(cg0Var, nqh.e(64, 64, 17));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final r0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r0 r0Var = this.b;
                switch (b) {
                    case 0:
                        r0Var.dismiss();
                        return;
                    case 1:
                        r0Var.U0();
                        return;
                    default:
                        ji2 ji2Var = r0Var.X1;
                        ji2Var.a(!ji2Var.a.q, true);
                        return;
                }
            }
        });
        px3 px3Var = new px3(context, ki6.M0(2131754962, null), false, false, gj7.w1(this.a).r4.h0.f(), wieVar);
        this.U1 = px3Var;
        px3Var.d.addTextChangedListener(new n0(this, (byte) 0));
        px3 px3Var2 = new px3(context, ki6.M0(2131754969, null), true, false, gj7.w1(this.a).r4.i0.f(), wieVar);
        this.V1 = px3Var2;
        px3Var2.setShowLimitWhenNear(Math.max(100, gj7.w1(this.a).r4.i0.f() / 2));
        px3Var2.d.addTextChangedListener(new n0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = aje.c6;
        wu9 W = aje.W(aje.u0(i3, wieVar), 24, 24);
        yje M3 = cke.M(i3);
        linearLayout.setBackground(W);
        cke.j(linearLayout, W, null, M3, wieVar);
        ji2 ji2Var = new ji2(24, wieVar, context);
        this.X1 = ji2Var;
        ji2Var.b(aje.b7, aje.d7, aje.e7);
        ji2Var.setDrawUnchecked(true);
        ji2Var.a(false, false);
        ji2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ji2Var, nqh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        cke.X(textView, aje.k5, wieVar);
        du2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, nqh.t(-2, -2, 16, 9, 0, 0, 0));
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final r0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r0 r0Var = this.b;
                switch (b) {
                    case 0:
                        r0Var.dismiss();
                        return;
                    case 1:
                        r0Var.U0();
                        return;
                    default:
                        ji2 ji2Var2 = r0Var.X1;
                        ji2Var2.a(!ji2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.W1 = frameLayout3;
        frameLayout3.addView(linearLayout, nqh.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = aje.U6;
        this.d0 = i4;
        p0(aje.u0(i4, this.K0));
        kf9 kf9Var = this.m1;
        int i5 = this.v0;
        kf9Var.setPadding(i5, 0, i5, nm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new k0(this, wieVar, (byte) 0));
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        this.t1 = 0.35f;
        this.R0 = true;
        this.H1 = true;
        o0 o0Var = new o0(this);
        o0Var.m = false;
        o0Var.C = false;
        o0Var.o(h63.h);
        o0Var.n(350L);
        this.m1.setItemAnimator(o0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        frameLayout4.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, aje.u0(i4, this.K0)), aje.u0(i4, this.K0), aje.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = nqh.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.Z1 = frameLayout5;
        FrameLayout.LayoutParams d = nqh.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        v61 h = emb.h(24, wieVar, context, true);
        this.a2 = h;
        h.setText(ki6.M0(2131754978, null));
        h.setOnClickListener(new s(this, wieVar, (byte) 1));
        frameLayout4.addView(h, nqh.e(-1, 48, 119));
        V0();
        this.h2.O(false);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, true, new d(this, (byte) 2), this.K0);
        this.h2 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.d2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return ki6.M0(i, null);
    }

    public final void U0() {
        if (this.c2 != null) {
            return;
        }
        p0 p0Var = new p0(this, getContext(), Integer.valueOf(nm.M(150.0f)), this.K0, r6);
        p0Var.setSelected(this.b2);
        p0Var.setSaveState(1);
        q0 q0Var = new q0(this, p0Var);
        this.c2 = q0Var;
        m9a[] m9aVarArr = {q0Var};
        q0Var.showAsDropDown(this.S1, nm.M(150.0f), -nm.M(390.0f), 80);
        m9aVarArr[0].a();
    }

    public final void V0() {
        boolean z;
        if (this.b2 != null && this.U1.getText().length() > 0 && this.V1.getText().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.a2.setEnabled(z);
    }

    public final void W0() {
        this.g2 = 0;
        Long l = this.b2;
        cg0 cg0Var = this.T1;
        if (l == null) {
            cg0Var.setImageResource(2131231900);
            cg0Var.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.Q5, this.K0), PorterDuff.Mode.SRC_IN));
            return;
        }
        cg0Var.setAnimatedEmojiDrawable(new cn(4, this.a, this.b2.longValue()));
        cg0Var.setColorFilter(null);
        cg0Var.setEmojiColorFilter(new PorterDuffColorFilter(aje.u0(aje.d5, this.K0), PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void k0(float f) {
        super.k0(f);
        this.Y1.setTranslationY(f);
    }

    @Override
    public final void m0() {
        int i;
        try {
            super.m0();
            int u0 = aje.u0(aje.U6, this.K0);
            if (u0 != this.i2) {
                this.i2 = u0;
                p0(u0);
                this.Y1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        cg0 cg0Var = this.T1;
        if (cg0Var != null) {
            try {
                if (this.b2 == null) {
                    i = aje.Q5;
                } else {
                    i = aje.d5;
                }
                int u02 = aje.u0(i, this.K0);
                if (u02 != this.g2) {
                    this.g2 = u02;
                    if (this.b2 == null) {
                        cg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    } else {
                        cg0Var.setEmojiColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        }
    }
}
