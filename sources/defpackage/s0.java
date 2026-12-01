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
public final class s0 extends zy0 {
    public final FrameLayout O1;
    public final FrameLayout P1;
    public final ne0 Q1;
    public final hv3 R1;
    public final hv3 S1;
    public final FrameLayout T1;
    public final qh2 U1;
    public final FrameLayout V1;
    public final FrameLayout W1;
    public final o51 X1;
    public Long Y1;
    public r0 Z1;
    public TL_aicompose.TL_aiComposeTone a2;
    public h b2;
    public h c2;
    public int d2;
    public qec e2;
    public int f2;

    public s0(Context context, atb atbVar) {
        super(context, null, true, false, 2, atbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i = etb.G6;
        cub.s(imageView, i, atbVar, PorterDuff.Mode.SRC_ATOP);
        rf0 f0 = etb.f0(etb.p1(0.1f, etb.v0(i, this.H0)), 1, -1);
        ytb K = cub.K(0.1f, i);
        imageView.setBackground(f0);
        cub.j(imageView, f0, null, K, atbVar);
        this.k1.addView(imageView, vxe.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        g4f.b(imageView, 0.1f, 1.5f);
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
                        qh2 qh2Var = s0Var.U1;
                        qh2Var.a(!qh2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P1 = frameLayout2;
        int M = gl.M(100.0f);
        int i2 = etb.d6;
        ShapeDrawable K2 = etb.K(M, etb.v0(i2, atbVar));
        ytb M2 = cub.M(i2);
        frameLayout2.setBackground(K2);
        cub.j(frameLayout2, K2, M2, null, atbVar);
        g4f.a(frameLayout2);
        frameLayout.addView(frameLayout2, vxe.e(100, 100, 17));
        ne0 ne0Var = new ne0(context);
        this.Q1 = ne0Var;
        V0();
        frameLayout2.addView(ne0Var, vxe.e(64, 64, 17));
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
                        qh2 qh2Var = s0Var.U1;
                        qh2Var.a(!qh2Var.a.q, true);
                        return;
                }
            }
        });
        hv3 hv3Var = new hv3(context, ue6.M0(2131754962, null), false, false, fg7.s1(this.a).l4.b0.f(), atbVar);
        this.R1 = hv3Var;
        hv3Var.d.addTextChangedListener(new o0(this, (byte) 0));
        hv3 hv3Var2 = new hv3(context, ue6.M0(2131754969, null), true, false, fg7.s1(this.a).l4.c0.f(), atbVar);
        this.S1 = hv3Var2;
        hv3Var2.setShowLimitWhenNear(Math.max(100, fg7.s1(this.a).l4.c0.f() / 2));
        hv3Var2.d.addTextChangedListener(new o0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = etb.i6;
        rf0 Y = etb.Y(etb.v0(i3, atbVar), 24, 24);
        ytb M3 = cub.M(i3);
        linearLayout.setBackground(Y);
        cub.j(linearLayout, Y, null, M3, atbVar);
        qh2 qh2Var = new qh2(24, atbVar, context);
        this.U1 = qh2Var;
        qh2Var.b(etb.h7, etb.j7, etb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(false, false);
        qh2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(qh2Var, vxe.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        cub.X(textView, etb.q5, atbVar);
        et2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, vxe.t(-2, -2, 16, 9, 0, 0, 0));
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
                        qh2 qh2Var2 = s0Var.U1;
                        qh2Var2.a(!qh2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.T1 = frameLayout3;
        frameLayout3.addView(linearLayout, vxe.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = etb.a7;
        this.a0 = i4;
        o0(etb.v0(i4, this.H0));
        ub9 ub9Var = this.j1;
        int i5 = this.s0;
        ub9Var.setPadding(i5, 0, i5, gl.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.x1();
        this.j1.setOnItemClickListener(new l0(this, atbVar, (byte) 0));
        this.B1 = false;
        this.A1 = gl.M(12.0f);
        this.q1 = 0.35f;
        this.O0 = true;
        this.E1 = true;
        p0 p0Var = new p0(this);
        p0Var.m = false;
        p0Var.C = false;
        p0Var.o(q53.h);
        p0Var.n(350L);
        this.j1.setItemAnimator(p0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        frameLayout4.setPadding(gl.M(12.0f), gl.M(6.0f), gl.M(12.0f), gl.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{etb.p1(0.0f, etb.v0(i4, this.H0)), etb.v0(i4, this.H0), etb.v0(i4, this.H0)}));
        FrameLayout.LayoutParams e = vxe.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.W1 = frameLayout5;
        FrameLayout.LayoutParams d = vxe.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        o51 i10 = psb.i(24, atbVar, context, true);
        this.X1 = i10;
        i10.setText(ue6.M0(2131754978, null));
        i10.setOnClickListener(new t(this, atbVar, (byte) 1));
        frameLayout4.addView(i10, vxe.e(-1, 48, 119));
        U0();
        this.e2.O(false);
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, 0, true, new c(this, (byte) 2), this.H0);
        this.e2 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.a2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return ue6.M0(i, null);
    }

    public final void T0() {
        if (this.Z1 != null) {
            return;
        }
        q0 q0Var = new q0(this, getContext(), Integer.valueOf(gl.M(150.0f)), this.H0, r6);
        q0Var.setSelected(this.Y1);
        q0Var.setSaveState(1);
        r0 r0Var = new r0(this, q0Var);
        this.Z1 = r0Var;
        y5a[] y5aVarArr = {r0Var};
        r0Var.showAsDropDown(this.P1, gl.M(150.0f), -gl.M(390.0f), 80);
        y5aVarArr[0].a();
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
        ne0 ne0Var = this.Q1;
        if (l == null) {
            ne0Var.setImageResource(2131231894);
            ne0Var.setColorFilter(new PorterDuffColorFilter(etb.v0(etb.W5, this.H0), PorterDuff.Mode.SRC_IN));
            return;
        }
        ne0Var.setAnimatedEmojiDrawable(new vl(4, this.a, this.Y1.longValue()));
        ne0Var.setColorFilter(null);
        ne0Var.setEmojiColorFilter(new PorterDuffColorFilter(etb.v0(etb.j5, this.H0), PorterDuff.Mode.SRC_IN));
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
            int v0 = etb.v0(etb.a7, this.H0);
            if (v0 != this.f2) {
                this.f2 = v0;
                o0(v0);
                this.V1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{etb.p1(0.0f, v0), v0, v0}));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        ne0 ne0Var = this.Q1;
        if (ne0Var != null) {
            try {
                if (this.Y1 == null) {
                    i = etb.W5;
                } else {
                    i = etb.j5;
                }
                int v02 = etb.v0(i, this.H0);
                if (v02 != this.d2) {
                    this.d2 = v02;
                    if (this.Y1 == null) {
                        ne0Var.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
                    } else {
                        ne0Var.setEmojiColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
        }
    }
}
