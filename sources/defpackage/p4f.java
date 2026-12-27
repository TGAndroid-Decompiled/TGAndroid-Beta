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
public final class p4f extends FrameLayout implements hrd {
    public final ImageView a;
    public final TextView b;
    public final vz0 c;
    public pn d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public p4f(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, tzg.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        qsd.X(textView, ord.A6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, tzg.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        vz0 vz0Var = new vz0((byte) 12, context, this);
        this.c = vz0Var;
        qsd.X(vz0Var, ord.s6, null);
        vz0Var.setTextSize(1, 13.0f);
        vz0Var.setMaxLines(1);
        vz0Var.setEllipsize(truncateAt);
        vz0Var.setPivotX(0.0f);
        addView(vz0Var, tzg.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231253);
        qsd.s(imageView2, ord.u6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, tzg.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(an.M(64.0f), getHeight() - 1, getWidth(), getHeight(), ord.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                ord.B1(ord.q1(0.1f, ord.v0(null, ord.A6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
