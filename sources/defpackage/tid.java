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
public final class tid extends FrameLayout implements c6c {
    public final ImageView a;
    public final TextView b;
    public final bz0 c;
    public rm d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public tid(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, zdf.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        m7c.X(textView, j6c.A6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, zdf.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        bz0 bz0Var = new bz0((byte) 12, context, this);
        this.c = bz0Var;
        m7c.X(bz0Var, j6c.s6, null);
        bz0Var.setTextSize(1, 13.0f);
        bz0Var.setMaxLines(1);
        bz0Var.setEllipsize(truncateAt);
        bz0Var.setPivotX(0.0f);
        addView(bz0Var, zdf.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231252);
        m7c.s(imageView2, j6c.u6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, zdf.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(cm.M(64.0f), getHeight() - 1, getWidth(), getHeight(), j6c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                j6c.A1(j6c.p1(0.1f, j6c.v0(null, j6c.A6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
