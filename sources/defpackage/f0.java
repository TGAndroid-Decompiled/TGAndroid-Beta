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
public final class f0 extends zy0 implements jr7 {
    public final TL_aicompose.AiComposeTone O1;
    public final ic P1;
    public final ImageView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final TextView T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final o51 W1;
    public oec X1;
    public int Y1;
    public final TL_aicompose.aiComposeToneExample[] Z1;
    public int a2;

    public f0(Context context, TL_aicompose.AiComposeTone aiComposeTone, ysb ysbVar) {
        super(context, null, false, false, 2, ysbVar);
        int i;
        this.Y1 = 0;
        ic Q1 = fg7.s1(this.a).Q1();
        this.P1 = Q1;
        Q1.b();
        this.O1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[fg7.s1(this.a).l4.a0.f()];
        this.Z1 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i2 = ctb.G6;
        aub.s(imageView, i2, ysbVar, PorterDuff.Mode.SRC_ATOP);
        rf0 f0 = ctb.f0(ctb.p1(0.1f, ctb.v0(i2, this.H0)), 1, -1);
        wtb K = aub.K(0.1f, i2);
        imageView.setBackground(f0);
        aub.j(imageView, f0, null, K, ysbVar);
        this.b.addView(imageView, uxe.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        f4f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b0(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = gl.M(100.0f);
        int i3 = ctb.d6;
        ShapeDrawable K2 = ctb.K(M, ctb.v0(i3, ysbVar));
        wtb M2 = aub.M(i3);
        frameLayout2.setBackground(K2);
        aub.j(frameLayout2, K2, M2, null, ysbVar);
        frameLayout.addView(frameLayout2, uxe.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        ne0 ne0Var = new ne0(context);
        ne0Var.setAnimatedEmojiDrawable(new vl(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(ne0Var, uxe.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.S1 = textView;
        of4.x(textView, i2, ysbVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.T1 = textView2;
        aub.X(textView2, i2, ysbVar);
        textView2.setTextSize(1, 14.0f);
        mm9.p(textView2, 17, null, 2131754963);
        this.k1.setTitle(aiComposeTone.title);
        int i4 = ctb.a7;
        this.a0 = i4;
        o0(ctb.v0(i4, this.H0));
        tb9 tb9Var = this.j1;
        int i5 = this.s0;
        tb9Var.setPadding(i5, 0, i5, gl.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.x1();
        this.j1.setOnItemClickListener(new u(this, (byte) 1));
        this.B1 = false;
        this.A1 = gl.M(36.0f);
        this.q1 = 0.35f;
        this.E1 = true;
        e0 e0Var = new e0(this);
        e0Var.m = false;
        e0Var.C = false;
        e0Var.o(q53.h);
        e0Var.n(350L);
        this.j1.setItemAnimator(e0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        frameLayout3.setPadding(gl.M(16.0f), gl.M(6.0f), gl.M(16.0f), gl.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ctb.p1(0.0f, ctb.v0(i4, this.H0)), ctb.v0(i4, this.H0), ctb.v0(i4, this.H0)}));
        FrameLayout.LayoutParams e = uxe.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        FrameLayout.LayoutParams d = uxe.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout4, d);
        o51 i10 = nsb.i(24, ysbVar, context, true);
        this.W1 = i10;
        if (T0()) {
            i = 2131754977;
        } else {
            i = 2131755002;
        }
        i10.setText(ve6.M0(i, null));
        i10.setOnClickListener(new c0(this, aiComposeTone, ysbVar, (byte) 0));
        frameLayout3.addView(i10, uxe.e(-1, 48, 119));
        this.X1.O(false);
    }

    public static SpannableStringBuilder U0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = gl.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) ve6.M0(2131748525, null));
            ee6 ee6Var = new ee6(null, M, 0, null);
            ee6Var.f = gl.M(6.0f);
            ee6Var.h = 0.5f;
            ee6Var.n = true;
            spannableStringBuilder.setSpan(ee6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(tb9Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.H0);
        this.X1 = oecVar;
        oecVar.r = false;
        return oecVar;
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
        vy0 vy0Var = this.k1;
        dra titleTextView = vy0Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = vy0Var.getTranslationY() + gl.m;
        ImageView imageView = this.Q1;
        imageView.setTranslationY(((1.0f - f) * gl.M(28.0f)) + (((vy0Var.getHeight() - gl.m) - imageView.getHeight()) / 2.0f) + translationY);
    }

    public final boolean T0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.O1;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
            int i = 0;
            while (true) {
                ic icVar = this.P1;
                if (i >= icVar.b.size()) {
                    break;
                }
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) icVar.b.get(i);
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
        if (i == nr7.a4) {
            if (T0()) {
                i3 = 2131754977;
            } else {
                i3 = 2131755002;
            }
            this.W1.setText(ve6.M0(i3, null));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        nr7.f(this.a).n(this, nr7.a4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = ctb.v0(ctb.a7, this.H0);
            if (v0 != this.a2) {
                this.a2 = v0;
                o0(v0);
                this.U1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ctb.p1(0.0f, v0), v0, v0}));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        nr7.f(this.a).b(this, nr7.a4);
    }
}
