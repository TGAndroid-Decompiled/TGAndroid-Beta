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
    public final nu3 V1;
    public final nu3 W1;
    public final FrameLayout X1;
    public final yg2 Y1;
    public final FrameLayout Z1;
    public final FrameLayout a2;
    public final d51 b2;
    public Long c2;
    public r0 d2;
    public TL_aicompose.TL_aiComposeTone e2;
    public h f2;
    public h g2;
    public int h2;
    public jdc i2;
    public int j2;

    public s0(Context context, trb trbVar) {
        super(context, null, true, false, 2, trbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i = xrb.G6;
        vsb.s(imageView, i, trbVar, PorterDuff.Mode.SRC_ATOP);
        hf0 f0 = xrb.f0(xrb.p1(0.1f, xrb.v0(i, this.J0)), 1, -1);
        rsb K = vsb.K(0.1f, i);
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, K, trbVar);
        this.o1.addView(imageView, rwe.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        c3f.b(imageView, 0.1f, 1.5f);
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
                        yg2 yg2Var = s0Var.Y1;
                        yg2Var.a(!yg2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T1 = frameLayout2;
        int M = hl.M(100.0f);
        int i2 = xrb.d6;
        ShapeDrawable K2 = xrb.K(M, xrb.v0(i2, trbVar));
        rsb M2 = vsb.M(i2);
        frameLayout2.setBackground(K2);
        vsb.j(frameLayout2, K2, M2, null, trbVar);
        c3f.a(frameLayout2);
        frameLayout.addView(frameLayout2, rwe.e(100, 100, 17));
        de0 de0Var = new de0(context);
        this.U1 = de0Var;
        b1();
        frameLayout2.addView(de0Var, rwe.e(64, 64, 17));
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
                        yg2 yg2Var = s0Var.Y1;
                        yg2Var.a(!yg2Var.a.q, true);
                        return;
                }
            }
        });
        nu3 nu3Var = new nu3(context, xd6.M0(2131754962, null), false, false, ef7.s1(this.a).l4.b0.f(), trbVar);
        this.V1 = nu3Var;
        nu3Var.d.addTextChangedListener(new o0(this, (byte) 0));
        nu3 nu3Var2 = new nu3(context, xd6.M0(2131754969, null), true, false, ef7.s1(this.a).l4.c0.f(), trbVar);
        this.W1 = nu3Var2;
        nu3Var2.setShowLimitWhenNear(Math.max(100, ef7.s1(this.a).l4.c0.f() / 2));
        nu3Var2.d.addTextChangedListener(new o0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(hl.M(12.0f), hl.M(8.0f), hl.M(12.0f), hl.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = xrb.i6;
        hf0 Y = xrb.Y(xrb.v0(i3, trbVar), 24, 24);
        rsb M3 = vsb.M(i3);
        linearLayout.setBackground(Y);
        vsb.j(linearLayout, Y, null, M3, trbVar);
        yg2 yg2Var = new yg2(24, trbVar, context);
        this.Y1 = yg2Var;
        yg2Var.b(xrb.h7, xrb.j7, xrb.k7);
        yg2Var.setDrawUnchecked(true);
        yg2Var.a(false, false);
        yg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yg2Var, rwe.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        vsb.X(textView, xrb.q5, trbVar);
        ls2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, rwe.t(-2, -2, 16, 9, 0, 0, 0));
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
                        yg2 yg2Var2 = s0Var.Y1;
                        yg2Var2.a(!yg2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        frameLayout3.addView(linearLayout, rwe.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = xrb.a7;
        this.b0 = i4;
        t0(xrb.v0(i4, this.J0));
        ra9 ra9Var = this.n1;
        int i5 = this.u0;
        ra9Var.setPadding(i5, 0, i5, hl.M(66.0f));
        this.n1.setClipToPadding(false);
        this.n1.u1();
        this.n1.setOnItemClickListener(new l0(this, trbVar, (byte) 0));
        this.F1 = false;
        this.E1 = hl.M(12.0f);
        this.u1 = 0.35f;
        this.Q0 = true;
        this.I1 = true;
        p0 p0Var = new p0(this);
        p0Var.m = false;
        p0Var.C = false;
        p0Var.o(v43.h);
        p0Var.n(350L);
        this.n1.setItemAnimator(p0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Z1 = frameLayout4;
        frameLayout4.setPadding(hl.M(12.0f), hl.M(6.0f), hl.M(12.0f), hl.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.p1(0.0f, xrb.v0(i4, this.J0)), xrb.v0(i4, this.J0), xrb.v0(i4, this.J0)}));
        FrameLayout.LayoutParams e = rwe.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.u0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.a2 = frameLayout5;
        FrameLayout.LayoutParams d = rwe.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.u0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        d51 i10 = irb.i(24, trbVar, context, true);
        this.b2 = i10;
        i10.setText(xd6.M0(2131754978, null));
        i10.setOnClickListener(new t(this, trbVar, (byte) 1));
        frameLayout4.addView(i10, rwe.e(-1, 48, 119));
        a1();
        this.i2.O(false);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, true, new c(this, (byte) 2), this.J0);
        this.i2 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        int i;
        if (this.e2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return xd6.M0(i, null);
    }

    public final void Z0() {
        if (this.d2 != null) {
            return;
        }
        q0 q0Var = new q0(this, getContext(), Integer.valueOf(hl.M(150.0f)), this.J0, r6);
        q0Var.setSelected(this.c2);
        q0Var.setSaveState(1);
        r0 r0Var = new r0(this, q0Var);
        this.d2 = r0Var;
        v4a[] v4aVarArr = {r0Var};
        r0Var.showAsDropDown(this.T1, hl.M(150.0f), -hl.M(390.0f), 80);
        v4aVarArr[0].a();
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
            de0Var.setColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.W5, this.J0), PorterDuff.Mode.SRC_IN));
            return;
        }
        de0Var.setAnimatedEmojiDrawable(new wl(4, this.a, this.c2.longValue()));
        de0Var.setColorFilter(null);
        de0Var.setEmojiColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.j5, this.J0), PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void o0(float f) {
        super.o0(f);
        this.Z1.setTranslationY(f);
    }

    @Override
    public final void q0() {
        int i;
        try {
            super.q0();
            int v0 = xrb.v0(xrb.a7, this.J0);
            if (v0 != this.j2) {
                this.j2 = v0;
                t0(v0);
                this.Z1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.p1(0.0f, v0), v0, v0}));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        de0 de0Var = this.U1;
        if (de0Var != null) {
            try {
                if (this.c2 == null) {
                    i = xrb.W5;
                } else {
                    i = xrb.j5;
                }
                int v02 = xrb.v0(i, this.J0);
                if (v02 != this.h2) {
                    this.h2 = v02;
                    if (this.c2 == null) {
                        de0Var.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
                    } else {
                        de0Var.setEmojiColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
        }
    }
}
