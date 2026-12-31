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
public final class sz8 extends LinearLayout implements tue {
    public final wue a;
    public final ge6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public sz8(Context context, wue wueVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = wueVar;
        setOrientation(1);
        ge6 ge6Var = new ge6();
        this.b = ge6Var;
        int i6 = ave.A6;
        int u0 = ave.u0(i6, wueVar);
        ge6Var.g(ave.q1(0.05f, u0), ave.q1(0.15f, u0), ave.q1(0.1f, u0), ave.q1(0.3f, u0));
        ge6Var.j(4.0f);
        ge6Var.x.setStrokeWidth(pm.M(1.0f));
        imageReceiver.o0(pm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        bwe.X(textView, i6, wueVar);
        textView.setTextSize(1, 16.0f);
        boolean z = rf6.a0;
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
        addView(textView, g2i.t(-1, -2, 55, i2, 10, i3, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(rf6.a0 ? 5 : 3);
        qp8.y(textView2, ave.t6, wueVar, null, 2131752632);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = rf6.a0;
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
        addView(textView2, g2i.t(-1, -2, 55, i4, 0, i5, 8));
        setWillNotDraw(false);
    }

    public final void a(onb onbVar, boolean z) {
        if (onbVar != null) {
            this.d.setText(onbVar.address);
            lyb lybVar = onbVar.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (lybVar != null) {
                imageReceiver.a0(tq5.p(o6g.b(onbVar.geo_point, pm.M(44.0f), pm.M(44.0f), 15, Math.min(2, (int) Math.ceil(pm.p)))), "44_44", this.b, 0L, null, null, 0);
            } else {
                imageReceiver.e0(null);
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
        if (rf6.a0) {
            width = pm.M(16.0f);
        } else {
            width = getWidth() - pm.M(60.0f);
        }
        float f2 = width;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g0(f2, pm.M(8.0f), pm.M(44.0f), pm.M(44.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = ave.V0(this.a);
            if (V0 == null) {
                V0 = ave.h0;
            }
            Paint paint = V0;
            float f3 = 21.33f;
            if (rf6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = pm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width2 = getWidth();
            if (!rf6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width2 - pm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        ge6 ge6Var = this.b;
        if (ge6Var != null) {
            try {
                int u0 = ave.u0(ave.A6, this.a);
                ge6Var.g(ave.q1(0.05f, u0), ave.q1(0.15f, u0), ave.q1(0.1f, u0), ave.q1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                qe4.g(e, true);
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
