package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class l3a extends FrameLayout {
    public final TextView a;
    public final t49 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final g4a f;

    public l3a(g4a g4aVar, Context context, boolean z) {
        super(context);
        int i;
        this.f = g4aVar;
        LinearLayout j = mk9.j(context, 0);
        if (z) {
            i = 3;
        } else {
            i = 17;
        }
        addView(j, dve.e(-2, -2, i));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624310, 20, 20, null);
        int i2 = brb.Lf;
        wqb wqbVar = g4aVar.a1;
        asb.s(imageView, i2, wqbVar, PorterDuff.Mode.SRC_ATOP);
        j.addView((View) imageView, dve.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        asb.X(textView, i2, wqbVar);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, dve.r(-2, -2, 17));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232102);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView2, brb.Nf, wqbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView2, dve.e(24, 24, 21));
    }

    public final void a(String str, boolean z) {
        this.a.setText(str);
        b(z);
    }

    public final void b(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = f;
        float L = (1.0f - this.d) * hm.L(-8.0f);
        t49 t49Var = this.b;
        t49Var.setTranslationX(L);
        this.a.setTranslationX((1.0f - this.d) * hm.L(-8.0f));
        t49Var.setAlpha(this.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(30.0f), 1073741824));
    }
}
