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
public final class via extends FrameLayout {
    public final TextView a;
    public final tj9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final pja f;

    public via(pja pjaVar, Context context, boolean z) {
        super(context);
        int i;
        this.f = pjaVar;
        LinearLayout j = de9.j(context, 0);
        if (z) {
            i = 3;
        } else {
            i = 17;
        }
        addView(j, tzg.e(-2, -2, i));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624327, 20, 20, null);
        int i2 = ord.Ff;
        krd krdVar = pjaVar.d1;
        qsd.s(imageView, i2, krdVar, PorterDuff.Mode.SRC_ATOP);
        j.addView((View) imageView, tzg.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        qsd.X(textView, i2, krdVar);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, tzg.r(-2, -2, 17));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232111);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(imageView2, ord.Hf, krdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView2, tzg.e(24, 24, 21));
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
        float M = (1.0f - this.d) * an.M(-8.0f);
        tj9 tj9Var = this.b;
        tj9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * an.M(-8.0f));
        tj9Var.setAlpha(this.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(30.0f), 1073741824));
    }
}
