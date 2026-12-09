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
    public final lf0 Q1;
    public final lw3 R1;
    public final lw3 S1;
    public final FrameLayout T1;
    public final mi2 U1;
    public final FrameLayout V1;
    public final FrameLayout W1;
    public final l61 X1;
    public Long Y1;
    public r0 Z1;
    public TL_aicompose.TL_aiComposeTone a2;
    public h b2;
    public h c2;
    public int d2;
    public bic e2;
    public int f2;

    public s0(Context context, iwb iwbVar) {
        super(context, null, true, false, 2, iwbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i = nwb.G6;
        lxb.s(imageView, i, iwbVar, PorterDuff.Mode.SRC_ATOP);
        pg0 f0 = nwb.f0(nwb.r1(0.1f, nwb.w0(i, this.H0)), 1, -1);
        hxb K = lxb.K(0.1f, i);
        imageView.setBackground(f0);
        lxb.j(imageView, f0, null, K, iwbVar);
        this.k1.addView(imageView, k1f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        w7f.b(imageView, 0.1f, 1.5f);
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
                        mi2 mi2Var = s0Var.U1;
                        mi2Var.a(!mi2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P1 = frameLayout2;
        int M = bm.M(100.0f);
        int i2 = nwb.d6;
        ShapeDrawable K2 = nwb.K(M, nwb.w0(i2, iwbVar));
        hxb M2 = lxb.M(i2);
        frameLayout2.setBackground(K2);
        lxb.j(frameLayout2, K2, M2, null, iwbVar);
        w7f.a(frameLayout2);
        frameLayout.addView(frameLayout2, k1f.e(100, 100, 17));
        lf0 lf0Var = new lf0(context);
        this.Q1 = lf0Var;
        V0();
        frameLayout2.addView(lf0Var, k1f.e(64, 64, 17));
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
                        mi2 mi2Var = s0Var.U1;
                        mi2Var.a(!mi2Var.a.q, true);
                        return;
                }
            }
        });
        lw3 lw3Var = new lw3(context, kh6.M0(2131754962, null), false, false, xi7.s1(this.a).n4.d0.f(), iwbVar);
        this.R1 = lw3Var;
        lw3Var.d.addTextChangedListener(new o0(this, (byte) 0));
        lw3 lw3Var2 = new lw3(context, kh6.M0(2131754969, null), true, false, xi7.s1(this.a).n4.e0.f(), iwbVar);
        this.S1 = lw3Var2;
        lw3Var2.setShowLimitWhenNear(Math.max(100, xi7.s1(this.a).n4.e0.f() / 2));
        lw3Var2.d.addTextChangedListener(new o0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = nwb.i6;
        pg0 Y = nwb.Y(nwb.w0(i3, iwbVar), 24, 24);
        hxb M3 = lxb.M(i3);
        linearLayout.setBackground(Y);
        lxb.j(linearLayout, Y, null, M3, iwbVar);
        mi2 mi2Var = new mi2(24, iwbVar, context);
        this.U1 = mi2Var;
        mi2Var.b(nwb.h7, nwb.j7, nwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(mi2Var, k1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        lxb.X(textView, nwb.q5, iwbVar);
        lu2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, k1f.t(-2, -2, 16, 9, 0, 0, 0));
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
                        mi2 mi2Var2 = s0Var.U1;
                        mi2Var2.a(!mi2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.T1 = frameLayout3;
        frameLayout3.addView(linearLayout, k1f.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = nwb.a7;
        this.a0 = i4;
        o0(nwb.w0(i4, this.H0));
        hf9 hf9Var = this.j1;
        int i5 = this.s0;
        hf9Var.setPadding(i5, 0, i5, bm.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.y1();
        this.j1.setOnItemClickListener(new l0(this, iwbVar, (byte) 0));
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        this.q1 = 0.35f;
        this.O0 = true;
        this.E1 = true;
        p0 p0Var = new p0(this);
        p0Var.m = false;
        p0Var.C = false;
        p0Var.o(t63.h);
        p0Var.n(350L);
        this.j1.setItemAnimator(p0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        frameLayout4.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{nwb.r1(0.0f, nwb.w0(i4, this.H0)), nwb.w0(i4, this.H0), nwb.w0(i4, this.H0)}));
        FrameLayout.LayoutParams e = k1f.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.W1 = frameLayout5;
        FrameLayout.LayoutParams d = k1f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        l61 i10 = kwb.i(24, iwbVar, context, true);
        this.X1 = i10;
        i10.setText(kh6.M0(2131754978, null));
        i10.setOnClickListener(new t(this, iwbVar, (byte) 1));
        frameLayout4.addView(i10, k1f.e(-1, 48, 119));
        U0();
        this.e2.O(false);
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, true, new c(this, (byte) 2), this.H0);
        this.e2 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.a2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return kh6.M0(i, null);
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
        c9a[] c9aVarArr = {r0Var};
        r0Var.showAsDropDown(this.P1, bm.M(150.0f), -bm.M(390.0f), 80);
        c9aVarArr[0].a();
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
        lf0 lf0Var = this.Q1;
        if (l == null) {
            lf0Var.setImageResource(2131231895);
            lf0Var.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.W5, this.H0), PorterDuff.Mode.SRC_IN));
            return;
        }
        lf0Var.setAnimatedEmojiDrawable(new qm(4, this.a, this.Y1.longValue()));
        lf0Var.setColorFilter(null);
        lf0Var.setEmojiColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.j5, this.H0), PorterDuff.Mode.SRC_IN));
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
            int w0 = nwb.w0(nwb.a7, this.H0);
            if (w0 != this.f2) {
                this.f2 = w0;
                o0(w0);
                this.V1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{nwb.r1(0.0f, w0), w0, w0}));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        lf0 lf0Var = this.Q1;
        if (lf0Var != null) {
            try {
                if (this.Y1 == null) {
                    i = nwb.W5;
                } else {
                    i = nwb.j5;
                }
                int w02 = nwb.w0(i, this.H0);
                if (w02 != this.d2) {
                    this.d2 = w02;
                    if (this.Y1 == null) {
                        lf0Var.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
                    } else {
                        lf0Var.setEmojiColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                mf4.g(e2, true);
            }
        }
    }
}
