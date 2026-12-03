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
public final class f0 extends lz0 implements zr7 {
    public final TL_aicompose.AiComposeTone O1;
    public final qc P1;
    public final ImageView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final TextView T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final a61 W1;
    public kfc X1;
    public int Y1;
    public final TL_aicompose.aiComposeToneExample[] Z1;
    public int a2;

    public f0(Context context, TL_aicompose.AiComposeTone aiComposeTone, rtb rtbVar) {
        super(context, null, false, false, 2, rtbVar);
        int i;
        this.Y1 = 0;
        qc Q1 = yg7.s1(this.a).Q1();
        this.P1 = Q1;
        Q1.b();
        this.O1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[yg7.s1(this.a).l4.b0.f()];
        this.Z1 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i2 = wtb.G6;
        uub.s(imageView, i2, rtbVar, PorterDuff.Mode.SRC_ATOP);
        eg0 f0 = wtb.f0(wtb.p1(0.1f, wtb.v0(i2, this.H0)), 1, -1);
        qub K = uub.K(0.1f, i2);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, K, rtbVar);
        this.b.addView(imageView, sye.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        d5f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b0(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = ol.M(100.0f);
        int i3 = wtb.d6;
        ShapeDrawable K2 = wtb.K(M, wtb.v0(i3, rtbVar));
        qub M2 = uub.M(i3);
        frameLayout2.setBackground(K2);
        uub.j(frameLayout2, K2, M2, null, rtbVar);
        frameLayout.addView(frameLayout2, sye.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        af0 af0Var = new af0(context);
        af0Var.setAnimatedEmojiDrawable(new dm(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(af0Var, sye.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.S1 = textView;
        ig4.w(textView, i2, rtbVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.T1 = textView2;
        uub.X(textView2, i2, rtbVar);
        textView2.setTextSize(1, 14.0f);
        cn9.q(textView2, 17, null, 2131754963);
        this.k1.setTitle(aiComposeTone.title);
        int i4 = wtb.a7;
        this.a0 = i4;
        o0(wtb.v0(i4, this.H0));
        lc9 lc9Var = this.j1;
        int i5 = this.s0;
        lc9Var.setPadding(i5, 0, i5, ol.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.y1();
        this.j1.setOnItemClickListener(new u(this, (byte) 1));
        this.B1 = false;
        this.A1 = ol.M(36.0f);
        this.q1 = 0.35f;
        this.E1 = true;
        e0 e0Var = new e0(this);
        e0Var.m = false;
        e0Var.C = false;
        e0Var.o(j63.h);
        e0Var.n(350L);
        this.j1.setItemAnimator(e0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        frameLayout3.setPadding(ol.M(16.0f), ol.M(6.0f), ol.M(16.0f), ol.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{wtb.p1(0.0f, wtb.v0(i4, this.H0)), wtb.v0(i4, this.H0), wtb.v0(i4, this.H0)}));
        FrameLayout.LayoutParams e = sye.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        FrameLayout.LayoutParams d = sye.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout4, d);
        a61 i10 = ttb.i(24, rtbVar, context, true);
        this.W1 = i10;
        if (T0()) {
            i = 2131754977;
        } else {
            i = 2131755002;
        }
        i10.setText(of6.M0(i, null));
        i10.setOnClickListener(new c0(this, aiComposeTone, rtbVar, (byte) 0));
        frameLayout3.addView(i10, sye.e(-1, 48, 119));
        this.X1.O(false);
    }

    public static SpannableStringBuilder U0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = ol.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) of6.M0(2131748522, null));
            xe6 xe6Var = new xe6(null, M, 0, null);
            xe6Var.f = ol.M(6.0f);
            xe6Var.h = 0.5f;
            xe6Var.n = true;
            spannableStringBuilder.setSpan(xe6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(lc9Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.H0);
        this.X1 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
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
        hz0 hz0Var = this.k1;
        tra titleTextView = hz0Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = hz0Var.getTranslationY() + ol.m;
        ImageView imageView = this.Q1;
        imageView.setTranslationY(((1.0f - f) * ol.M(28.0f)) + (((hz0Var.getHeight() - ol.m) - imageView.getHeight()) / 2.0f) + translationY);
    }

    public final boolean T0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.O1;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
            int i = 0;
            while (true) {
                qc qcVar = this.P1;
                if (i >= qcVar.b.size()) {
                    break;
                }
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) qcVar.b.get(i);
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
        if (i == ds7.a4) {
            if (T0()) {
                i3 = 2131754977;
            } else {
                i3 = 2131755002;
            }
            this.W1.setText(of6.M0(i3, null));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ds7.f(this.a).n(this, ds7.a4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = wtb.v0(wtb.a7, this.H0);
            if (v0 != this.a2) {
                this.a2 = v0;
                o0(v0);
                this.U1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{wtb.p1(0.0f, v0), v0, v0}));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        ds7.f(this.a).b(this, ds7.a4);
    }
}
