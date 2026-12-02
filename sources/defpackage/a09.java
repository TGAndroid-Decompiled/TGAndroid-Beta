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
public final class a09 extends LinearLayout implements ptb {
    public final stb a;
    public final ve6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public a09(Context context, stb stbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = stbVar;
        setOrientation(1);
        ve6 ve6Var = new ve6();
        this.b = ve6Var;
        int i6 = xtb.G6;
        int v0 = xtb.v0(i6, stbVar);
        ve6Var.g(xtb.p1(0.05f, v0), xtb.p1(0.15f, v0), xtb.p1(0.1f, v0), xtb.p1(0.3f, v0));
        ve6Var.j(4.0f);
        ve6Var.x.setStrokeWidth(ol.M(1.0f));
        imageReceiver.q0(ol.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        vub.X(textView, i6, stbVar);
        textView.setTextSize(1, 16.0f);
        boolean z = pf6.a0;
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
        addView(textView, tye.t(-1, -2, 55, i2, 10, i3, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(pf6.a0 ? 5 : 3);
        op8.x(textView2, xtb.z6, stbVar, null, 2131752662);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = pf6.a0;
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
        addView(textView2, tye.t(-1, -2, 55, i4, 0, i5, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(dr5.p(b4d.b(tL_businessLocation.geo_point, ol.M(44.0f), ol.M(44.0f), 15, Math.min(2, (int) Math.ceil(ol.p)))), "44_44", this.b, 0L, null, null, 0);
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
        if (pf6.a0) {
            width = ol.M(16.0f);
        } else {
            width = getWidth() - ol.M(60.0f);
        }
        float f2 = width;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(f2, ol.M(8.0f), ol.M(44.0f), ol.M(44.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = xtb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = xtb.j0;
            }
            Paint paint = U0;
            float f3 = 21.33f;
            if (pf6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = ol.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width2 = getWidth();
            if (!pf6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width2 - ol.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        ve6 ve6Var = this.b;
        if (ve6Var != null) {
            try {
                int v0 = xtb.v0(xtb.G6, this.a);
                ve6Var.g(xtb.p1(0.05f, v0), xtb.p1(0.15f, v0), xtb.p1(0.1f, v0), xtb.p1(0.3f, v0));
                invalidate();
            } catch (Exception e) {
                ve4.g(e, true);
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
