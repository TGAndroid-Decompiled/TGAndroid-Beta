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
public final class d6a extends FrameLayout {
    public final TextView a;
    public final o79 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final y6a f;

    public d6a(y6a y6aVar, Context context, boolean z) {
        super(context);
        int i;
        this.f = y6aVar;
        LinearLayout i2 = ep9.i(context, 0);
        if (z) {
            i = 3;
        } else {
            i = 17;
        }
        addView(i2, sye.e(-2, -2, i));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624312, 20, 20, null);
        int i3 = wtb.Lf;
        stb stbVar = y6aVar.a1;
        uub.s(imageView, i3, stbVar, PorterDuff.Mode.SRC_ATOP);
        i2.addView((View) imageView, sye.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        uub.X(textView, i3, stbVar);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        i2.addView(textView, sye.r(-2, -2, 17));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232104);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView2, wtb.Nf, stbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView2, sye.e(24, 24, 21));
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
        float M = (1.0f - this.d) * pl.M(-8.0f);
        o79 o79Var = this.b;
        o79Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * pl.M(-8.0f));
        o79Var.setAlpha(this.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(30.0f), 1073741824));
    }
}
