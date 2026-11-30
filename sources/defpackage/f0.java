package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
public final class f0 extends oy0 implements hq7 {
    public final TL_aicompose.AiComposeTone S1;
    public final jc T1;
    public final ImageView U1;
    public final FrameLayout V1;
    public final TextView W1;
    public final TextView X1;
    public final FrameLayout Y1;
    public final FrameLayout Z1;
    public final d51 a2;
    public jdc b2;
    public int c2;
    public final TL_aicompose.aiComposeToneExample[] d2;
    public int e2;

    public f0(Context context, TL_aicompose.AiComposeTone aiComposeTone, trb trbVar) {
        super(context, null, false, false, 2, trbVar);
        int i;
        this.c2 = 0;
        jc Q1 = ef7.s1(this.a).Q1();
        this.T1 = Q1;
        Q1.b();
        this.S1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[ef7.s1(this.a).l4.a0.f()];
        this.d2 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.U1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i2 = xrb.G6;
        vsb.s(imageView, i2, trbVar, PorterDuff.Mode.SRC_ATOP);
        hf0 f0 = xrb.f0(xrb.p1(0.1f, xrb.v0(i2, this.J0)), 1, -1);
        rsb K = vsb.K(0.1f, i2);
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, K, trbVar);
        this.b.addView(imageView, rwe.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        c3f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b0(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = hl.M(100.0f);
        int i3 = xrb.d6;
        ShapeDrawable K2 = xrb.K(M, xrb.v0(i3, trbVar));
        rsb M2 = vsb.M(i3);
        frameLayout2.setBackground(K2);
        vsb.j(frameLayout2, K2, M2, null, trbVar);
        frameLayout.addView(frameLayout2, rwe.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context);
        de0Var.setAnimatedEmojiDrawable(new wl(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(de0Var, rwe.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.W1 = textView;
        se4.x(textView, i2, trbVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.X1 = textView2;
        vsb.X(textView2, i2, trbVar);
        textView2.setTextSize(1, 14.0f);
        jl9.p(textView2, 17, null, 2131754963);
        this.o1.setTitle(aiComposeTone.title);
        int i4 = xrb.a7;
        this.b0 = i4;
        t0(xrb.v0(i4, this.J0));
        ra9 ra9Var = this.n1;
        int i5 = this.u0;
        ra9Var.setPadding(i5, 0, i5, hl.M(66.0f));
        this.n1.setClipToPadding(false);
        this.n1.u1();
        this.n1.setOnItemClickListener(new u(this, (byte) 1));
        this.F1 = false;
        this.E1 = hl.M(36.0f);
        this.u1 = 0.35f;
        this.I1 = true;
        e0 e0Var = new e0(this);
        e0Var.m = false;
        e0Var.C = false;
        e0Var.o(v43.h);
        e0Var.n(350L);
        this.n1.setItemAnimator(e0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Y1 = frameLayout3;
        frameLayout3.setPadding(hl.M(16.0f), hl.M(6.0f), hl.M(16.0f), hl.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.p1(0.0f, xrb.v0(i4, this.J0)), xrb.v0(i4, this.J0), xrb.v0(i4, this.J0)}));
        FrameLayout.LayoutParams e = rwe.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.u0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Z1 = frameLayout4;
        FrameLayout.LayoutParams d = rwe.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.u0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout4, d);
        d51 i10 = irb.i(24, trbVar, context, true);
        this.a2 = i10;
        if (Z0()) {
            i = 2131754977;
        } else {
            i = 2131755002;
        }
        i10.setText(xd6.M0(i, null));
        i10.setOnClickListener(new c0(this, aiComposeTone, trbVar, (byte) 0));
        frameLayout3.addView(i10, rwe.e(-1, 48, 119));
        this.b2.O(false);
    }

    public static SpannableStringBuilder a1() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = hl.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) xd6.M0(2131748525, null));
            gd6 gd6Var = new gd6(null, M, 0, null);
            gd6Var.f = hl.M(6.0f);
            gd6Var.h = 0.5f;
            gd6Var.n = true;
            spannableStringBuilder.setSpan(gd6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.J0);
        this.b2 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.S1;
        if (aiComposeTone == null) {
            return "";
        }
        return aiComposeTone.title;
    }

    @Override
    public final void M0(float f) {
        ky0 ky0Var = this.o1;
        xpa titleTextView = ky0Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = ky0Var.getTranslationY() + hl.m;
        ImageView imageView = this.U1;
        imageView.setTranslationY(((1.0f - f) * hl.M(28.0f)) + (((ky0Var.getHeight() - hl.m) - imageView.getHeight()) / 2.0f) + translationY);
    }

    public final boolean Z0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.S1;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
            int i = 0;
            while (true) {
                jc jcVar = this.T1;
                if (i >= jcVar.b.size()) {
                    break;
                }
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) jcVar.b.get(i);
                if ((aiComposeTone2 instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) aiComposeTone2).id == tL_aiComposeTone.id) {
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
        if (i == lq7.a4) {
            if (Z0()) {
                i3 = 2131754977;
            } else {
                i3 = 2131755002;
            }
            this.a2.setText(xd6.M0(i3, null));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        lq7.f(this.a).n(this, lq7.a4);
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            int v0 = xrb.v0(xrb.a7, this.J0);
            if (v0 != this.e2) {
                this.e2 = v0;
                t0(v0);
                this.Y1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.p1(0.0f, v0), v0, v0}));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        lq7.f(this.a).b(this, lq7.a4);
    }
}
