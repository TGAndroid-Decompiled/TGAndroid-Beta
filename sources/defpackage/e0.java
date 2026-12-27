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
public final class e0 extends e11 implements a38 {
    public final TL_aicompose.AiComposeTone R1;
    public final vd S1;
    public final ImageView T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final TextView W1;
    public final FrameLayout X1;
    public final FrameLayout Y1;
    public final z71 Z1;
    public wde a2;
    public int b2;
    public final j1c[] c2;
    public int d2;

    public e0(Context context, TL_aicompose.AiComposeTone aiComposeTone, krd krdVar) {
        super(context, null, false, false, 2, krdVar);
        int i;
        this.b2 = 0;
        vd U1 = kq7.w1(this.a).U1();
        this.S1 = U1;
        U1.b();
        this.R1 = aiComposeTone;
        j1c[] j1cVarArr = new j1c[kq7.w1(this.a).r4.h0.f()];
        this.c2 = j1cVarArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            j1cVarArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        int i2 = ord.A6;
        qsd.s(imageView, i2, krdVar, PorterDuff.Mode.SRC_ATOP);
        e4a d0 = ord.d0(ord.q1(0.1f, ord.u0(i2, this.K0)), 1, -1);
        msd K = qsd.K(0.1f, i2);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, K, krdVar);
        this.b.addView(imageView, tzg.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        m6h.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new a0(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = an.M(100.0f);
        int i3 = ord.X5;
        ShapeDrawable I = ord.I(M, ord.u0(i3, krdVar));
        msd M2 = qsd.M(i3);
        frameLayout2.setBackground(I);
        qsd.j(frameLayout2, I, M2, null, krdVar);
        frameLayout.addView(frameLayout2, tzg.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        vg0Var.setAnimatedEmojiDrawable(new pn(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(vg0Var, tzg.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.V1 = textView;
        kl4.w(textView, i2, krdVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.W1 = textView2;
        qsd.X(textView2, i2, krdVar);
        textView2.setTextSize(1, 14.0f);
        de9.p(textView2, 17, null, 2131754963);
        this.n1.setTitle(aiComposeTone.title);
        int i4 = ord.U6;
        this.d0 = i4;
        p0(ord.u0(i4, this.K0));
        oo9 oo9Var = this.m1;
        int i5 = this.v0;
        oo9Var.setPadding(i5, 0, i5, an.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 1));
        this.E1 = false;
        this.D1 = an.M(36.0f);
        this.t1 = 0.35f;
        this.H1 = true;
        d0 d0Var = new d0(this);
        d0Var.m = false;
        d0Var.C = false;
        d0Var.o(d93.h);
        d0Var.n(350L);
        this.m1.setItemAnimator(d0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        frameLayout3.setPadding(an.M(16.0f), an.M(6.0f), an.M(16.0f), an.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.q1(0.0f, ord.u0(i4, this.K0)), ord.u0(i4, this.K0), ord.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = tzg.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        FrameLayout.LayoutParams d = tzg.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout4, d);
        z71 g = ayb.g(24, krdVar, context, true);
        this.Z1 = g;
        if (U0()) {
            i = 2131754977;
        } else {
            i = 2131755002;
        }
        g.setText(qo6.M0(i, null));
        g.setOnClickListener(new b0(this, aiComposeTone, krdVar, (byte) 0));
        frameLayout3.addView(g, tzg.e(-1, 48, 119));
        this.a2.O(false);
    }

    public static SpannableStringBuilder V0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = an.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) qo6.M0(2131748418, null));
            zn6 zn6Var = new zn6(null, M, 0, null);
            zn6Var.f = an.M(6.0f);
            zn6Var.h = 0.5f;
            zn6Var.n = true;
            spannableStringBuilder.setSpan(zn6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, true, new d(this, (byte) 1), this.K0);
        this.a2 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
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
        a11 a11Var = this.n1;
        i5b titleTextView = a11Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = a11Var.getTranslationY() + an.m;
        ImageView imageView = this.T1;
        imageView.setTranslationY(((1.0f - f) * an.M(28.0f)) + (((a11Var.getHeight() - an.m) - imageView.getHeight()) / 2.0f) + translationY);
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
        if (i == e38.f4) {
            if (U0()) {
                i3 = 2131754977;
            } else {
                i3 = 2131755002;
            }
            this.Z1.setText(qo6.M0(i3, null));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        e38.f(this.a).n(this, e38.f4);
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            int u0 = ord.u0(ord.U6, this.K0);
            if (u0 != this.d2) {
                this.d2 = u0;
                p0(u0);
                this.X1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        e38.f(this.a).b(this, e38.f4);
    }
}
