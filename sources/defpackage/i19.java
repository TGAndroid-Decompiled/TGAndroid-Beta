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
public final class i19 extends LinearLayout implements evb {
    public final hvb a;
    public final gf6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public i19(Context context, hvb hvbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = hvbVar;
        setOrientation(1);
        gf6 gf6Var = new gf6();
        this.b = gf6Var;
        int i6 = lvb.G6;
        int v0 = lvb.v0(i6, hvbVar);
        gf6Var.g(lvb.p1(0.05f, v0), lvb.p1(0.15f, v0), lvb.p1(0.1f, v0), lvb.p1(0.3f, v0));
        gf6Var.j(4.0f);
        gf6Var.x.setStrokeWidth(pl.M(1.0f));
        imageReceiver.q0(pl.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        jwb.X(textView, i6, hvbVar);
        textView.setTextSize(1, 16.0f);
        boolean z = ag6.a0;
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
        addView(textView, j0f.t(-1, -2, 55, i2, 10, i3, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(ag6.a0 ? 5 : 3);
        xq8.x(textView2, lvb.z6, hvbVar, null, 2131752662);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = ag6.a0;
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
        addView(textView2, j0f.t(-1, -2, 55, i4, 0, i5, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(lr5.p(q5d.b(tL_businessLocation.geo_point, pl.M(44.0f), pl.M(44.0f), 15, Math.min(2, (int) Math.ceil(pl.p)))), "44_44", this.b, 0L, null, null, 0);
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
        if (ag6.a0) {
            width = pl.M(16.0f);
        } else {
            width = getWidth() - pl.M(60.0f);
        }
        float f2 = width;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(f2, pl.M(8.0f), pl.M(44.0f), pl.M(44.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = lvb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = lvb.j0;
            }
            Paint paint = U0;
            float f3 = 21.33f;
            if (ag6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = pl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width2 = getWidth();
            if (!ag6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width2 - pl.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        gf6 gf6Var = this.b;
        if (gf6Var != null) {
            try {
                int v0 = lvb.v0(lvb.G6, this.a);
                gf6Var.g(lvb.p1(0.05f, v0), lvb.p1(0.15f, v0), lvb.p1(0.1f, v0), lvb.p1(0.3f, v0));
                invalidate();
            } catch (Exception e) {
                ef4.g(e, true);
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
