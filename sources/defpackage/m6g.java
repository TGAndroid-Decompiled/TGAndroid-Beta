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
public final class m6g extends FrameLayout implements tue {
    public final ImageView a;
    public final TextView b;
    public final ky0 c;
    public en d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public m6g(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, g2i.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        bwe.X(textView, ave.A6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, g2i.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        ky0 ky0Var = new ky0((byte) 12, context, this);
        this.c = ky0Var;
        bwe.X(ky0Var, ave.s6, null);
        ky0Var.setTextSize(1, 13.0f);
        ky0Var.setMaxLines(1);
        ky0Var.setEllipsize(truncateAt);
        ky0Var.setPivotX(0.0f);
        addView(ky0Var, g2i.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231253);
        bwe.s(imageView2, ave.u6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, g2i.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(pm.M(64.0f), getHeight() - 1, getWidth(), getHeight(), ave.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                ave.B1(ave.q1(0.1f, ave.v0(null, ave.A6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
