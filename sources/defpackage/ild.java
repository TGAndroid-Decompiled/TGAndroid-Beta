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
public final class ild extends FrameLayout implements e8c {
    public final ImageView a;
    public final TextView b;
    public final a01 c;
    public rn d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public ild(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, mgf.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        n9c.X(textView, l8c.A6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, mgf.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        a01 a01Var = new a01((byte) 12, context, this);
        this.c = a01Var;
        n9c.X(a01Var, l8c.s6, null);
        a01Var.setTextSize(1, 13.0f);
        a01Var.setMaxLines(1);
        a01Var.setEllipsize(truncateAt);
        a01Var.setPivotX(0.0f);
        addView(a01Var, mgf.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231253);
        n9c.s(imageView2, l8c.u6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, mgf.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(cn.M(64.0f), getHeight() - 1, getWidth(), getHeight(), l8c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                l8c.B1(l8c.q1(0.1f, l8c.v0(null, l8c.A6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
