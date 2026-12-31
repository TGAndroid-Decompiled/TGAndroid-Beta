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
public final class r0 extends sz0 {
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final wf0 T1;
    public final zv3 U1;
    public final zv3 V1;
    public final FrameLayout W1;
    public final xg2 X1;
    public final FrameLayout Y1;
    public final FrameLayout Z1;
    public final k61 a2;
    public Long b2;
    public q0 c2;
    public kkb d2;
    public g e2;
    public g f2;
    public int g2;
    public kgf h2;
    public int i2;

    public r0(Context context, wue wueVar) {
        super(context, null, true, false, 2, wueVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        int i = ave.A6;
        bwe.s(imageView, i, wueVar, PorterDuff.Mode.SRC_ATOP);
        rq9 d0 = ave.d0(ave.q1(0.1f, ave.u0(i, this.K0)), 1, -1);
        xve K = bwe.K(0.1f, i);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, K, wueVar);
        this.n1.addView(imageView, g2i.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        u8i.b(imageView, 0.1f, 1.5f);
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
                        xg2 xg2Var = r0Var.X1;
                        xg2Var.a(!xg2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        int M = pm.M(100.0f);
        int i2 = ave.X5;
        ShapeDrawable I = ave.I(M, ave.u0(i2, wueVar));
        xve M2 = bwe.M(i2);
        frameLayout2.setBackground(I);
        bwe.j(frameLayout2, I, M2, null, wueVar);
        u8i.a(frameLayout2);
        frameLayout.addView(frameLayout2, g2i.e(100, 100, 17));
        wf0 wf0Var = new wf0(context);
        this.T1 = wf0Var;
        W0();
        frameLayout2.addView(wf0Var, g2i.e(64, 64, 17));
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
                        xg2 xg2Var = r0Var.X1;
                        xg2Var.a(!xg2Var.a.q, true);
                        return;
                }
            }
        });
        zv3 zv3Var = new zv3(context, rf6.M0(2131754962, null), false, false, gg7.w1(this.a).r4.i0.f(), wueVar);
        this.U1 = zv3Var;
        zv3Var.d.addTextChangedListener(new n0(this, (byte) 0));
        zv3 zv3Var2 = new zv3(context, rf6.M0(2131754969, null), true, false, gg7.w1(this.a).r4.j0.f(), wueVar);
        this.V1 = zv3Var2;
        zv3Var2.setShowLimitWhenNear(Math.max(100, gg7.w1(this.a).r4.j0.f() / 2));
        zv3Var2.d.addTextChangedListener(new n0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = ave.c6;
        rq9 W = ave.W(ave.u0(i3, wueVar), 24, 24);
        xve M3 = bwe.M(i3);
        linearLayout.setBackground(W);
        bwe.j(linearLayout, W, null, M3, wueVar);
        xg2 xg2Var = new xg2(24, wueVar, context);
        this.X1 = xg2Var;
        xg2Var.b(ave.b7, ave.d7, ave.e7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(xg2Var, g2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        bwe.X(textView, ave.k5, wueVar);
        os2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, g2i.t(-2, -2, 16, 9, 0, 0, 0));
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
                        xg2 xg2Var2 = r0Var.X1;
                        xg2Var2.a(!xg2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.W1 = frameLayout3;
        frameLayout3.addView(linearLayout, g2i.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = ave.U6;
        this.d0 = i4;
        o0(ave.u0(i4, this.K0));
        rb9 rb9Var = this.m1;
        int i5 = this.v0;
        rb9Var.setPadding(i5, 0, i5, pm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new k0(this, wueVar, (byte) 0));
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        this.t1 = 0.35f;
        this.R0 = true;
        this.H1 = true;
        o0 o0Var = new o0(this);
        o0Var.m = false;
        o0Var.C = false;
        o0Var.o(t43.h);
        o0Var.n(350L);
        this.m1.setItemAnimator(o0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        frameLayout4.setPadding(pm.M(12.0f), pm.M(6.0f), pm.M(12.0f), pm.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, ave.u0(i4, this.K0)), ave.u0(i4, this.K0), ave.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = g2i.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.Z1 = frameLayout5;
        FrameLayout.LayoutParams d = g2i.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        k61 i10 = loa.i(24, wueVar, context, true);
        this.a2 = i10;
        i10.setText(rf6.M0(2131754978, null));
        i10.setOnClickListener(new s(this, wueVar, (byte) 1));
        frameLayout4.addView(i10, g2i.e(-1, 48, 119));
        V0();
        this.h2.O(false);
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, true, new d(this, (byte) 2), this.K0);
        this.h2 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.d2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return rf6.M0(i, null);
    }

    public final void U0() {
        if (this.c2 != null) {
            return;
        }
        p0 p0Var = new p0(this, getContext(), Integer.valueOf(pm.M(150.0f)), this.K0, r6);
        p0Var.setSelected(this.b2);
        p0Var.setSaveState(1);
        q0 q0Var = new q0(this, p0Var);
        this.c2 = q0Var;
        h5a[] h5aVarArr = {q0Var};
        q0Var.showAsDropDown(this.S1, pm.M(150.0f), -pm.M(390.0f), 80);
        h5aVarArr[0].a();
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
        wf0 wf0Var = this.T1;
        if (l == null) {
            wf0Var.setImageResource(2131231900);
            wf0Var.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.Q5, this.K0), PorterDuff.Mode.SRC_IN));
            return;
        }
        wf0Var.setAnimatedEmojiDrawable(new en(4, this.a, this.b2.longValue()));
        wf0Var.setColorFilter(null);
        wf0Var.setEmojiColorFilter(new PorterDuffColorFilter(ave.u0(ave.d5, this.K0), PorterDuff.Mode.SRC_IN));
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
            int u0 = ave.u0(ave.U6, this.K0);
            if (u0 != this.i2) {
                this.i2 = u0;
                o0(u0);
                this.Y1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        wf0 wf0Var = this.T1;
        if (wf0Var != null) {
            try {
                if (this.b2 == null) {
                    i = ave.Q5;
                } else {
                    i = ave.d5;
                }
                int u02 = ave.u0(i, this.K0);
                if (u02 != this.g2) {
                    this.g2 = u02;
                    if (this.b2 == null) {
                        wf0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    } else {
                        wf0Var.setEmojiColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
    }
}
