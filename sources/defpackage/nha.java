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
public final class nha extends FrameLayout {
    public final TextView a;
    public final ei9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final iia f;

    public nha(iia iiaVar, Context context, boolean z) {
        super(context);
        int i;
        this.f = iiaVar;
        LinearLayout k = le9.k(context, 0);
        if (z) {
            i = 3;
        } else {
            i = 17;
        }
        addView(k, zdf.e(-2, -2, i));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624326, 20, 20, null);
        int i2 = j6c.Ff;
        f6c f6cVar = iiaVar.d1;
        m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.SRC_ATOP);
        k.addView((View) imageView, zdf.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        m7c.X(textView, i2, f6cVar);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        k.addView(textView, zdf.r(-2, -2, 17));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232110);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView2, j6c.Hf, f6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView2, zdf.e(24, 24, 21));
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
        float M = (1.0f - this.d) * cm.M(-8.0f);
        ei9 ei9Var = this.b;
        ei9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * cm.M(-8.0f));
        ei9Var.setAlpha(this.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(30.0f), 1073741824));
    }
}
