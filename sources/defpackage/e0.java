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
public final class e0 extends k01 implements r18 {
    public final TL_aicompose.AiComposeTone R1;
    public final uc S1;
    public final ImageView T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final TextView W1;
    public final FrameLayout X1;
    public final FrameLayout Y1;
    public final f71 Z1;
    public ksc a2;
    public int b2;
    public final TL_aicompose.aiComposeToneExample[] c2;
    public int d2;

    public e0(Context context, TL_aicompose.AiComposeTone aiComposeTone, f6c f6cVar) {
        super(context, null, false, false, 2, f6cVar);
        int i;
        this.b2 = 0;
        uc Q1 = ep7.s1(this.a).Q1();
        this.S1 = Q1;
        Q1.b();
        this.R1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[ep7.s1(this.a).q4.d0.f()];
        this.c2 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231277);
        int i2 = j6c.A6;
        m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.SRC_ATOP);
        w2a c0 = j6c.c0(j6c.p1(0.1f, j6c.u0(i2, this.K0)), 1, -1);
        i7c K = m7c.K(0.1f, i2);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, K, f6cVar);
        this.b.addView(imageView, zdf.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        nkf.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new a0(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = cm.M(100.0f);
        int i3 = j6c.X5;
        ShapeDrawable H = j6c.H(M, j6c.u0(i3, f6cVar));
        i7c M2 = m7c.M(i3);
        frameLayout2.setBackground(H);
        m7c.j(frameLayout2, H, M2, null, f6cVar);
        frameLayout.addView(frameLayout2, zdf.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        xf0Var.setAnimatedEmojiDrawable(new rm(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(xf0Var, zdf.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.V1 = textView;
        nk4.w(textView, i2, f6cVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.W1 = textView2;
        m7c.X(textView2, i2, f6cVar);
        textView2.setTextSize(1, 14.0f);
        le9.q(textView2, 17, null, 2131754963);
        this.n1.setTitle(aiComposeTone.title);
        int i4 = j6c.U6;
        this.d0 = i4;
        n0(j6c.u0(i4, this.K0));
        bn9 bn9Var = this.m1;
        int i5 = this.v0;
        bn9Var.setPadding(i5, 0, i5, cm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.y1();
        this.m1.setOnItemClickListener(new t(this, (byte) 1));
        this.E1 = false;
        this.D1 = cm.M(36.0f);
        this.t1 = 0.35f;
        this.H1 = true;
        d0 d0Var = new d0(this);
        d0Var.m = false;
        d0Var.C = false;
        d0Var.o(i83.h);
        d0Var.n(350L);
        this.m1.setItemAnimator(d0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        frameLayout3.setPadding(cm.M(16.0f), cm.M(6.0f), cm.M(16.0f), cm.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, j6c.u0(i4, this.K0)), j6c.u0(i4, this.K0), j6c.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = zdf.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        FrameLayout.LayoutParams d = zdf.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout4, d);
        f71 f = cyb.f(24, f6cVar, context, true);
        this.Z1 = f;
        if (T0()) {
            i = 2131754977;
        } else {
            i = 2131755002;
        }
        f.setText(on6.M0(i, null));
        f.setOnClickListener(new b0(this, aiComposeTone, f6cVar, (byte) 0));
        frameLayout3.addView(f, zdf.e(-1, 48, 119));
        this.a2.O(false);
    }

    public static SpannableStringBuilder U0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = cm.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) on6.M0(2131748461, null));
            xm6 xm6Var = new xm6(null, M, 0, null);
            xm6Var.f = cm.M(6.0f);
            xm6Var.h = 0.5f;
            xm6Var.n = true;
            spannableStringBuilder.setSpan(xm6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.K0);
        this.a2 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.R1;
        if (aiComposeTone == null) {
            return "";
        }
        return aiComposeTone.title;
    }

    @Override
    public final void G0(float f) {
        g01 g01Var = this.n1;
        t3b titleTextView = g01Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = g01Var.getTranslationY() + cm.m;
        ImageView imageView = this.T1;
        imageView.setTranslationY(((1.0f - f) * cm.M(28.0f)) + (((g01Var.getHeight() - cm.m) - imageView.getHeight()) / 2.0f) + translationY);
    }

    public final boolean T0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.R1;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
            int i = 0;
            while (true) {
                uc ucVar = this.S1;
                if (i >= ucVar.b.size()) {
                    break;
                }
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) ucVar.b.get(i);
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
        if (i == v18.c4) {
            if (T0()) {
                i3 = 2131754977;
            } else {
                i3 = 2131755002;
            }
            this.Z1.setText(on6.M0(i3, null));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        v18.f(this.a).n(this, v18.c4);
    }

    @Override
    public final void k0() {
        try {
            super.k0();
            int u0 = j6c.u0(j6c.U6, this.K0);
            if (u0 != this.d2) {
                this.d2 = u0;
                n0(u0);
                this.X1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        v18.f(this.a).b(this, v18.c4);
    }
}
