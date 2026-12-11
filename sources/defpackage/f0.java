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
public final class f0 extends wz0 implements nu7 {
    public final TL_aicompose.AiComposeTone O1;
    public final tc P1;
    public final ImageView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final TextView T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final l61 W1;
    public rhc X1;
    public int Y1;
    public final TL_aicompose.aiComposeToneExample[] Z1;
    public int a2;

    public f0(Context context, TL_aicompose.AiComposeTone aiComposeTone, ewb ewbVar) {
        super(context, null, false, false, 2, ewbVar);
        int i;
        this.Y1 = 0;
        tc Q1 = li7.s1(this.a).Q1();
        this.P1 = Q1;
        Q1.b();
        this.O1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[li7.s1(this.a).n4.c0.f()];
        this.Z1 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i2 = jwb.G6;
        hxb.s(imageView, i2, ewbVar, PorterDuff.Mode.SRC_ATOP);
        pg0 f0 = jwb.f0(jwb.r1(0.1f, jwb.w0(i2, this.H0)), 1, -1);
        dxb K = hxb.K(0.1f, i2);
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, K, ewbVar);
        this.b.addView(imageView, b1f.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        n7f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b0(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = am.M(100.0f);
        int i3 = jwb.d6;
        ShapeDrawable K2 = jwb.K(M, jwb.w0(i3, ewbVar));
        dxb M2 = hxb.M(i3);
        frameLayout2.setBackground(K2);
        hxb.j(frameLayout2, K2, M2, null, ewbVar);
        frameLayout.addView(frameLayout2, b1f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        lf0Var.setAnimatedEmojiDrawable(new pm(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(lf0Var, b1f.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.S1 = textView;
        ah4.w(textView, i2, ewbVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.T1 = textView2;
        hxb.X(textView2, i2, ewbVar);
        textView2.setTextSize(1, 14.0f);
        gp9.q(textView2, 17, null, 2131754963);
        this.k1.setTitle(aiComposeTone.title);
        int i4 = jwb.a7;
        this.a0 = i4;
        o0(jwb.w0(i4, this.H0));
        ye9 ye9Var = this.j1;
        int i5 = this.s0;
        ye9Var.setPadding(i5, 0, i5, am.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.y1();
        this.j1.setOnItemClickListener(new u(this, (byte) 1));
        this.B1 = false;
        this.A1 = am.M(36.0f);
        this.q1 = 0.35f;
        this.E1 = true;
        e0 e0Var = new e0(this);
        e0Var.m = false;
        e0Var.C = false;
        e0Var.o(r63.h);
        e0Var.n(350L);
        this.j1.setItemAnimator(e0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        frameLayout3.setPadding(am.M(16.0f), am.M(6.0f), am.M(16.0f), am.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{jwb.r1(0.0f, jwb.w0(i4, this.H0)), jwb.w0(i4, this.H0), jwb.w0(i4, this.H0)}));
        FrameLayout.LayoutParams e = b1f.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        FrameLayout.LayoutParams d = b1f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout4, d);
        l61 i10 = gwb.i(24, ewbVar, context, true);
        this.W1 = i10;
        if (T0()) {
            i = 2131754977;
        } else {
            i = 2131755002;
        }
        i10.setText(jh6.M0(i, null));
        i10.setOnClickListener(new c0(this, aiComposeTone, ewbVar, (byte) 0));
        frameLayout3.addView(i10, b1f.e(-1, 48, 119));
        this.X1.O(false);
    }

    public static SpannableStringBuilder U0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = am.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) jh6.M0(2131748506, null));
            sg6 sg6Var = new sg6(null, M, 0, null);
            sg6Var.f = am.M(6.0f);
            sg6Var.h = 0.5f;
            sg6Var.n = true;
            spannableStringBuilder.setSpan(sg6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.H0);
        this.X1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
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
        kua titleTextView = sz0Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = sz0Var.getTranslationY() + am.m;
        ImageView imageView = this.Q1;
        imageView.setTranslationY(((1.0f - f) * am.M(28.0f)) + (((sz0Var.getHeight() - am.m) - imageView.getHeight()) / 2.0f) + translationY);
    }

    public final boolean T0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.O1;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
            int i = 0;
            while (true) {
                tc tcVar = this.P1;
                if (i >= tcVar.b.size()) {
                    break;
                }
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) tcVar.b.get(i);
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
        if (i == ru7.c4) {
            if (T0()) {
                i3 = 2131754977;
            } else {
                i3 = 2131755002;
            }
            this.W1.setText(jh6.M0(i3, null));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ru7.f(this.a).n(this, ru7.c4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int w0 = jwb.w0(jwb.a7, this.H0);
            if (w0 != this.a2) {
                this.a2 = w0;
                o0(w0);
                this.U1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{jwb.r1(0.0f, w0), w0, w0}));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        ru7.f(this.a).b(this, ru7.c4);
    }
}
