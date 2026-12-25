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
public final class r0 extends j11 {
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final yg0 T1;
    public final t04 U1;
    public final t04 V1;
    public final FrameLayout W1;
    public final dl2 X1;
    public final FrameLayout Y1;
    public final FrameLayout Z1;
    public final d81 a2;
    public Long b2;
    public q0 c2;
    public TL_aicompose.TL_aiComposeTone d2;
    public g e2;
    public g f2;
    public int g2;
    public jtc h2;
    public int i2;

    public r0(Context context, z6c z6cVar) {
        super(context, null, true, false, 2, z6cVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        int i = d7c.A6;
        f8c.s(imageView, i, z6cVar, PorterDuff.Mode.SRC_ATOP);
        k3a d0 = d7c.d0(d7c.q1(0.1f, d7c.u0(i, this.K0)), 1, -1);
        b8c K = f8c.K(0.1f, i);
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, K, z6cVar);
        this.n1.addView(imageView, eff.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        slf.b(imageView, 0.1f, 1.5f);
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
                        dl2 dl2Var = r0Var.X1;
                        dl2Var.a(!dl2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        int M = cn.M(100.0f);
        int i2 = d7c.X5;
        ShapeDrawable I = d7c.I(M, d7c.u0(i2, z6cVar));
        b8c M2 = f8c.M(i2);
        frameLayout2.setBackground(I);
        f8c.j(frameLayout2, I, M2, null, z6cVar);
        slf.a(frameLayout2);
        frameLayout.addView(frameLayout2, eff.e(100, 100, 17));
        yg0 yg0Var = new yg0(context);
        this.T1 = yg0Var;
        W0();
        frameLayout2.addView(yg0Var, eff.e(64, 64, 17));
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
                        dl2 dl2Var = r0Var.X1;
                        dl2Var.a(!dl2Var.a.q, true);
                        return;
                }
            }
        });
        t04 t04Var = new t04(context, uo6.M0(2131754962, null), false, false, cq7.w1(this.a).r4.i0.f(), z6cVar);
        this.U1 = t04Var;
        t04Var.d.addTextChangedListener(new n0(this, (byte) 0));
        t04 t04Var2 = new t04(context, uo6.M0(2131754969, null), true, false, cq7.w1(this.a).r4.j0.f(), z6cVar);
        this.V1 = t04Var2;
        t04Var2.setShowLimitWhenNear(Math.max(100, cq7.w1(this.a).r4.j0.f() / 2));
        t04Var2.d.addTextChangedListener(new n0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = d7c.c6;
        k3a W = d7c.W(d7c.u0(i3, z6cVar), 24, 24);
        b8c M3 = f8c.M(i3);
        linearLayout.setBackground(W);
        f8c.j(linearLayout, W, null, M3, z6cVar);
        dl2 dl2Var = new dl2(24, z6cVar, context);
        this.X1 = dl2Var;
        dl2Var.b(d7c.b7, d7c.d7, d7c.e7);
        dl2Var.setDrawUnchecked(true);
        dl2Var.a(false, false);
        dl2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(dl2Var, eff.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        f8c.X(textView, d7c.k5, z6cVar);
        yw2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, eff.t(-2, -2, 16, 9, 0, 0, 0));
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
                        dl2 dl2Var2 = r0Var.X1;
                        dl2Var2.a(!dl2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.W1 = frameLayout3;
        frameLayout3.addView(linearLayout, eff.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = d7c.U6;
        this.d0 = i4;
        o0(d7c.u0(i4, this.K0));
        un9 un9Var = this.m1;
        int i5 = this.v0;
        un9Var.setPadding(i5, 0, i5, cn.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new k0(this, z6cVar, (byte) 0));
        this.E1 = false;
        this.D1 = cn.M(12.0f);
        this.t1 = 0.35f;
        this.R0 = true;
        this.H1 = true;
        o0 o0Var = new o0(this);
        o0Var.m = false;
        o0Var.C = false;
        o0Var.o(k93.h);
        o0Var.n(350L);
        this.m1.setItemAnimator(o0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        frameLayout4.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.q1(0.0f, d7c.u0(i4, this.K0)), d7c.u0(i4, this.K0), d7c.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = eff.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.Z1 = frameLayout5;
        FrameLayout.LayoutParams d = eff.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        d81 g = bxb.g(24, z6cVar, context, true);
        this.a2 = g;
        g.setText(uo6.M0(2131754978, null));
        g.setOnClickListener(new s(this, z6cVar, (byte) 1));
        frameLayout4.addView(g, eff.e(-1, 48, 119));
        V0();
        this.h2.O(false);
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, true, new c(this, (byte) 2), this.K0);
        this.h2 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.d2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return uo6.M0(i, null);
    }

    public final void U0() {
        if (this.c2 != null) {
            return;
        }
        p0 p0Var = new p0(this, getContext(), Integer.valueOf(cn.M(150.0f)), this.K0, r6);
        p0Var.setSelected(this.b2);
        p0Var.setSaveState(1);
        q0 q0Var = new q0(this, p0Var);
        this.c2 = q0Var;
        oia[] oiaVarArr = {q0Var};
        q0Var.showAsDropDown(this.S1, cn.M(150.0f), -cn.M(390.0f), 80);
        oiaVarArr[0].a();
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
        yg0 yg0Var = this.T1;
        if (l == null) {
            yg0Var.setImageResource(2131231900);
            yg0Var.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.Q5, this.K0), PorterDuff.Mode.SRC_IN));
            return;
        }
        yg0Var.setAnimatedEmojiDrawable(new rn(4, this.a, this.b2.longValue()));
        yg0Var.setColorFilter(null);
        yg0Var.setEmojiColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.d5, this.K0), PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void j0(float f) {
        super.j0(f);
        this.Y1.setTranslationY(f);
    }

    @Override
    public final void l0() {
        int i;
        try {
            super.l0();
            int u0 = d7c.u0(d7c.U6, this.K0);
            if (u0 != this.i2) {
                this.i2 = u0;
                o0(u0);
                this.Y1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        yg0 yg0Var = this.T1;
        if (yg0Var != null) {
            try {
                if (this.b2 == null) {
                    i = d7c.Q5;
                } else {
                    i = d7c.d5;
                }
                int u02 = d7c.u0(i, this.K0);
                if (u02 != this.g2) {
                    this.g2 = u02;
                    if (this.b2 == null) {
                        yg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    } else {
                        yg0Var.setEmojiColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
    }
}
