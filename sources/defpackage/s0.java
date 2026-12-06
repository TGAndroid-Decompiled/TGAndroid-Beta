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
public final class s0 extends rz0 {
    public final FrameLayout O1;
    public final FrameLayout P1;
    public final gf0 Q1;
    public final hw3 R1;
    public final hw3 S1;
    public final FrameLayout T1;
    public final ii2 U1;
    public final FrameLayout V1;
    public final FrameLayout W1;
    public final g61 X1;
    public Long Y1;
    public r0 Z1;
    public TL_aicompose.TL_aiComposeTone a2;
    public h b2;
    public h c2;
    public int d2;
    public hhc e2;
    public int f2;

    public s0(Context context, nvb nvbVar) {
        super(context, null, true, false, 2, nvbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i = svb.G6;
        qwb.s(imageView, i, nvbVar, PorterDuff.Mode.SRC_ATOP);
        kg0 f0 = svb.f0(svb.r1(0.1f, svb.w0(i, this.H0)), 1, -1);
        mwb K = qwb.K(0.1f, i);
        imageView.setBackground(f0);
        qwb.j(imageView, f0, null, K, nvbVar);
        this.k1.addView(imageView, n0f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        b7f.b(imageView, 0.1f, 1.5f);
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
                        ii2 ii2Var = s0Var.U1;
                        ii2Var.a(!ii2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P1 = frameLayout2;
        int M = ul.M(100.0f);
        int i2 = svb.d6;
        ShapeDrawable K2 = svb.K(M, svb.w0(i2, nvbVar));
        mwb M2 = qwb.M(i2);
        frameLayout2.setBackground(K2);
        qwb.j(frameLayout2, K2, M2, null, nvbVar);
        b7f.a(frameLayout2);
        frameLayout.addView(frameLayout2, n0f.e(100, 100, 17));
        gf0 gf0Var = new gf0(context);
        this.Q1 = gf0Var;
        V0();
        frameLayout2.addView(gf0Var, n0f.e(64, 64, 17));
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
                        ii2 ii2Var = s0Var.U1;
                        ii2Var.a(!ii2Var.a.q, true);
                        return;
                }
            }
        });
        hw3 hw3Var = new hw3(context, fg6.M0(2131754962, null), false, false, qh7.s1(this.a).n4.d0.f(), nvbVar);
        this.R1 = hw3Var;
        hw3Var.d.addTextChangedListener(new o0(this, (byte) 0));
        hw3 hw3Var2 = new hw3(context, fg6.M0(2131754969, null), true, false, qh7.s1(this.a).n4.e0.f(), nvbVar);
        this.S1 = hw3Var2;
        hw3Var2.setShowLimitWhenNear(Math.max(100, qh7.s1(this.a).n4.e0.f() / 2));
        hw3Var2.d.addTextChangedListener(new o0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(12.0f), ul.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = svb.i6;
        kg0 Y = svb.Y(svb.w0(i3, nvbVar), 24, 24);
        mwb M3 = qwb.M(i3);
        linearLayout.setBackground(Y);
        qwb.j(linearLayout, Y, null, M3, nvbVar);
        ii2 ii2Var = new ii2(24, nvbVar, context);
        this.U1 = ii2Var;
        ii2Var.b(svb.h7, svb.j7, svb.k7);
        ii2Var.setDrawUnchecked(true);
        ii2Var.a(false, false);
        ii2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ii2Var, n0f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        qwb.X(textView, svb.q5, nvbVar);
        gu2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, n0f.t(-2, -2, 16, 9, 0, 0, 0));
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
                        ii2 ii2Var2 = s0Var.U1;
                        ii2Var2.a(!ii2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.T1 = frameLayout3;
        frameLayout3.addView(linearLayout, n0f.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = svb.a7;
        this.a0 = i4;
        o0(svb.w0(i4, this.H0));
        ce9 ce9Var = this.j1;
        int i5 = this.s0;
        ce9Var.setPadding(i5, 0, i5, ul.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.y1();
        this.j1.setOnItemClickListener(new l0(this, nvbVar, (byte) 0));
        this.B1 = false;
        this.A1 = ul.M(12.0f);
        this.q1 = 0.35f;
        this.O0 = true;
        this.E1 = true;
        p0 p0Var = new p0(this);
        p0Var.m = false;
        p0Var.C = false;
        p0Var.o(n63.h);
        p0Var.n(350L);
        this.j1.setItemAnimator(p0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        frameLayout4.setPadding(ul.M(12.0f), ul.M(6.0f), ul.M(12.0f), ul.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{svb.r1(0.0f, svb.w0(i4, this.H0)), svb.w0(i4, this.H0), svb.w0(i4, this.H0)}));
        FrameLayout.LayoutParams e = n0f.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.W1 = frameLayout5;
        FrameLayout.LayoutParams d = n0f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        g61 i10 = pvb.i(24, nvbVar, context, true);
        this.X1 = i10;
        i10.setText(fg6.M0(2131754978, null));
        i10.setOnClickListener(new t(this, nvbVar, (byte) 1));
        frameLayout4.addView(i10, n0f.e(-1, 48, 119));
        U0();
        this.e2.O(false);
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, true, new c(this, (byte) 2), this.H0);
        this.e2 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.a2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return fg6.M0(i, null);
    }

    public final void T0() {
        if (this.Z1 != null) {
            return;
        }
        q0 q0Var = new q0(this, getContext(), Integer.valueOf(ul.M(150.0f)), this.H0, r6);
        q0Var.setSelected(this.Y1);
        q0Var.setSaveState(1);
        r0 r0Var = new r0(this, q0Var);
        this.Z1 = r0Var;
        h8a[] h8aVarArr = {r0Var};
        r0Var.showAsDropDown(this.P1, ul.M(150.0f), -ul.M(390.0f), 80);
        h8aVarArr[0].a();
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
        gf0 gf0Var = this.Q1;
        if (l == null) {
            gf0Var.setImageResource(2131231894);
            gf0Var.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.W5, this.H0), PorterDuff.Mode.SRC_IN));
            return;
        }
        gf0Var.setAnimatedEmojiDrawable(new jm(4, this.a, this.Y1.longValue()));
        gf0Var.setColorFilter(null);
        gf0Var.setEmojiColorFilter(new PorterDuffColorFilter(svb.w0(svb.j5, this.H0), PorterDuff.Mode.SRC_IN));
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
            int w0 = svb.w0(svb.a7, this.H0);
            if (w0 != this.f2) {
                this.f2 = w0;
                o0(w0);
                this.V1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{svb.r1(0.0f, w0), w0, w0}));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        gf0 gf0Var = this.Q1;
        if (gf0Var != null) {
            try {
                if (this.Y1 == null) {
                    i = svb.W5;
                } else {
                    i = svb.j5;
                }
                int w02 = svb.w0(i, this.H0);
                if (w02 != this.d2) {
                    this.d2 = w02;
                    if (this.Y1 == null) {
                        gf0Var.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
                    } else {
                        gf0Var.setEmojiColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                if4.g(e2, true);
            }
        }
    }
}
