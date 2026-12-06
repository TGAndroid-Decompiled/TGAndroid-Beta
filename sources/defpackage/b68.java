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
public final class b68 extends FrameLayout implements kvb {
    public boolean a;
    public int b;
    public final int c;
    public final nvb d;
    public final FrameLayout e;
    public final gf0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public b68(int i, nvb nvbVar, Context context) {
        super(context);
        this.c = i;
        this.d = nvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, n0f.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        gf0 gf0Var = new gf0(context);
        this.f = gf0Var;
        gf0Var.setImageResource(2131232040);
        a();
        frameLayout.addView(gf0Var, n0f.e(36, 36, 17));
        TextView b = s8f.b(context, 15.0f, svb.G6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, n0f.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = svb.y6;
        TextView b2 = s8f.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, n0f.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231250);
        qwb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i3, nvbVar), 1, -1);
        mwb M = qwb.M(i3);
        imageView.setBackground(f0);
        qwb.j(imageView, f0, null, M, nvbVar);
        addView(imageView, n0f.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = svb.r1(0.3f, svb.w0(svb.G6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.s) {
            Paint V0 = svb.V0("paintDivider", this.d);
            if (V0 == null) {
                V0 = svb.j0;
            }
            Paint paint = V0;
            float f2 = 72.0f;
            if (fg6.a0) {
                f = 0.0f;
            } else {
                f = 72.0f;
            }
            float M = ul.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!fg6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - ul.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        gf0 gf0Var;
        int r1;
        try {
            if (this.a && (gf0Var = this.f) != null && (r1 = svb.r1(0.3f, svb.w0(svb.G6, this.d))) != this.b) {
                this.b = r1;
                gf0Var.setColorFilter(new PorterDuffColorFilter(r1, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
