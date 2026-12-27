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
public final class bc9 extends LinearLayout implements hrd {
    public final krd a;
    public final wn6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public bc9(Context context, krd krdVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = krdVar;
        setOrientation(1);
        wn6 wn6Var = new wn6();
        this.b = wn6Var;
        int i6 = ord.A6;
        int u0 = ord.u0(i6, krdVar);
        wn6Var.h(ord.q1(0.05f, u0), ord.q1(0.15f, u0), ord.q1(0.1f, u0), ord.q1(0.3f, u0));
        wn6Var.k(4.0f);
        wn6Var.x.setStrokeWidth(an.M(1.0f));
        imageReceiver.p0(an.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        qsd.X(textView, i6, krdVar);
        textView.setTextSize(1, 16.0f);
        boolean z = qo6.a0;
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
        addView(textView, tzg.t(-1, -2, 55, i2, 10, i3, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(qo6.a0 ? 5 : 3);
        g19.y(textView2, ord.t6, krdVar, null, 2131752632);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = qo6.a0;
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
        addView(textView2, tzg.t(-1, -2, 55, i4, 0, i5, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.b0(oz5.p(r4f.b(tL_businessLocation.geo_point, an.M(44.0f), an.M(44.0f), 15, Math.min(2, (int) Math.ceil(an.p)))), "44_44", this.b, 0L, null, null, 0);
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
        if (qo6.a0) {
            width = an.M(16.0f);
        } else {
            width = getWidth() - an.M(60.0f);
        }
        float f2 = width;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.h0(f2, an.M(8.0f), an.M(44.0f), an.M(44.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = ord.V0(this.a);
            if (V0 == null) {
                V0 = ord.h0;
            }
            Paint paint = V0;
            float f3 = 21.33f;
            if (qo6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = an.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width2 = getWidth();
            if (!qo6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width2 - an.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        wn6 wn6Var = this.b;
        if (wn6Var != null) {
            try {
                int u0 = ord.u0(ord.A6, this.a);
                wn6Var.h(ord.q1(0.05f, u0), ord.q1(0.15f, u0), ord.q1(0.1f, u0), ord.q1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                mk4.g(e, true);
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
