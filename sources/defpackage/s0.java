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
public final class s0 extends sz0 {
    public final FrameLayout O1;
    public final FrameLayout P1;
    public final mf0 Q1;
    public final bx3 R1;
    public final bx3 S1;
    public final FrameLayout T1;
    public final yi2 U1;
    public final FrameLayout V1;
    public final FrameLayout W1;
    public final l61 X1;
    public Long Y1;
    public r0 Z1;
    public TL_aicompose.TL_aiComposeTone a2;
    public h b2;
    public h c2;
    public int d2;
    public jmc e2;
    public int f2;

    public s0(Context context, k0c k0cVar) {
        super(context, null, true, false, 2, k0cVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231277);
        int i = p0c.A6;
        r1c.s(imageView, i, k0cVar, PorterDuff.Mode.SRC_ATOP);
        tx9 d0 = p0c.d0(p0c.p1(0.1f, p0c.u0(i, this.H0)), 1, -1);
        n1c K = r1c.K(0.1f, i);
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, K, k0cVar);
        this.k1.addView(imageView, o6f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        cdf.b(imageView, 0.1f, 1.5f);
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
                        s0Var.U0();
                        return;
                    default:
                        yi2 yi2Var = s0Var.U1;
                        yi2Var.a(!yi2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P1 = frameLayout2;
        int M = bm.M(100.0f);
        int i2 = p0c.X5;
        ShapeDrawable I = p0c.I(M, p0c.u0(i2, k0cVar));
        n1c M2 = r1c.M(i2);
        frameLayout2.setBackground(I);
        r1c.j(frameLayout2, I, M2, null, k0cVar);
        cdf.a(frameLayout2);
        frameLayout.addView(frameLayout2, o6f.e(100, 100, 17));
        mf0 mf0Var = new mf0(context);
        this.Q1 = mf0Var;
        W0();
        frameLayout2.addView(mf0Var, o6f.e(64, 64, 17));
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
                        s0Var.U0();
                        return;
                    default:
                        yi2 yi2Var = s0Var.U1;
                        yi2Var.a(!yi2Var.a.q, true);
                        return;
                }
            }
        });
        bx3 bx3Var = new bx3(context, wi6.M0(2131754962, null), false, false, pk7.u1(this.a).n4.i0.f(), k0cVar);
        this.R1 = bx3Var;
        bx3Var.d.addTextChangedListener(new o0(this, (byte) 0));
        bx3 bx3Var2 = new bx3(context, wi6.M0(2131754969, null), true, false, pk7.u1(this.a).n4.j0.f(), k0cVar);
        this.S1 = bx3Var2;
        bx3Var2.setShowLimitWhenNear(Math.max(100, pk7.u1(this.a).n4.j0.f() / 2));
        bx3Var2.d.addTextChangedListener(new o0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = p0c.c6;
        tx9 W = p0c.W(p0c.u0(i3, k0cVar), 24, 24);
        n1c M3 = r1c.M(i3);
        linearLayout.setBackground(W);
        r1c.j(linearLayout, W, null, M3, k0cVar);
        yi2 yi2Var = new yi2(24, k0cVar, context);
        this.U1 = yi2Var;
        yi2Var.b(p0c.b7, p0c.d7, p0c.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yi2Var, o6f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        r1c.X(textView, p0c.k5, k0cVar);
        xu2.p(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, o6f.t(-2, -2, 16, 9, 0, 0, 0));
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
                        s0Var.U0();
                        return;
                    default:
                        yi2 yi2Var2 = s0Var.U1;
                        yi2Var2.a(!yi2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.T1 = frameLayout3;
        frameLayout3.addView(linearLayout, o6f.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = p0c.U6;
        this.a0 = i4;
        p0(p0c.u0(i4, this.H0));
        bi9 bi9Var = this.j1;
        int i5 = this.s0;
        bi9Var.setPadding(i5, 0, i5, bm.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.z1();
        this.j1.setOnItemClickListener(new l0(this, k0cVar, (byte) 0));
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        this.q1 = 0.35f;
        this.O0 = true;
        this.E1 = true;
        p0 p0Var = new p0(this);
        p0Var.m = false;
        p0Var.C = false;
        p0Var.o(a73.h);
        p0Var.n(350L);
        this.j1.setItemAnimator(p0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        frameLayout4.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, p0c.u0(i4, this.H0)), p0c.u0(i4, this.H0), p0c.u0(i4, this.H0)}));
        FrameLayout.LayoutParams e = o6f.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.W1 = frameLayout5;
        FrameLayout.LayoutParams d = o6f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        l61 i10 = m0c.i(24, k0cVar, context, true);
        this.X1 = i10;
        i10.setText(wi6.M0(2131754978, null));
        i10.setOnClickListener(new t(this, k0cVar, (byte) 1));
        frameLayout4.addView(i10, o6f.e(-1, 48, 119));
        V0();
        this.e2.O(false);
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, true, new c(this, (byte) 2), this.H0);
        this.e2 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.a2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return wi6.M0(i, null);
    }

    public final void U0() {
        if (this.Z1 != null) {
            return;
        }
        q0 q0Var = new q0(this, getContext(), Integer.valueOf(bm.M(150.0f)), this.H0, r6);
        q0Var.setSelected(this.Y1);
        q0Var.setSaveState(1);
        r0 r0Var = new r0(this, q0Var);
        this.Z1 = r0Var;
        zba[] zbaVarArr = {r0Var};
        r0Var.showAsDropDown(this.P1, bm.M(150.0f), -bm.M(390.0f), 80);
        zbaVarArr[0].a();
    }

    public final void V0() {
        boolean z;
        if (this.Y1 != null && this.R1.getText().length() > 0 && this.S1.getText().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.X1.setEnabled(z);
    }

    public final void W0() {
        this.d2 = 0;
        Long l = this.Y1;
        mf0 mf0Var = this.Q1;
        if (l == null) {
            mf0Var.setImageResource(2131231899);
            mf0Var.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.Q5, this.H0), PorterDuff.Mode.SRC_IN));
            return;
        }
        mf0Var.setAnimatedEmojiDrawable(new qm(4, this.a, this.Y1.longValue()));
        mf0Var.setColorFilter(null);
        mf0Var.setEmojiColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.d5, this.H0), PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void j0(float f) {
        super.j0(f);
        this.V1.setTranslationY(f);
    }

    @Override
    public final void l0() {
        int i;
        try {
            super.l0();
            int u0 = p0c.u0(p0c.U6, this.H0);
            if (u0 != this.f2) {
                this.f2 = u0;
                p0(u0);
                this.V1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        mf0 mf0Var = this.Q1;
        if (mf0Var != null) {
            try {
                if (this.Y1 == null) {
                    i = p0c.Q5;
                } else {
                    i = p0c.d5;
                }
                int u02 = p0c.u0(i, this.H0);
                if (u02 != this.d2) {
                    this.d2 = u02;
                    if (this.Y1 == null) {
                        mf0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    } else {
                        mf0Var.setEmojiColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
    }
}
