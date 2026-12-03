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
public final class c6a extends FrameLayout {
    public final TextView a;
    public final n79 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final x6a f;

    public c6a(x6a x6aVar, Context context, boolean z) {
        super(context);
        int i;
        this.f = x6aVar;
        LinearLayout j = cn9.j(context, 0);
        if (z) {
            i = 3;
        } else {
            i = 17;
        }
        addView(j, sye.e(-2, -2, i));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624312, 20, 20, null);
        int i2 = wtb.Lf;
        rtb rtbVar = x6aVar.a1;
        uub.s(imageView, i2, rtbVar, PorterDuff.Mode.SRC_ATOP);
        j.addView((View) imageView, sye.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        uub.X(textView, i2, rtbVar);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, sye.r(-2, -2, 17));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232104);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView2, wtb.Nf, rtbVar, PorterDuff.Mode.MULTIPLY);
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
        float M = (1.0f - this.d) * ol.M(-8.0f);
        n79 n79Var = this.b;
        n79Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * ol.M(-8.0f));
        n79Var.setAlpha(this.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(30.0f), 1073741824));
    }
}
