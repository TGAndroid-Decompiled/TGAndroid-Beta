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
public final class lb3 extends FrameLayout {
    public final ImageView a;
    public final TextView b;
    public final ImageView c;
    public final TextView d;
    public boolean e;

    public lb3(vb3 vb3Var, Context context) {
        super(context);
        int i;
        int i2;
        xyb.h(vxb.X5, null, this);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, x2f.d(28, 28.0f, i | 16, 18.0f, 0.0f, 18.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(2.0f);
        if (fi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(linearLayout, x2f.i(-1.0f, -2.0f, i2 | 16, 64.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        if (fi6.a0) {
            linearLayout2.setGravity(5);
        }
        linearLayout2.setWeightSum(2.0f);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        int i3 = vxb.A6;
        xyb.X(textView, i3, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        textView.setLines(1);
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131230874);
        xyb.s(imageView2, i3, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setTranslationY(bm.M(1.0f));
        imageView2.setVisibility(8);
        if (fi6.a0) {
            linearLayout2.addView(imageView2, x2f.t(16, 16, 21, 3, 0, 0, 0));
            linearLayout2.addView(textView, x2f.r(-2, -2, 21));
        } else {
            linearLayout2.addView(textView, x2f.r(-2, -2, 16));
            linearLayout2.addView(imageView2, x2f.t(16, 16, 16, 3, 0, 0, 0));
        }
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        xyb.X(textView2, vxb.i6, null);
        textView2.setGravity(fi6.a0 ? 3 : 5);
        if (fi6.a0) {
            linearLayout.addView(textView2, x2f.r(-2, -2, 19));
            linearLayout.addView(linearLayout2, x2f.p(0, -2, 2.0f, 21));
            return;
        }
        linearLayout.addView(linearLayout2, x2f.p(0, -2, 2.0f, 16));
        linearLayout.addView(textView2, x2f.r(-2, -2, 21));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.e) {
            if (fi6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(64.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fi6.a0) {
                i = bm.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, vxb.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }
}
