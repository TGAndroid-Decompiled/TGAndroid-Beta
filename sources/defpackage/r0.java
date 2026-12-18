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
public final class r0 extends k01 {
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final xf0 T1;
    public final nz3 U1;
    public final nz3 V1;
    public final FrameLayout W1;
    public final ck2 X1;
    public final FrameLayout Y1;
    public final FrameLayout Z1;
    public final f71 a2;
    public Long b2;
    public q0 c2;
    public TL_aicompose.TL_aiComposeTone d2;
    public g e2;
    public g f2;
    public int g2;
    public ksc h2;
    public int i2;

    public r0(Context context, f6c f6cVar) {
        super(context, null, true, false, 2, f6cVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231277);
        int i = j6c.A6;
        m7c.s(imageView, i, f6cVar, PorterDuff.Mode.SRC_ATOP);
        w2a c0 = j6c.c0(j6c.p1(0.1f, j6c.u0(i, this.K0)), 1, -1);
        i7c K = m7c.K(0.1f, i);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, K, f6cVar);
        this.n1.addView(imageView, zdf.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        nkf.b(imageView, 0.1f, 1.5f);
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
                        r0Var.T0();
                        return;
                    default:
                        ck2 ck2Var = r0Var.X1;
                        ck2Var.a(!ck2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        int M = cm.M(100.0f);
        int i2 = j6c.X5;
        ShapeDrawable H = j6c.H(M, j6c.u0(i2, f6cVar));
        i7c M2 = m7c.M(i2);
        frameLayout2.setBackground(H);
        m7c.j(frameLayout2, H, M2, null, f6cVar);
        nkf.a(frameLayout2);
        frameLayout.addView(frameLayout2, zdf.e(100, 100, 17));
        xf0 xf0Var = new xf0(context);
        this.T1 = xf0Var;
        V0();
        frameLayout2.addView(xf0Var, zdf.e(64, 64, 17));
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
                        r0Var.T0();
                        return;
                    default:
                        ck2 ck2Var = r0Var.X1;
                        ck2Var.a(!ck2Var.a.q, true);
                        return;
                }
            }
        });
        nz3 nz3Var = new nz3(context, on6.M0(2131754962, null), false, false, ep7.s1(this.a).q4.e0.f(), f6cVar);
        this.U1 = nz3Var;
        nz3Var.d.addTextChangedListener(new n0(this, (byte) 0));
        nz3 nz3Var2 = new nz3(context, on6.M0(2131754969, null), true, false, ep7.s1(this.a).q4.f0.f(), f6cVar);
        this.V1 = nz3Var2;
        nz3Var2.setShowLimitWhenNear(Math.max(100, ep7.s1(this.a).q4.f0.f() / 2));
        nz3Var2.d.addTextChangedListener(new n0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(12.0f), cm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = j6c.c6;
        w2a V = j6c.V(j6c.u0(i3, f6cVar), 24, 24);
        i7c M3 = m7c.M(i3);
        linearLayout.setBackground(V);
        m7c.j(linearLayout, V, null, M3, f6cVar);
        ck2 ck2Var = new ck2(24, f6cVar, context);
        this.X1 = ck2Var;
        ck2Var.b(j6c.b7, j6c.d7, j6c.e7);
        ck2Var.setDrawUnchecked(true);
        ck2Var.a(false, false);
        ck2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ck2Var, zdf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        m7c.X(textView, j6c.k5, f6cVar);
        xv2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, zdf.t(-2, -2, 16, 9, 0, 0, 0));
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
                        r0Var.T0();
                        return;
                    default:
                        ck2 ck2Var2 = r0Var.X1;
                        ck2Var2.a(!ck2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.W1 = frameLayout3;
        frameLayout3.addView(linearLayout, zdf.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = j6c.U6;
        this.d0 = i4;
        n0(j6c.u0(i4, this.K0));
        bn9 bn9Var = this.m1;
        int i5 = this.v0;
        bn9Var.setPadding(i5, 0, i5, cm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.y1();
        this.m1.setOnItemClickListener(new k0(this, f6cVar, (byte) 0));
        this.E1 = false;
        this.D1 = cm.M(12.0f);
        this.t1 = 0.35f;
        this.R0 = true;
        this.H1 = true;
        o0 o0Var = new o0(this);
        o0Var.m = false;
        o0Var.C = false;
        o0Var.o(i83.h);
        o0Var.n(350L);
        this.m1.setItemAnimator(o0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        frameLayout4.setPadding(cm.M(12.0f), cm.M(6.0f), cm.M(12.0f), cm.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, j6c.u0(i4, this.K0)), j6c.u0(i4, this.K0), j6c.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = zdf.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.Z1 = frameLayout5;
        FrameLayout.LayoutParams d = zdf.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        f71 f = cyb.f(24, f6cVar, context, true);
        this.a2 = f;
        f.setText(on6.M0(2131754978, null));
        f.setOnClickListener(new s(this, f6cVar, (byte) 1));
        frameLayout4.addView(f, zdf.e(-1, 48, 119));
        U0();
        this.h2.O(false);
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, true, new c(this, (byte) 2), this.K0);
        this.h2 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.d2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return on6.M0(i, null);
    }

    public final void T0() {
        if (this.c2 != null) {
            return;
        }
        p0 p0Var = new p0(this, getContext(), Integer.valueOf(cm.M(150.0f)), this.K0, r6);
        p0Var.setSelected(this.b2);
        p0Var.setSaveState(1);
        q0 q0Var = new q0(this, p0Var);
        this.c2 = q0Var;
        zha[] zhaVarArr = {q0Var};
        q0Var.showAsDropDown(this.S1, cm.M(150.0f), -cm.M(390.0f), 80);
        zhaVarArr[0].a();
    }

    public final void U0() {
        boolean z;
        if (this.b2 != null && this.U1.getText().length() > 0 && this.V1.getText().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.a2.setEnabled(z);
    }

    public final void V0() {
        this.g2 = 0;
        Long l = this.b2;
        xf0 xf0Var = this.T1;
        if (l == null) {
            xf0Var.setImageResource(2131231899);
            xf0Var.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.Q5, this.K0), PorterDuff.Mode.SRC_IN));
            return;
        }
        xf0Var.setAnimatedEmojiDrawable(new rm(4, this.a, this.b2.longValue()));
        xf0Var.setColorFilter(null);
        xf0Var.setEmojiColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.d5, this.K0), PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void i0(float f) {
        super.i0(f);
        this.Y1.setTranslationY(f);
    }

    @Override
    public final void k0() {
        int i;
        try {
            super.k0();
            int u0 = j6c.u0(j6c.U6, this.K0);
            if (u0 != this.i2) {
                this.i2 = u0;
                n0(u0);
                this.Y1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        xf0 xf0Var = this.T1;
        if (xf0Var != null) {
            try {
                if (this.b2 == null) {
                    i = j6c.Q5;
                } else {
                    i = j6c.d5;
                }
                int u02 = j6c.u0(i, this.K0);
                if (u02 != this.g2) {
                    this.g2 = u02;
                    if (this.b2 == null) {
                        xf0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    } else {
                        xf0Var.setEmojiColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
    }
}
