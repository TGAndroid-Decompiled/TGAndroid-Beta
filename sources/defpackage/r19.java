package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class r19 extends LinearLayout implements kvb {
    public final hy8 a;
    public final lf6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public r19(Context context, hy8 hy8Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = hy8Var;
        setOrientation(1);
        lf6 lf6Var = new lf6();
        this.b = lf6Var;
        int i6 = svb.G6;
        int w0 = svb.w0(i6, hy8Var);
        lf6Var.g(svb.r1(0.05f, w0), svb.r1(0.15f, w0), svb.r1(0.1f, w0), svb.r1(0.3f, w0));
        lf6Var.j(4.0f);
        lf6Var.x.setStrokeWidth(ul.M(1.0f));
        imageReceiver.q0(ul.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        qwb.X(textView, i6, hy8Var);
        textView.setTextSize(1, 16.0f);
        boolean z = fg6.a0;
        if (z) {
            i2 = 70;
        } else {
            i2 = 18;
        }
        if (z) {
            i3 = 18;
        } else {
            i3 = 70;
        }
        addView(textView, n0f.t(-1, -2, 55, i2, 10, i3, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(fg6.a0 ? 5 : 3);
        qwb.X(textView2, svb.z6, hy8Var);
        textView2.setText(fg6.M0(2131752663, null));
        textView2.setTextSize(1, 13.0f);
        boolean z2 = fg6.a0;
        if (z2) {
            i4 = 70;
        } else {
            i4 = 18;
        }
        if (z2) {
            i5 = 18;
        } else {
            i5 = 70;
        }
        addView(textView2, n0f.t(-1, -2, 55, i4, 0, i5, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(sr5.p(x5d.b(tL_businessLocation.geo_point, ul.M(44.0f), ul.M(44.0f), 15, Math.min(2, (int) Math.ceil(ul.p)))), "44_44", this.b, 0L, null, null, 0);
            } else {
                imageReceiver.g0(null);
            }
        }
        this.e = z;
        setPadding(0, 0, 0, z ? 1 : 0);
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int width;
        float f;
        if (fg6.a0) {
            width = ul.M(16.0f);
        } else {
            width = getWidth() - ul.M(60.0f);
        }
        float f2 = width;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(f2, ul.M(8.0f), ul.M(44.0f), ul.M(44.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = svb.V0("paintDivider", this.a);
            if (V0 == null) {
                V0 = svb.j0;
            }
            Paint paint = V0;
            float f3 = 21.33f;
            if (fg6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = ul.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width2 = getWidth();
            if (!fg6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width2 - ul.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        lf6 lf6Var = this.b;
        if (lf6Var != null) {
            try {
                int w0 = svb.w0(svb.G6, this.a);
                lf6Var.g(svb.r1(0.05f, w0), svb.r1(0.15f, w0), svb.r1(0.1f, w0), svb.r1(0.3f, w0));
                invalidate();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
