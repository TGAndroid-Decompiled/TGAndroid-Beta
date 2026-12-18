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
public final class re8 extends FrameLayout implements c6c {
    public boolean a;
    public int b;
    public final int c;
    public final f6c d;
    public final FrameLayout e;
    public final xf0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public re8(int i, f6c f6cVar, Context context) {
        super(context);
        this.c = i;
        this.d = f6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, zdf.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        this.f = xf0Var;
        xf0Var.setImageResource(2131232046);
        a();
        frameLayout.addView(xf0Var, zdf.e(36, 36, 17));
        TextView b = ymf.b(context, 15.0f, j6c.A6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, zdf.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = j6c.s6;
        TextView b2 = ymf.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, zdf.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231252);
        m7c.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i3, f6cVar), 1, -1);
        i7c M = m7c.M(i3);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, f6cVar);
        addView(imageView, zdf.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = j6c.p1(0.3f, j6c.u0(j6c.A6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.s) {
            Paint T0 = j6c.T0(this.d);
            if (T0 == null) {
                T0 = j6c.h0;
            }
            Paint paint = T0;
            float f2 = 72.0f;
            if (on6.a0) {
                f = 0.0f;
            } else {
                f = 72.0f;
            }
            float M = cm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!on6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - cm.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        xf0 xf0Var;
        int p1;
        try {
            if (this.a && (xf0Var = this.f) != null && (p1 = j6c.p1(0.3f, j6c.u0(j6c.A6, this.d))) != this.b) {
                this.b = p1;
                xf0Var.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
