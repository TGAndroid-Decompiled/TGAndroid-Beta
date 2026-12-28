package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class e0 extends d01 implements uv7 {
    public final lpb R1;
    public final rd S1;
    public final ImageView T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final TextView W1;
    public final FrameLayout X1;
    public final FrameLayout Y1;
    public final v61 Z1;
    public o4f a2;
    public int b2;
    public final mpb[] c2;
    public int d2;

    public e0(Context context, lpb lpbVar, wie wieVar) {
        super(context, null, false, false, 2, wieVar);
        int i;
        this.b2 = 0;
        rd U1 = gj7.w1(this.a).U1();
        this.S1 = U1;
        U1.b();
        this.R1 = lpbVar;
        mpb[] mpbVarArr = new mpb[gj7.w1(this.a).r4.g0.f()];
        this.c2 = mpbVarArr;
        if (lpbVar instanceof npb) {
            mpbVarArr[0] = ((npb) lpbVar).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        int i2 = aje.A6;
        cke.s(imageView, i2, wieVar, PorterDuff.Mode.SRC_ATOP);
        wu9 d0 = aje.d0(aje.q1(0.1f, aje.u0(i2, this.K0)), 1, -1);
        yje K = cke.K(0.1f, i2);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, K, wieVar);
        this.b.addView(imageView, nqh.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        cxh.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new a0(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = nm.M(100.0f);
        int i3 = aje.X5;
        ShapeDrawable I = aje.I(M, aje.u0(i3, wieVar));
        yje M2 = cke.M(i3);
        frameLayout2.setBackground(I);
        cke.j(frameLayout2, I, M2, null, wieVar);
        frameLayout.addView(frameLayout2, nqh.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        cg0Var.setAnimatedEmojiDrawable(new cn(4, this.a, lpbVar.emoji_id));
        frameLayout2.addView(cg0Var, nqh.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.V1 = textView;
        rh4.w(textView, i2, wieVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(lpbVar.title);
        TextView textView2 = new TextView(context);
        this.W1 = textView2;
        cke.X(textView2, i2, wieVar);
        textView2.setTextSize(1, 14.0f);
        g59.p(textView2, 17, null, 2131754963);
        this.n1.setTitle(lpbVar.title);
        int i4 = aje.U6;
        this.d0 = i4;
        p0(aje.u0(i4, this.K0));
        kf9 kf9Var = this.m1;
        int i5 = this.v0;
        kf9Var.setPadding(i5, 0, i5, nm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 1));
        this.E1 = false;
        this.D1 = nm.M(36.0f);
        this.t1 = 0.35f;
        this.H1 = true;
        d0 d0Var = new d0(this);
        d0Var.m = false;
        d0Var.C = false;
        d0Var.o(h63.h);
        d0Var.n(350L);
        this.m1.setItemAnimator(d0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        frameLayout3.setPadding(nm.M(16.0f), nm.M(6.0f), nm.M(16.0f), nm.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, aje.u0(i4, this.K0)), aje.u0(i4, this.K0), aje.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = nqh.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        FrameLayout.LayoutParams d = nqh.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout4, d);
        v61 h = emb.h(24, wieVar, context, true);
        this.Z1 = h;
        if (U0()) {
            i = 2131754977;
        } else {
            i = 2131755002;
        }
        h.setText(ki6.M0(i, null));
        h.setOnClickListener(new b0(this, lpbVar, wieVar, (byte) 0));
        frameLayout3.addView(h, nqh.e(-1, 48, 119));
        this.a2.O(false);
    }

    public static SpannableStringBuilder V0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = nm.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) ki6.M0(2131748418, null));
            th6 th6Var = new th6(null, M, 0, null);
            th6Var.f = nm.M(6.0f);
            th6Var.h = 0.5f;
            th6Var.n = true;
            spannableStringBuilder.setSpan(th6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, true, new d(this, (byte) 1), this.K0);
        this.a2 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        lpb lpbVar = this.R1;
        if (lpbVar == null) {
            return "";
        }
        return lpbVar.title;
    }

    @Override
    public final void H0(float f) {
        a01 a01Var = this.n1;
        hua titleTextView = a01Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = a01Var.getTranslationY() + nm.m;
        ImageView imageView = this.T1;
        imageView.setTranslationY(((1.0f - f) * nm.M(28.0f)) + (((a01Var.getHeight() - nm.m) - imageView.getHeight()) / 2.0f) + translationY);
    }

    public final boolean U0() {
        lpb lpbVar = this.R1;
        if (lpbVar instanceof npb) {
            npb npbVar = (npb) lpbVar;
            int i = 0;
            while (true) {
                rd rdVar = this.S1;
                if (i >= rdVar.b.size()) {
                    break;
                }
                lpb lpbVar2 = (lpb) rdVar.b.get(i);
                if ((lpbVar2 instanceof npb) && ((npb) lpbVar2).id == npbVar.id) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == yv7.f4) {
            if (U0()) {
                i3 = 2131754977;
            } else {
                i3 = 2131755002;
            }
            this.Z1.setText(ki6.M0(i3, null));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yv7.f(this.a).n(this, yv7.f4);
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            int u0 = aje.u0(aje.U6, this.K0);
            if (u0 != this.d2) {
                this.d2 = u0;
                p0(u0);
                this.X1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        yv7.f(this.a).b(this, yv7.f4);
    }
}
