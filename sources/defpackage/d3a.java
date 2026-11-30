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
public final class d3a extends FrameLayout {
    public final TextView a;
    public final m49 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final y3a f;

    public d3a(y3a y3aVar, Context context, boolean z) {
        super(context);
        int i;
        this.f = y3aVar;
        LinearLayout j = ck9.j(context, 0);
        if (z) {
            i = 3;
        } else {
            i = 17;
        }
        addView(j, que.e(-2, -2, i));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624312, 20, 20, null);
        int i2 = pqb.Lf;
        kqb kqbVar = y3aVar.a1;
        nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.SRC_ATOP);
        j.addView((View) imageView, que.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        nrb.X(textView, i2, kqbVar);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, que.r(-2, -2, 17));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232104);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        nrb.s(imageView2, pqb.Nf, kqbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView2, que.e(24, 24, 21));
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
        m49 m49Var = this.b;
        m49Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * gl.M(-8.0f));
        m49Var.setAlpha(this.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), 1073741824));
    }
}
