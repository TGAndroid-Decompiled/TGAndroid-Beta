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
public final class n9a extends FrameLayout {
    public final TextView a;
    public final db9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final jaa f;

    public n9a(jaa jaaVar, Context context, boolean z) {
        super(context);
        int i;
        this.f = jaaVar;
        LinearLayout i2 = ms9.i(context, 0);
        if (z) {
            i = 3;
        } else {
            i = 17;
        }
        addView(i2, x2f.e(-2, -2, i));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624313, 20, 20, null);
        int i3 = vxb.Ff;
        rxb rxbVar = jaaVar.a1;
        xyb.s(imageView, i3, rxbVar, PorterDuff.Mode.SRC_ATOP);
        i2.addView((View) imageView, x2f.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        xyb.X(textView, i3, rxbVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        i2.addView(textView, x2f.r(-2, -2, 17));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232106);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        xyb.s(imageView2, vxb.Hf, rxbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView2, x2f.e(24, 24, 21));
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
        float M = (1.0f - this.d) * bm.M(-8.0f);
        db9 db9Var = this.b;
        db9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * bm.M(-8.0f));
        db9Var.setAlpha(this.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), 1073741824));
    }
}
