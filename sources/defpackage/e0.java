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
public final class e0 extends j11 implements r28 {
    public final TL_aicompose.AiComposeTone R1;
    public final vd S1;
    public final ImageView T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final TextView W1;
    public final FrameLayout X1;
    public final FrameLayout Y1;
    public final d81 Z1;
    public jtc a2;
    public int b2;
    public final TL_aicompose.aiComposeToneExample[] c2;
    public int d2;

    public e0(Context context, TL_aicompose.AiComposeTone aiComposeTone, z6c z6cVar) {
        super(context, null, false, false, 2, z6cVar);
        int i;
        this.b2 = 0;
        vd U1 = cq7.w1(this.a).U1();
        this.S1 = U1;
        U1.b();
        this.R1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[cq7.w1(this.a).r4.h0.f()];
        this.c2 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        int i2 = d7c.A6;
        f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.SRC_ATOP);
        k3a d0 = d7c.d0(d7c.q1(0.1f, d7c.u0(i2, this.K0)), 1, -1);
        b8c K = f8c.K(0.1f, i2);
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, K, z6cVar);
        this.b.addView(imageView, eff.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        slf.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new a0(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = cn.M(100.0f);
        int i3 = d7c.X5;
        ShapeDrawable I = d7c.I(M, d7c.u0(i3, z6cVar));
        b8c M2 = f8c.M(i3);
        frameLayout2.setBackground(I);
        f8c.j(frameLayout2, I, M2, null, z6cVar);
        frameLayout.addView(frameLayout2, eff.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        yg0Var.setAnimatedEmojiDrawable(new rn(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(yg0Var, eff.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.V1 = textView;
        pl4.w(textView, i2, z6cVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.W1 = textView2;
        f8c.X(textView2, i2, z6cVar);
        textView2.setTextSize(1, 14.0f);
        hd9.p(textView2, 17, null, 2131754963);
        this.n1.setTitle(aiComposeTone.title);
        int i4 = d7c.U6;
        this.d0 = i4;
        o0(d7c.u0(i4, this.K0));
        un9 un9Var = this.m1;
        int i5 = this.v0;
        un9Var.setPadding(i5, 0, i5, cn.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 1));
        this.E1 = false;
        this.D1 = cn.M(36.0f);
        this.t1 = 0.35f;
        this.H1 = true;
        d0 d0Var = new d0(this);
        d0Var.m = false;
        d0Var.C = false;
        d0Var.o(k93.h);
        d0Var.n(350L);
        this.m1.setItemAnimator(d0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        frameLayout3.setPadding(cn.M(16.0f), cn.M(6.0f), cn.M(16.0f), cn.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.q1(0.0f, d7c.u0(i4, this.K0)), d7c.u0(i4, this.K0), d7c.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = eff.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        FrameLayout.LayoutParams d = eff.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout4, d);
        d81 g = bxb.g(24, z6cVar, context, true);
        this.Z1 = g;
        if (U0()) {
            i = 2131754977;
        } else {
            i = 2131755002;
        }
        g.setText(uo6.M0(i, null));
        g.setOnClickListener(new b0(this, aiComposeTone, z6cVar, (byte) 0));
        frameLayout3.addView(g, eff.e(-1, 48, 119));
        this.a2.O(false);
    }

    public static SpannableStringBuilder V0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = cn.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) uo6.M0(2131748418, null));
            do6 do6Var = new do6(null, M, 0, null);
            do6Var.f = cn.M(6.0f);
            do6Var.h = 0.5f;
            do6Var.n = true;
            spannableStringBuilder.setSpan(do6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.K0);
        this.a2 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.R1;
        if (aiComposeTone == null) {
            return "";
        }
        return aiComposeTone.title;
    }

    @Override
    public final void H0(float f) {
        f11 f11Var = this.n1;
        q4b titleTextView = f11Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = f11Var.getTranslationY() + cn.m;
        ImageView imageView = this.T1;
        imageView.setTranslationY(((1.0f - f) * cn.M(28.0f)) + (((f11Var.getHeight() - cn.m) - imageView.getHeight()) / 2.0f) + translationY);
    }

    public final boolean U0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.R1;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
            int i = 0;
            while (true) {
                vd vdVar = this.S1;
                if (i >= vdVar.b.size()) {
                    break;
                }
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) vdVar.b.get(i);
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
        if (i == v28.f4) {
            if (U0()) {
                i3 = 2131754977;
            } else {
                i3 = 2131755002;
            }
            this.Z1.setText(uo6.M0(i3, null));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        v28.f(this.a).n(this, v28.f4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = d7c.u0(d7c.U6, this.K0);
            if (u0 != this.d2) {
                this.d2 = u0;
                o0(u0);
                this.X1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        v28.f(this.a).b(this, v28.f4);
    }
}
