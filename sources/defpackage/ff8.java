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
public final class ff8 extends FrameLayout implements w6c {
    public boolean a;
    public int b;
    public final int c;
    public final z6c d;
    public final FrameLayout e;
    public final yg0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public ff8(int i, z6c z6cVar, Context context) {
        super(context);
        this.c = i;
        this.d = z6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, eff.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.f = yg0Var;
        yg0Var.setImageResource(2131232047);
        a();
        frameLayout.addView(yg0Var, eff.e(36, 36, 17));
        TextView b = eof.b(context, 15.0f, d7c.A6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, eff.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = d7c.s6;
        TextView b2 = eof.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, eff.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        f8c.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i3, z6cVar), 1, -1);
        b8c M = f8c.M(i3);
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, M, z6cVar);
        addView(imageView, eff.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = d7c.q1(0.3f, d7c.u0(d7c.A6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.s) {
            Paint V0 = d7c.V0(this.d);
            if (V0 == null) {
                V0 = d7c.h0;
            }
            Paint paint = V0;
            float f2 = 72.0f;
            if (uo6.a0) {
                f = 0.0f;
            } else {
                f = 72.0f;
            }
            float M = cn.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!uo6.a0) {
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
            if (this.a && (yg0Var = this.f) != null && (q1 = d7c.q1(0.3f, d7c.u0(d7c.A6, this.d))) != this.b) {
                this.b = q1;
                yg0Var.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
