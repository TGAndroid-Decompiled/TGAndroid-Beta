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
public final class qa9 extends LinearLayout implements c6c {
    public final e79 a;
    public final um6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public qa9(Context context, e79 e79Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = e79Var;
        setOrientation(1);
        um6 um6Var = new um6();
        this.b = um6Var;
        int i6 = j6c.A6;
        int u0 = j6c.u0(i6, e79Var);
        um6Var.h(j6c.p1(0.05f, u0), j6c.p1(0.15f, u0), j6c.p1(0.1f, u0), j6c.p1(0.3f, u0));
        um6Var.k(4.0f);
        um6Var.x.setStrokeWidth(cm.M(1.0f));
        imageReceiver.p0(cm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        m7c.X(textView, i6, e79Var);
        textView.setTextSize(1, 16.0f);
        boolean z = on6.a0;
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
        addView(textView, zdf.t(-1, -2, 55, i2, 10, i3, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(on6.a0 ? 5 : 3);
        m7c.X(textView2, j6c.t6, e79Var);
        textView2.setText(on6.M0(2131752664, null));
        textView2.setTextSize(1, 13.0f);
        boolean z2 = on6.a0;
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
        addView(textView2, zdf.t(-1, -2, 55, i4, 0, i5, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.b0(qy5.p(vid.b(tL_businessLocation.geo_point, cm.M(44.0f), cm.M(44.0f), 15, Math.min(2, (int) Math.ceil(cm.p)))), "44_44", this.b, 0L, null, null, 0);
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
        if (on6.a0) {
            width = cm.M(16.0f);
        } else {
            width = getWidth() - cm.M(60.0f);
        }
        float f2 = width;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.h0(f2, cm.M(8.0f), cm.M(44.0f), cm.M(44.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint T0 = j6c.T0(this.a);
            if (T0 == null) {
                T0 = j6c.h0;
            }
            Paint paint = T0;
            float f3 = 21.33f;
            if (on6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = cm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width2 = getWidth();
            if (!on6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width2 - cm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        um6 um6Var = this.b;
        if (um6Var != null) {
            try {
                int u0 = j6c.u0(j6c.A6, this.a);
                um6Var.h(j6c.p1(0.05f, u0), j6c.p1(0.15f, u0), j6c.p1(0.1f, u0), j6c.p1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                pj4.g(e, true);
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
