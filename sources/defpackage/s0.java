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
public final class s0 extends mz0 {
    public final FrameLayout O1;
    public final FrameLayout P1;
    public final bf0 Q1;
    public final dw3 R1;
    public final dw3 S1;
    public final FrameLayout T1;
    public final di2 U1;
    public final FrameLayout V1;
    public final FrameLayout W1;
    public final b61 X1;
    public Long Y1;
    public r0 Z1;
    public TL_aicompose.TL_aiComposeTone a2;
    public h b2;
    public h c2;
    public int d2;
    public ahc e2;
    public int f2;

    public s0(Context context, hvb hvbVar) {
        super(context, null, true, false, 2, hvbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i = lvb.G6;
        jwb.s(imageView, i, hvbVar, PorterDuff.Mode.SRC_ATOP);
        fg0 f0 = lvb.f0(lvb.p1(0.1f, lvb.v0(i, this.H0)), 1, -1);
        fwb K = jwb.K(0.1f, i);
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, K, hvbVar);
        this.k1.addView(imageView, j0f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        x6f.b(imageView, 0.1f, 1.5f);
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
                        di2 di2Var = s0Var.U1;
                        di2Var.a(!di2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P1 = frameLayout2;
        int M = pl.M(100.0f);
        int i2 = lvb.d6;
        ShapeDrawable K2 = lvb.K(M, lvb.v0(i2, hvbVar));
        fwb M2 = jwb.M(i2);
        frameLayout2.setBackground(K2);
        jwb.j(frameLayout2, K2, M2, null, hvbVar);
        x6f.a(frameLayout2);
        frameLayout.addView(frameLayout2, j0f.e(100, 100, 17));
        bf0 bf0Var = new bf0(context);
        this.Q1 = bf0Var;
        V0();
        frameLayout2.addView(bf0Var, j0f.e(64, 64, 17));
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
                        di2 di2Var = s0Var.U1;
                        di2Var.a(!di2Var.a.q, true);
                        return;
                }
            }
        });
        dw3 dw3Var = new dw3(context, ag6.M0(2131754962, null), false, false, kh7.s1(this.a).n4.d0.f(), hvbVar);
        this.R1 = dw3Var;
        dw3Var.d.addTextChangedListener(new o0(this, (byte) 0));
        dw3 dw3Var2 = new dw3(context, ag6.M0(2131754969, null), true, false, kh7.s1(this.a).n4.e0.f(), hvbVar);
        this.S1 = dw3Var2;
        dw3Var2.setShowLimitWhenNear(Math.max(100, kh7.s1(this.a).n4.e0.f() / 2));
        dw3Var2.d.addTextChangedListener(new o0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = lvb.i6;
        fg0 Y = lvb.Y(lvb.v0(i3, hvbVar), 24, 24);
        fwb M3 = jwb.M(i3);
        linearLayout.setBackground(Y);
        jwb.j(linearLayout, Y, null, M3, hvbVar);
        di2 di2Var = new di2(24, hvbVar, context);
        this.U1 = di2Var;
        di2Var.b(lvb.h7, lvb.j7, lvb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(false, false);
        di2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(di2Var, j0f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        jwb.X(textView, lvb.q5, hvbVar);
        zt2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, j0f.t(-2, -2, 16, 9, 0, 0, 0));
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
                        di2 di2Var2 = s0Var.U1;
                        di2Var2.a(!di2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.T1 = frameLayout3;
        frameLayout3.addView(linearLayout, j0f.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = lvb.a7;
        this.a0 = i4;
        o0(lvb.v0(i4, this.H0));
        td9 td9Var = this.j1;
        int i5 = this.s0;
        td9Var.setPadding(i5, 0, i5, pl.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.x1();
        this.j1.setOnItemClickListener(new l0(this, hvbVar, (byte) 0));
        this.B1 = false;
        this.A1 = pl.M(12.0f);
        this.q1 = 0.35f;
        this.O0 = true;
        this.E1 = true;
        p0 p0Var = new p0(this);
        p0Var.m = false;
        p0Var.C = false;
        p0Var.o(j63.h);
        p0Var.n(350L);
        this.j1.setItemAnimator(p0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        frameLayout4.setPadding(pl.M(12.0f), pl.M(6.0f), pl.M(12.0f), pl.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lvb.p1(0.0f, lvb.v0(i4, this.H0)), lvb.v0(i4, this.H0), lvb.v0(i4, this.H0)}));
        FrameLayout.LayoutParams e = j0f.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.W1 = frameLayout5;
        FrameLayout.LayoutParams d = j0f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        b61 i10 = wub.i(24, hvbVar, context, true);
        this.X1 = i10;
        i10.setText(ag6.M0(2131754978, null));
        i10.setOnClickListener(new t(this, hvbVar, (byte) 1));
        frameLayout4.addView(i10, j0f.e(-1, 48, 119));
        U0();
        this.e2.O(false);
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.a, 0, true, new c(this, (byte) 2), this.H0);
        this.e2 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.a2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return ag6.M0(i, null);
    }

    public final void T0() {
        if (this.Z1 != null) {
            return;
        }
        q0 q0Var = new q0(this, getContext(), Integer.valueOf(pl.M(150.0f)), this.H0, r6);
        q0Var.setSelected(this.Y1);
        q0Var.setSaveState(1);
        r0 r0Var = new r0(this, q0Var);
        this.Z1 = r0Var;
        w7a[] w7aVarArr = {r0Var};
        r0Var.showAsDropDown(this.P1, pl.M(150.0f), -pl.M(390.0f), 80);
        w7aVarArr[0].a();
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
        bf0 bf0Var = this.Q1;
        if (l == null) {
            bf0Var.setImageResource(2131231894);
            bf0Var.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.W5, this.H0), PorterDuff.Mode.SRC_IN));
            return;
        }
        bf0Var.setAnimatedEmojiDrawable(new em(4, this.a, this.Y1.longValue()));
        bf0Var.setColorFilter(null);
        bf0Var.setEmojiColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.j5, this.H0), PorterDuff.Mode.SRC_IN));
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
            int v0 = lvb.v0(lvb.a7, this.H0);
            if (v0 != this.f2) {
                this.f2 = v0;
                o0(v0);
                this.V1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lvb.p1(0.0f, v0), v0, v0}));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        bf0 bf0Var = this.Q1;
        if (bf0Var != null) {
            try {
                if (this.Y1 == null) {
                    i = lvb.W5;
                } else {
                    i = lvb.j5;
                }
                int v02 = lvb.v0(i, this.H0);
                if (v02 != this.d2) {
                    this.d2 = v02;
                    if (this.Y1 == null) {
                        bf0Var.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
                    } else {
                        bf0Var.setEmojiColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                ef4.g(e2, true);
            }
        }
    }
}
