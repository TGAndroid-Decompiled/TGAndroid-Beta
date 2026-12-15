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
public final class s0 extends wz0 {
    public final FrameLayout O1;
    public final FrameLayout P1;
    public final mf0 Q1;
    public final ax3 R1;
    public final ax3 S1;
    public final FrameLayout T1;
    public final yi2 U1;
    public final FrameLayout V1;
    public final FrameLayout W1;
    public final o61 X1;
    public Long Y1;
    public r0 Z1;
    public TL_aicompose.TL_aiComposeTone a2;
    public h b2;
    public h c2;
    public int d2;
    public tjc e2;
    public int f2;

    public s0(Context context, ayb aybVar) {
        super(context, null, true, false, 2, aybVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i = eyb.A6;
        gzb.s(imageView, i, aybVar, PorterDuff.Mode.SRC_ATOP);
        xv9 c0 = eyb.c0(eyb.p1(0.1f, eyb.u0(i, this.H0)), 1, -1);
        czb K = gzb.K(0.1f, i);
        imageView.setBackground(c0);
        gzb.j(imageView, c0, null, K, aybVar);
        this.k1.addView(imageView, j3f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        t9f.b(imageView, 0.1f, 1.5f);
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
                        s0Var.T0();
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
        int i2 = eyb.X5;
        ShapeDrawable H = eyb.H(M, eyb.u0(i2, aybVar));
        czb M2 = gzb.M(i2);
        frameLayout2.setBackground(H);
        gzb.j(frameLayout2, H, M2, null, aybVar);
        t9f.a(frameLayout2);
        frameLayout.addView(frameLayout2, j3f.e(100, 100, 17));
        mf0 mf0Var = new mf0(context);
        this.Q1 = mf0Var;
        V0();
        frameLayout2.addView(mf0Var, j3f.e(64, 64, 17));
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
                        s0Var.T0();
                        return;
                    default:
                        yi2 yi2Var = s0Var.U1;
                        yi2Var.a(!yi2Var.a.q, true);
                        return;
                }
            }
        });
        ax3 ax3Var = new ax3(context, ii6.M0(2131754962, null), false, false, mj7.s1(this.a).n4.d0.f(), aybVar);
        this.R1 = ax3Var;
        ax3Var.d.addTextChangedListener(new o0(this, (byte) 0));
        ax3 ax3Var2 = new ax3(context, ii6.M0(2131754969, null), true, false, mj7.s1(this.a).n4.e0.f(), aybVar);
        this.S1 = ax3Var2;
        ax3Var2.setShowLimitWhenNear(Math.max(100, mj7.s1(this.a).n4.e0.f() / 2));
        ax3Var2.d.addTextChangedListener(new o0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = eyb.c6;
        xv9 V = eyb.V(eyb.u0(i3, aybVar), 24, 24);
        czb M3 = gzb.M(i3);
        linearLayout.setBackground(V);
        gzb.j(linearLayout, V, null, M3, aybVar);
        yi2 yi2Var = new yi2(24, aybVar, context);
        this.U1 = yi2Var;
        yi2Var.b(eyb.b7, eyb.d7, eyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yi2Var, j3f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        gzb.X(textView, eyb.k5, aybVar);
        zu2.p(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, j3f.t(-2, -2, 16, 9, 0, 0, 0));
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
                        s0Var.T0();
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
        frameLayout3.addView(linearLayout, j3f.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = eyb.U6;
        this.a0 = i4;
        o0(eyb.u0(i4, this.H0));
        eg9 eg9Var = this.j1;
        int i5 = this.s0;
        eg9Var.setPadding(i5, 0, i5, bm.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.y1();
        this.j1.setOnItemClickListener(new l0(this, aybVar, (byte) 0));
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        this.q1 = 0.35f;
        this.O0 = true;
        this.E1 = true;
        p0 p0Var = new p0(this);
        p0Var.m = false;
        p0Var.C = false;
        p0Var.o(f73.h);
        p0Var.n(350L);
        this.j1.setItemAnimator(p0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        frameLayout4.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eyb.p1(0.0f, eyb.u0(i4, this.H0)), eyb.u0(i4, this.H0), eyb.u0(i4, this.H0)}));
        FrameLayout.LayoutParams e = j3f.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.W1 = frameLayout5;
        FrameLayout.LayoutParams d = j3f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        o61 i10 = l4c.i(24, aybVar, context, true);
        this.X1 = i10;
        i10.setText(ii6.M0(2131754978, null));
        i10.setOnClickListener(new t(this, aybVar, (byte) 1));
        frameLayout4.addView(i10, j3f.e(-1, 48, 119));
        U0();
        this.e2.O(false);
    }

    @Override
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(eg9Var, getContext(), this.a, 0, true, new c(this, (byte) 2), this.H0);
        this.e2 = tjcVar;
        tjcVar.r = false;
        return tjcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.a2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return ii6.M0(i, null);
    }

    public final void T0() {
        if (this.Z1 != null) {
            return;
        }
        q0 q0Var = new q0(this, getContext(), Integer.valueOf(bm.M(150.0f)), this.H0, r6);
        q0Var.setSelected(this.Y1);
        q0Var.setSaveState(1);
        r0 r0Var = new r0(this, q0Var);
        this.Z1 = r0Var;
        caa[] caaVarArr = {r0Var};
        r0Var.showAsDropDown(this.P1, bm.M(150.0f), -bm.M(390.0f), 80);
        caaVarArr[0].a();
    }

    public final void U0() {
        boolean z;
        if (this.Y1 != null && this.R1.getText().length() > 0 && this.S1.getText().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.X1.setEnabled(z);
    }

    public final void V0() {
        this.d2 = 0;
        Long l = this.Y1;
        mf0 mf0Var = this.Q1;
        if (l == null) {
            mf0Var.setImageResource(2131231895);
            mf0Var.setColorFilter(new PorterDuffColorFilter(eyb.u0(eyb.Q5, this.H0), PorterDuff.Mode.SRC_IN));
            return;
        }
        mf0Var.setAnimatedEmojiDrawable(new qm(4, this.a, this.Y1.longValue()));
        mf0Var.setColorFilter(null);
        mf0Var.setEmojiColorFilter(new PorterDuffColorFilter(eyb.u0(eyb.d5, this.H0), PorterDuff.Mode.SRC_IN));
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
            int u0 = eyb.u0(eyb.U6, this.H0);
            if (u0 != this.f2) {
                this.f2 = u0;
                o0(u0);
                this.V1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eyb.p1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        mf0 mf0Var = this.Q1;
        if (mf0Var != null) {
            try {
                if (this.Y1 == null) {
                    i = eyb.Q5;
                } else {
                    i = eyb.d5;
                }
                int u02 = eyb.u0(i, this.H0);
                if (u02 != this.d2) {
                    this.d2 = u02;
                    if (this.Y1 == null) {
                        mf0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    } else {
                        mf0Var.setEmojiColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        }
    }
}
