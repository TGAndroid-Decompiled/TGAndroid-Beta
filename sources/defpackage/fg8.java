package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class fg8 extends FrameLayout implements e8c {
    public boolean a;
    public int b;
    public final int c;
    public final h8c d;
    public final FrameLayout e;
    public final yg0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public fg8(int i, h8c h8cVar, Context context) {
        super(context);
        this.c = i;
        this.d = h8cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, mgf.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.f = yg0Var;
        yg0Var.setImageResource(2131232047);
        a();
        frameLayout.addView(yg0Var, mgf.e(36, 36, 17));
        TextView b = lpf.b(context, 15.0f, l8c.A6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, mgf.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = l8c.s6;
        TextView b2 = lpf.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, mgf.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        n9c.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i3, h8cVar), 1, -1);
        j9c M = n9c.M(i3);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M, h8cVar);
        addView(imageView, mgf.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = l8c.q1(0.3f, l8c.u0(l8c.A6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.s) {
            Paint V0 = l8c.V0(this.d);
            if (V0 == null) {
                V0 = l8c.h0;
            }
            Paint paint = V0;
            float f2 = 72.0f;
            if (xo6.a0) {
                f = 0.0f;
            } else {
                f = 72.0f;
            }
            float M = cn.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!xo6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - cn.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        yg0 yg0Var;
        int q1;
        try {
            if (this.a && (yg0Var = this.f) != null && (q1 = l8c.q1(0.3f, l8c.u0(l8c.A6, this.d))) != this.b) {
                this.b = q1;
                yg0Var.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
