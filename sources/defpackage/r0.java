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
public final class r0 extends e11 {
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final vg0 T1;
    public final q04 U1;
    public final q04 V1;
    public final FrameLayout W1;
    public final wk2 X1;
    public final FrameLayout Y1;
    public final FrameLayout Z1;
    public final z71 a2;
    public Long b2;
    public q0 c2;
    public TL_aicompose.TL_aiComposeTone d2;
    public g e2;
    public g f2;
    public int g2;
    public wde h2;
    public int i2;

    public r0(Context context, krd krdVar) {
        super(context, null, true, false, 2, krdVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        int i = ord.A6;
        qsd.s(imageView, i, krdVar, PorterDuff.Mode.SRC_ATOP);
        e4a d0 = ord.d0(ord.q1(0.1f, ord.u0(i, this.K0)), 1, -1);
        msd K = qsd.K(0.1f, i);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, K, krdVar);
        this.n1.addView(imageView, tzg.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        m6h.b(imageView, 0.1f, 1.5f);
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
                        wk2 wk2Var = r0Var.X1;
                        wk2Var.a(!wk2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        int M = an.M(100.0f);
        int i2 = ord.X5;
        ShapeDrawable I = ord.I(M, ord.u0(i2, krdVar));
        msd M2 = qsd.M(i2);
        frameLayout2.setBackground(I);
        qsd.j(frameLayout2, I, M2, null, krdVar);
        m6h.a(frameLayout2);
        frameLayout.addView(frameLayout2, tzg.e(100, 100, 17));
        vg0 vg0Var = new vg0(context);
        this.T1 = vg0Var;
        W0();
        frameLayout2.addView(vg0Var, tzg.e(64, 64, 17));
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
                        wk2 wk2Var = r0Var.X1;
                        wk2Var.a(!wk2Var.a.q, true);
                        return;
                }
            }
        });
        q04 q04Var = new q04(context, qo6.M0(2131754962, null), false, false, kq7.w1(this.a).r4.i0.f(), krdVar);
        this.U1 = q04Var;
        q04Var.d.addTextChangedListener(new n0(this, (byte) 0));
        q04 q04Var2 = new q04(context, qo6.M0(2131754969, null), true, false, kq7.w1(this.a).r4.j0.f(), krdVar);
        this.V1 = q04Var2;
        q04Var2.setShowLimitWhenNear(Math.max(100, kq7.w1(this.a).r4.j0.f() / 2));
        q04Var2.d.addTextChangedListener(new n0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = ord.c6;
        e4a W = ord.W(ord.u0(i3, krdVar), 24, 24);
        msd M3 = qsd.M(i3);
        linearLayout.setBackground(W);
        qsd.j(linearLayout, W, null, M3, krdVar);
        wk2 wk2Var = new wk2(24, krdVar, context);
        this.X1 = wk2Var;
        wk2Var.b(ord.b7, ord.d7, ord.e7);
        wk2Var.setDrawUnchecked(true);
        wk2Var.a(false, false);
        wk2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(wk2Var, tzg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        qsd.X(textView, ord.k5, krdVar);
        sw2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, tzg.t(-2, -2, 16, 9, 0, 0, 0));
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
                        wk2 wk2Var2 = r0Var.X1;
                        wk2Var2.a(!wk2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.W1 = frameLayout3;
        frameLayout3.addView(linearLayout, tzg.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = ord.U6;
        this.d0 = i4;
        p0(ord.u0(i4, this.K0));
        oo9 oo9Var = this.m1;
        int i5 = this.v0;
        oo9Var.setPadding(i5, 0, i5, an.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new k0(this, krdVar, (byte) 0));
        this.E1 = false;
        this.D1 = an.M(12.0f);
        this.t1 = 0.35f;
        this.R0 = true;
        this.H1 = true;
        o0 o0Var = new o0(this);
        o0Var.m = false;
        o0Var.C = false;
        o0Var.o(d93.h);
        o0Var.n(350L);
        this.m1.setItemAnimator(o0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        frameLayout4.setPadding(an.M(12.0f), an.M(6.0f), an.M(12.0f), an.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.q1(0.0f, ord.u0(i4, this.K0)), ord.u0(i4, this.K0), ord.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = tzg.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.Z1 = frameLayout5;
        FrameLayout.LayoutParams d = tzg.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        z71 g = ayb.g(24, krdVar, context, true);
        this.a2 = g;
        g.setText(qo6.M0(2131754978, null));
        g.setOnClickListener(new s(this, krdVar, (byte) 1));
        frameLayout4.addView(g, tzg.e(-1, 48, 119));
        V0();
        this.h2.O(false);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, true, new d(this, (byte) 2), this.K0);
        this.h2 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.d2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return qo6.M0(i, null);
    }

    public final void U0() {
        if (this.c2 != null) {
            return;
        }
        p0 p0Var = new p0(this, getContext(), Integer.valueOf(an.M(150.0f)), this.K0, r6);
        p0Var.setSelected(this.b2);
        p0Var.setSaveState(1);
        q0 q0Var = new q0(this, p0Var);
        this.c2 = q0Var;
        gja[] gjaVarArr = {q0Var};
        q0Var.showAsDropDown(this.S1, an.M(150.0f), -an.M(390.0f), 80);
        gjaVarArr[0].a();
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
        vg0 vg0Var = this.T1;
        if (l == null) {
            vg0Var.setImageResource(2131231900);
            vg0Var.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.Q5, this.K0), PorterDuff.Mode.SRC_IN));
            return;
        }
        vg0Var.setAnimatedEmojiDrawable(new pn(4, this.a, this.b2.longValue()));
        vg0Var.setColorFilter(null);
        vg0Var.setEmojiColorFilter(new PorterDuffColorFilter(ord.u0(ord.d5, this.K0), PorterDuff.Mode.SRC_IN));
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
            int u0 = ord.u0(ord.U6, this.K0);
            if (u0 != this.i2) {
                this.i2 = u0;
                p0(u0);
                this.Y1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        vg0 vg0Var = this.T1;
        if (vg0Var != null) {
            try {
                if (this.b2 == null) {
                    i = ord.Q5;
                } else {
                    i = ord.d5;
                }
                int u02 = ord.u0(i, this.K0);
                if (u02 != this.g2) {
                    this.g2 = u02;
                    if (this.b2 == null) {
                        vg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    } else {
                        vg0Var.setEmojiColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        }
    }
}
