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
public final class g39 extends LinearLayout implements tie {
    public final wie a;
    public final qh6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public g39(Context context, wie wieVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = wieVar;
        setOrientation(1);
        qh6 qh6Var = new qh6();
        this.b = qh6Var;
        int i6 = aje.A6;
        int u0 = aje.u0(i6, wieVar);
        qh6Var.h(aje.q1(0.05f, u0), aje.q1(0.15f, u0), aje.q1(0.1f, u0), aje.q1(0.3f, u0));
        qh6Var.k(4.0f);
        qh6Var.x.setStrokeWidth(nm.M(1.0f));
        imageReceiver.o0(nm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        cke.X(textView, i6, wieVar);
        textView.setTextSize(1, 16.0f);
        boolean z = ki6.a0;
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
        addView(textView, nqh.t(-1, -2, 55, i2, 10, i3, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(ki6.a0 ? 5 : 3);
        vs8.y(textView2, aje.t6, wieVar, null, 2131752632);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = ki6.a0;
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
        addView(textView2, nqh.t(-1, -2, 55, i4, 0, i5, 8));
        setWillNotDraw(false);
    }

    public final void a(zrb zrbVar, boolean z) {
        if (zrbVar != null) {
            this.d.setText(zrbVar.address);
            t0c t0cVar = zrbVar.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (t0cVar != null) {
                imageReceiver.a0(yt5.p(zuf.b(zrbVar.geo_point, nm.M(44.0f), nm.M(44.0f), 15, Math.min(2, (int) Math.ceil(nm.p)))), "44_44", this.b, 0L, null, null, 0);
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
        if (ki6.a0) {
            width = nm.M(16.0f);
        } else {
            width = getWidth() - nm.M(60.0f);
        }
        float f2 = width;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g0(f2, nm.M(8.0f), nm.M(44.0f), nm.M(44.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = aje.V0(this.a);
            if (V0 == null) {
                V0 = aje.h0;
            }
            Paint paint = V0;
            float f3 = 21.33f;
            if (ki6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = nm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width2 = getWidth();
            if (!ki6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width2 - nm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        qh6 qh6Var = this.b;
        if (qh6Var != null) {
            try {
                int u0 = aje.u0(aje.A6, this.a);
                qh6Var.h(aje.q1(0.05f, u0), aje.q1(0.15f, u0), aje.q1(0.1f, u0), aje.q1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                tg4.g(e, true);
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
