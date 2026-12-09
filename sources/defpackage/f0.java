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
public final class f0 extends wz0 implements zu7 {
    public final TL_aicompose.AiComposeTone O1;
    public final uc P1;
    public final ImageView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final TextView T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final l61 W1;
    public bic X1;
    public int Y1;
    public final TL_aicompose.aiComposeToneExample[] Z1;
    public int a2;

    public f0(Context context, TL_aicompose.AiComposeTone aiComposeTone, iwb iwbVar) {
        super(context, null, false, false, 2, iwbVar);
        int i;
        this.Y1 = 0;
        uc Q1 = xi7.s1(this.a).Q1();
        this.P1 = Q1;
        Q1.b();
        this.O1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[xi7.s1(this.a).n4.c0.f()];
        this.Z1 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i2 = nwb.G6;
        lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.SRC_ATOP);
        pg0 f0 = nwb.f0(nwb.r1(0.1f, nwb.w0(i2, this.H0)), 1, -1);
        hxb K = lxb.K(0.1f, i2);
        imageView.setBackground(f0);
        lxb.j(imageView, f0, null, K, iwbVar);
        this.b.addView(imageView, k1f.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        w7f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b0(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = bm.M(100.0f);
        int i3 = nwb.d6;
        ShapeDrawable K2 = nwb.K(M, nwb.w0(i3, iwbVar));
        hxb M2 = lxb.M(i3);
        frameLayout2.setBackground(K2);
        lxb.j(frameLayout2, K2, M2, null, iwbVar);
        frameLayout.addView(frameLayout2, k1f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        lf0Var.setAnimatedEmojiDrawable(new qm(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(lf0Var, k1f.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.S1 = textView;
        bh4.w(textView, i2, iwbVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.T1 = textView2;
        lxb.X(textView2, i2, iwbVar);
        textView2.setTextSize(1, 14.0f);
        op9.q(textView2, 17, null, 2131754963);
        this.k1.setTitle(aiComposeTone.title);
        int i4 = nwb.a7;
        this.a0 = i4;
        o0(nwb.w0(i4, this.H0));
        hf9 hf9Var = this.j1;
        int i5 = this.s0;
        hf9Var.setPadding(i5, 0, i5, bm.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.y1();
        this.j1.setOnItemClickListener(new u(this, (byte) 1));
        this.B1 = false;
        this.A1 = bm.M(36.0f);
        this.q1 = 0.35f;
        this.E1 = true;
        e0 e0Var = new e0(this);
        e0Var.m = false;
        e0Var.C = false;
        e0Var.o(t63.h);
        e0Var.n(350L);
        this.j1.setItemAnimator(e0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        frameLayout3.setPadding(bm.M(16.0f), bm.M(6.0f), bm.M(16.0f), bm.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{nwb.r1(0.0f, nwb.w0(i4, this.H0)), nwb.w0(i4, this.H0), nwb.w0(i4, this.H0)}));
        FrameLayout.LayoutParams e = k1f.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        FrameLayout.LayoutParams d = k1f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout4, d);
        l61 i10 = kwb.i(24, iwbVar, context, true);
        this.W1 = i10;
        if (T0()) {
            i = 2131754977;
        } else {
            i = 2131755002;
        }
        i10.setText(kh6.M0(i, null));
        i10.setOnClickListener(new c0(this, aiComposeTone, iwbVar, (byte) 0));
        frameLayout3.addView(i10, k1f.e(-1, 48, 119));
        this.X1.O(false);
    }

    public static SpannableStringBuilder U0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = bm.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) kh6.M0(2131748514, null));
            tg6 tg6Var = new tg6(null, M, 0, null);
            tg6Var.f = bm.M(6.0f);
            tg6Var.h = 0.5f;
            tg6Var.n = true;
            spannableStringBuilder.setSpan(tg6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.H0);
        this.X1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.O1;
        if (aiComposeTone == null) {
            return "";
        }
        return aiComposeTone.title;
    }

    @Override
    public final void G0(float f) {
        sz0 sz0Var = this.k1;
        qua titleTextView = sz0Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = sz0Var.getTranslationY() + bm.m;
        ImageView imageView = this.Q1;
        imageView.setTranslationY(((1.0f - f) * bm.M(28.0f)) + (((sz0Var.getHeight() - bm.m) - imageView.getHeight()) / 2.0f) + translationY);
    }

    public final boolean T0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.O1;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
            int i = 0;
            while (true) {
                uc ucVar = this.P1;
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
        if (i == dv7.c4) {
            if (T0()) {
                i3 = 2131754977;
            } else {
                i3 = 2131755002;
            }
            this.W1.setText(kh6.M0(i3, null));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        dv7.f(this.a).n(this, dv7.c4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int w0 = nwb.w0(nwb.a7, this.H0);
            if (w0 != this.a2) {
                this.a2 = w0;
                o0(w0);
                this.U1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{nwb.r1(0.0f, w0), w0, w0}));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        dv7.f(this.a).b(this, dv7.c4);
    }
}
