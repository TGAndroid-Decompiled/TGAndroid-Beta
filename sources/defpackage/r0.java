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
public final class r0 extends k11 {
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final yg0 T1;
    public final v04 U1;
    public final v04 V1;
    public final FrameLayout W1;
    public final fl2 X1;
    public final FrameLayout Y1;
    public final FrameLayout Z1;
    public final f81 a2;
    public Long b2;
    public q0 c2;
    public TL_aicompose.TL_aiComposeTone d2;
    public g e2;
    public g f2;
    public int g2;
    public suc h2;
    public int i2;

    public r0(Context context, h8c h8cVar) {
        super(context, null, true, false, 2, h8cVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        int i = l8c.A6;
        n9c.s(imageView, i, h8cVar, PorterDuff.Mode.SRC_ATOP);
        l4a d0 = l8c.d0(l8c.q1(0.1f, l8c.u0(i, this.K0)), 1, -1);
        j9c K = n9c.K(0.1f, i);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, K, h8cVar);
        this.n1.addView(imageView, mgf.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        anf.b(imageView, 0.1f, 1.5f);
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
                        fl2 fl2Var = r0Var.X1;
                        fl2Var.a(!fl2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        int M = cn.M(100.0f);
        int i2 = l8c.X5;
        ShapeDrawable I = l8c.I(M, l8c.u0(i2, h8cVar));
        j9c M2 = n9c.M(i2);
        frameLayout2.setBackground(I);
        n9c.j(frameLayout2, I, M2, null, h8cVar);
        anf.a(frameLayout2);
        frameLayout.addView(frameLayout2, mgf.e(100, 100, 17));
        yg0 yg0Var = new yg0(context);
        this.T1 = yg0Var;
        W0();
        frameLayout2.addView(yg0Var, mgf.e(64, 64, 17));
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
                        fl2 fl2Var = r0Var.X1;
                        fl2Var.a(!fl2Var.a.q, true);
                        return;
                }
            }
        });
        v04 v04Var = new v04(context, xo6.M0(2131754962, null), false, false, pq7.v1(this.a).r4.i0.f(), h8cVar);
        this.U1 = v04Var;
        v04Var.d.addTextChangedListener(new n0(this, (byte) 0));
        v04 v04Var2 = new v04(context, xo6.M0(2131754969, null), true, false, pq7.v1(this.a).r4.j0.f(), h8cVar);
        this.V1 = v04Var2;
        v04Var2.setShowLimitWhenNear(Math.max(100, pq7.v1(this.a).r4.j0.f() / 2));
        v04Var2.d.addTextChangedListener(new n0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = l8c.c6;
        l4a W = l8c.W(l8c.u0(i3, h8cVar), 24, 24);
        j9c M3 = n9c.M(i3);
        linearLayout.setBackground(W);
        n9c.j(linearLayout, W, null, M3, h8cVar);
        fl2 fl2Var = new fl2(24, h8cVar, context);
        this.X1 = fl2Var;
        fl2Var.b(l8c.b7, l8c.d7, l8c.e7);
        fl2Var.setDrawUnchecked(true);
        fl2Var.a(false, false);
        fl2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(fl2Var, mgf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        n9c.X(textView, l8c.k5, h8cVar);
        ax2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, mgf.t(-2, -2, 16, 9, 0, 0, 0));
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
                        fl2 fl2Var2 = r0Var.X1;
                        fl2Var2.a(!fl2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.W1 = frameLayout3;
        frameLayout3.addView(linearLayout, mgf.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = l8c.U6;
        this.d0 = i4;
        o0(l8c.u0(i4, this.K0));
        uo9 uo9Var = this.m1;
        int i5 = this.v0;
        uo9Var.setPadding(i5, 0, i5, cn.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new k0(this, h8cVar, (byte) 0));
        this.E1 = false;
        this.D1 = cn.M(12.0f);
        this.t1 = 0.35f;
        this.R0 = true;
        this.H1 = true;
        o0 o0Var = new o0(this);
        o0Var.m = false;
        o0Var.C = false;
        o0Var.o(m93.h);
        o0Var.n(350L);
        this.m1.setItemAnimator(o0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        frameLayout4.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.q1(0.0f, l8c.u0(i4, this.K0)), l8c.u0(i4, this.K0), l8c.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = mgf.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.Z1 = frameLayout5;
        FrameLayout.LayoutParams d = mgf.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        f81 g = xyb.g(24, h8cVar, context, true);
        this.a2 = g;
        g.setText(xo6.M0(2131754978, null));
        g.setOnClickListener(new s(this, h8cVar, (byte) 1));
        frameLayout4.addView(g, mgf.e(-1, 48, 119));
        V0();
        this.h2.O(false);
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, true, new c(this, (byte) 2), this.K0);
        this.h2 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.d2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return xo6.M0(i, null);
    }

    public final void U0() {
        if (this.c2 != null) {
            return;
        }
        p0 p0Var = new p0(this, getContext(), Integer.valueOf(cn.M(150.0f)), this.K0, r6);
        p0Var.setSelected(this.b2);
        p0Var.setSaveState(1);
        q0 q0Var = new q0(this, p0Var);
        this.c2 = q0Var;
        oja[] ojaVarArr = {q0Var};
        q0Var.showAsDropDown(this.S1, cn.M(150.0f), -cn.M(390.0f), 80);
        ojaVarArr[0].a();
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
        yg0 yg0Var = this.T1;
        if (l == null) {
            yg0Var.setImageResource(2131231900);
            yg0Var.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.Q5, this.K0), PorterDuff.Mode.SRC_IN));
            return;
        }
        yg0Var.setAnimatedEmojiDrawable(new rn(4, this.a, this.b2.longValue()));
        yg0Var.setColorFilter(null);
        yg0Var.setEmojiColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.d5, this.K0), PorterDuff.Mode.SRC_IN));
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
            int u0 = l8c.u0(l8c.U6, this.K0);
            if (u0 != this.i2) {
                this.i2 = u0;
                o0(u0);
                this.Y1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        yg0 yg0Var = this.T1;
        if (yg0Var != null) {
            try {
                if (this.b2 == null) {
                    i = l8c.Q5;
                } else {
                    i = l8c.d5;
                }
                int u02 = l8c.u0(i, this.K0);
                if (u02 != this.g2) {
                    this.g2 = u02;
                    if (this.b2 == null) {
                        yg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    } else {
                        yg0Var.setEmojiColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
        }
    }
}
