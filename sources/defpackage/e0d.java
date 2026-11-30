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
public final class e0d extends FrameLayout implements hqb {
    public final ImageView a;
    public final TextView b;
    public final fx0 c;
    public vl d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public e0d(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, que.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        nrb.X(textView, pqb.G6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, que.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        fx0 fx0Var = new fx0((byte) 11, context, this);
        this.c = fx0Var;
        nrb.X(fx0Var, pqb.y6, null);
        fx0Var.setTextSize(1, 13.0f);
        fx0Var.setMaxLines(1);
        fx0Var.setEllipsize(truncateAt);
        fx0Var.setPivotX(0.0f);
        addView(fx0Var, que.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231250);
        nrb.s(imageView2, pqb.A6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, que.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(gl.M(64.0f), getHeight() - 1, getWidth(), getHeight(), pqb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                pqb.A1(pqb.p1(0.1f, pqb.w0(null, pqb.G6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
