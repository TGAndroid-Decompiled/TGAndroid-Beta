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
public final class i8d extends FrameLayout implements vxb {
    public final ImageView a;
    public final TextView b;
    public final ny0 c;
    public qm d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public i8d(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, h3f.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        ezb.X(textView, cyb.A6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, h3f.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        ny0 ny0Var = new ny0((byte) 12, context, this);
        this.c = ny0Var;
        ezb.X(ny0Var, cyb.s6, null);
        ny0Var.setTextSize(1, 13.0f);
        ny0Var.setMaxLines(1);
        ny0Var.setEllipsize(truncateAt);
        ny0Var.setPivotX(0.0f);
        addView(ny0Var, h3f.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231250);
        ezb.s(imageView2, cyb.u6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, h3f.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(bm.M(64.0f), getHeight() - 1, getWidth(), getHeight(), cyb.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                cyb.A1(cyb.p1(0.1f, cyb.v0(null, cyb.A6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
