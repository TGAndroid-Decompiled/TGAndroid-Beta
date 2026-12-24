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
public final class fc9 extends LinearLayout implements e8c {
    public final h8c a;
    public final do6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public fc9(Context context, h8c h8cVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = h8cVar;
        setOrientation(1);
        do6 do6Var = new do6();
        this.b = do6Var;
        int i6 = l8c.A6;
        int u0 = l8c.u0(i6, h8cVar);
        do6Var.h(l8c.q1(0.05f, u0), l8c.q1(0.15f, u0), l8c.q1(0.1f, u0), l8c.q1(0.3f, u0));
        do6Var.k(4.0f);
        do6Var.x.setStrokeWidth(cn.M(1.0f));
        imageReceiver.p0(cn.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        n9c.X(textView, i6, h8cVar);
        textView.setTextSize(1, 16.0f);
        boolean z = xo6.a0;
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
        addView(textView, mgf.t(-1, -2, 55, i2, 10, i3, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(xo6.a0 ? 5 : 3);
        j19.y(textView2, l8c.t6, h8cVar, null, 2131752632);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = xo6.a0;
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
        addView(textView2, mgf.t(-1, -2, 55, i4, 0, i5, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.b0(xz5.p(kld.b(tL_businessLocation.geo_point, cn.M(44.0f), cn.M(44.0f), 15, Math.min(2, (int) Math.ceil(cn.p)))), "44_44", this.b, 0L, null, null, 0);
            } else {
                imageReceiver.f0(null);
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
        if (xo6.a0) {
            width = cn.M(16.0f);
        } else {
            width = getWidth() - cn.M(60.0f);
        }
        float f2 = width;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.h0(f2, cn.M(8.0f), cn.M(44.0f), cn.M(44.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = l8c.V0(this.a);
            if (V0 == null) {
                V0 = l8c.h0;
            }
            Paint paint = V0;
            float f3 = 21.33f;
            if (xo6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = cn.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width2 = getWidth();
            if (!xo6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width2 - cn.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        do6 do6Var = this.b;
        if (do6Var != null) {
            try {
                int u0 = l8c.u0(l8c.A6, this.a);
                do6Var.h(l8c.q1(0.05f, u0), l8c.q1(0.15f, u0), l8c.q1(0.1f, u0), l8c.q1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                tk4.g(e, true);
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
