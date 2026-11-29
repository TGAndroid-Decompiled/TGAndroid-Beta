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
public final class s0 extends nz0 {
    public final FrameLayout S1;
    public final FrameLayout T1;
    public final df0 U1;
    public final iv3 V1;
    public final iv3 W1;
    public final FrameLayout X1;
    public final vh2 Y1;
    public final FrameLayout Z1;
    public final FrameLayout a2;
    public final c61 b2;
    public Long c2;
    public r0 d2;
    public TL_aicompose.TL_aiComposeTone e2;
    public h f2;
    public h g2;
    public int h2;
    public ncc i2;
    public int j2;

    public s0(Context context, wqb wqbVar) {
        super(context, null, true, false, 2, wqbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231273);
        int i = brb.G6;
        asb.s(imageView, i, wqbVar, PorterDuff.Mode.SRC_ATOP);
        hg0 f0 = brb.f0(brb.p1(0.1f, brb.v0(i, this.J0)), 1, -1);
        wrb K = asb.K(0.1f, i);
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, K, wqbVar);
        this.o1.addView(imageView, dve.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        s1f.b(imageView, 0.1f, 1.5f);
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
                        vh2 vh2Var = s0Var.Y1;
                        vh2Var.a(!vh2Var.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T1 = frameLayout2;
        int L = hm.L(100.0f);
        int i2 = brb.d6;
        ShapeDrawable K2 = brb.K(L, brb.v0(i2, wqbVar));
        wrb M = asb.M(i2);
        frameLayout2.setBackground(K2);
        asb.j(frameLayout2, K2, M, null, wqbVar);
        s1f.a(frameLayout2);
        frameLayout.addView(frameLayout2, dve.e(100, 100, 17));
        df0 df0Var = new df0(context);
        this.U1 = df0Var;
        b1();
        frameLayout2.addView(df0Var, dve.e(64, 64, 17));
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
                        vh2 vh2Var = s0Var.Y1;
                        vh2Var.a(!vh2Var.a.q, true);
                        return;
                }
            }
        });
        iv3 iv3Var = new iv3(context, nd6.M0(2131754962, null), false, false, ye7.t1(this.a).m4.b0.f(), wqbVar);
        this.V1 = iv3Var;
        iv3Var.d.addTextChangedListener(new o0(this, (byte) 0));
        iv3 iv3Var2 = new iv3(context, nd6.M0(2131754969, null), true, false, ye7.t1(this.a).m4.c0.f(), wqbVar);
        this.W1 = iv3Var2;
        iv3Var2.setShowLimitWhenNear(Math.max(100, ye7.t1(this.a).m4.c0.f() / 2));
        iv3Var2.d.addTextChangedListener(new o0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(12.0f), hm.L(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = brb.i6;
        hg0 Y = brb.Y(brb.v0(i3, wqbVar), 24, 24);
        wrb M2 = asb.M(i3);
        linearLayout.setBackground(Y);
        asb.j(linearLayout, Y, null, M2, wqbVar);
        vh2 vh2Var = new vh2(24, wqbVar, context);
        this.Y1 = vh2Var;
        vh2Var.b(brb.h7, brb.j7, brb.k7);
        vh2Var.setDrawUnchecked(true);
        vh2Var.a(false, false);
        vh2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(vh2Var, dve.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        asb.X(textView, brb.q5, wqbVar);
        ht2.r(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, dve.t(-2, -2, 16, 9, 0, 0, 0));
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
                        vh2 vh2Var2 = s0Var.Y1;
                        vh2Var2.a(!vh2Var2.a.q, true);
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        frameLayout3.addView(linearLayout, dve.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = brb.a7;
        this.b0 = i4;
        t0(brb.v0(i4, this.J0));
        u99 u99Var = this.n1;
        int i5 = this.u0;
        u99Var.setPadding(i5, 0, i5, hm.L(66.0f));
        this.n1.setClipToPadding(false);
        this.n1.t1();
        this.n1.setOnItemClickListener(new l0(this, wqbVar, (byte) 0));
        this.F1 = false;
        this.E1 = hm.L(12.0f);
        this.u1 = 0.35f;
        this.Q0 = true;
        this.I1 = true;
        p0 p0Var = new p0(this);
        p0Var.m = false;
        p0Var.C = false;
        p0Var.o(r53.h);
        p0Var.n(350L);
        this.n1.setItemAnimator(p0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Z1 = frameLayout4;
        frameLayout4.setPadding(hm.L(12.0f), hm.L(6.0f), hm.L(12.0f), hm.L(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.p1(0.0f, brb.v0(i4, this.J0)), brb.v0(i4, this.J0), brb.v0(i4, this.J0)}));
        FrameLayout.LayoutParams e = dve.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.u0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.a2 = frameLayout5;
        FrameLayout.LayoutParams d = dve.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.u0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        c61 i10 = yqb.i(24, wqbVar, context, true);
        this.b2 = i10;
        i10.setText(nd6.M0(2131754978, null));
        i10.setOnClickListener(new t(this, wqbVar, (byte) 1));
        frameLayout4.addView(i10, dve.e(-1, 48, 119));
        a1();
        this.i2.O(false);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, true, new c(this, (byte) 2), this.J0);
        this.i2 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        int i;
        if (this.e2 != null) {
            i = 2131754993;
        } else {
            i = 2131754985;
        }
        return nd6.M0(i, null);
    }

    public final void Z0() {
        if (this.d2 != null) {
            return;
        }
        q0 q0Var = new q0(this, getContext(), Integer.valueOf(hm.L(150.0f)), this.J0, r6);
        q0Var.setSelected(this.c2);
        q0Var.setSaveState(1);
        r0 r0Var = new r0(this, q0Var);
        this.d2 = r0Var;
        w3a[] w3aVarArr = {r0Var};
        r0Var.showAsDropDown(this.T1, hm.L(150.0f), -hm.L(390.0f), 80);
        w3aVarArr[0].a();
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
        df0 df0Var = this.U1;
        if (l == null) {
            df0Var.setImageResource(2131231892);
            df0Var.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.W5, this.J0), PorterDuff.Mode.SRC_IN));
            return;
        }
        df0Var.setAnimatedEmojiDrawable(new wm(4, this.a, this.c2.longValue()));
        df0Var.setColorFilter(null);
        df0Var.setEmojiColorFilter(new PorterDuffColorFilter(brb.v0(brb.j5, this.J0), PorterDuff.Mode.SRC_IN));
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
            int v0 = brb.v0(brb.a7, this.J0);
            if (v0 != this.j2) {
                this.j2 = v0;
                t0(v0);
                this.Z1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.p1(0.0f, v0), v0, v0}));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        df0 df0Var = this.U1;
        if (df0Var != null) {
            try {
                if (this.c2 == null) {
                    i = brb.W5;
                } else {
                    i = brb.j5;
                }
                int v02 = brb.v0(i, this.J0);
                if (v02 != this.h2) {
                    this.h2 = v02;
                    if (this.c2 == null) {
                        df0Var.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
                    } else {
                        df0Var.setEmojiColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
        }
    }
}
