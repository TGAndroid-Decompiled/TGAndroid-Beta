package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class e6d extends FrameLayout implements bwb {
    public final ImageView a;
    public final TextView b;
    public final ny0 c;
    public pm d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public e6d(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, b1f.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        hxb.X(textView, jwb.G6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, b1f.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        ny0 ny0Var = new ny0((byte) 12, context, this);
        this.c = ny0Var;
        hxb.X(ny0Var, jwb.y6, null);
        ny0Var.setTextSize(1, 13.0f);
        ny0Var.setMaxLines(1);
        ny0Var.setEllipsize(truncateAt);
        ny0Var.setPivotX(0.0f);
        addView(ny0Var, b1f.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231250);
        hxb.s(imageView2, jwb.A6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, b1f.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(am.M(64.0f), getHeight() - 1, getWidth(), getHeight(), jwb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                jwb.C1(jwb.r1(0.1f, jwb.x0(null, jwb.G6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
