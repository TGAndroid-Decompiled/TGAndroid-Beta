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
public final class m5a extends FrameLayout {
    public final TextView a;
    public final u69 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final h6a f;

    public m5a(h6a h6aVar, Context context, boolean z) {
        super(context);
        int i;
        this.f = h6aVar;
        LinearLayout i2 = mm9.i(context, 0);
        if (z) {
            i = 3;
        } else {
            i = 17;
        }
        addView(i2, uxe.e(-2, -2, i));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624312, 20, 20, null);
        int i3 = ctb.Lf;
        ysb ysbVar = h6aVar.a1;
        aub.s(imageView, i3, ysbVar, PorterDuff.Mode.SRC_ATOP);
        i2.addView((View) imageView, uxe.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        aub.X(textView, i3, ysbVar);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        i2.addView(textView, uxe.r(-2, -2, 17));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232104);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        aub.s(imageView2, ctb.Nf, ysbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView2, uxe.e(24, 24, 21));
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
        float M = (1.0f - this.d) * gl.M(-8.0f);
        u69 u69Var = this.b;
        u69Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * gl.M(-8.0f));
        u69Var.setAlpha(this.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), 1073741824));
    }
}
