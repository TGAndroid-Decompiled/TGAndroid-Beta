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
public final class k4a extends FrameLayout {
    public final TextView a;
    public final s59 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final f5a f;

    public k4a(f5a f5aVar, Context context, boolean z) {
        super(context);
        int i;
        this.f = f5aVar;
        LinearLayout i2 = jl9.i(context, 0);
        if (z) {
            i = 3;
        } else {
            i = 17;
        }
        addView(i2, rwe.e(-2, -2, i));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624312, 20, 20, null);
        int i3 = xrb.Lf;
        trb trbVar = f5aVar.a1;
        vsb.s(imageView, i3, trbVar, PorterDuff.Mode.SRC_ATOP);
        i2.addView((View) imageView, rwe.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        vsb.X(textView, i3, trbVar);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        i2.addView(textView, rwe.r(-2, -2, 17));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232104);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        vsb.s(imageView2, xrb.Nf, trbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView2, rwe.e(24, 24, 21));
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
        float M = (1.0f - this.d) * hl.M(-8.0f);
        s59 s59Var = this.b;
        s59Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * hl.M(-8.0f));
        s59Var.setAlpha(this.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(30.0f), 1073741824));
    }
}
