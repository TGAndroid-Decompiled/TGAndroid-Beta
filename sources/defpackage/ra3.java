package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ra3 extends FrameLayout {
    public final ImageView a;
    public final TextView b;
    public final ImageView c;
    public final TextView d;
    public boolean e;

    public ra3(bb3 bb3Var, Context context) {
        super(context);
        int i;
        int i2;
        ane.h(yle.X5, null, this);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, euh.d(28, 28.0f, i | 16, 18.0f, 0.0f, 18.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(2.0f);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(linearLayout, euh.i(-1.0f, -2.0f, i2 | 16, 64.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        if (fj6.a0) {
            linearLayout2.setGravity(5);
        }
        linearLayout2.setWeightSum(2.0f);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        int i3 = yle.A6;
        ane.X(textView, i3, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        textView.setLines(1);
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131230875);
        ane.s(imageView2, i3, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setTranslationY(nm.M(1.0f));
        imageView2.setVisibility(8);
        if (fj6.a0) {
            linearLayout2.addView(imageView2, euh.t(16, 16, 21, 3, 0, 0, 0));
            linearLayout2.addView(textView, euh.r(-2, -2, 21));
        } else {
            linearLayout2.addView(textView, euh.r(-2, -2, 16));
            linearLayout2.addView(imageView2, euh.t(16, 16, 16, 3, 0, 0, 0));
        }
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        ane.X(textView2, yle.i6, null);
        textView2.setGravity(fj6.a0 ? 3 : 5);
        if (fj6.a0) {
            linearLayout.addView(textView2, euh.r(-2, -2, 19));
            linearLayout.addView(linearLayout2, euh.p(0, -2, 2.0f, 21));
            return;
        }
        linearLayout.addView(linearLayout2, euh.p(0, -2, 2.0f, 16));
        linearLayout.addView(textView2, euh.r(-2, -2, 21));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.e) {
            if (fj6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(64.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                i = nm.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, yle.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
    }
}
