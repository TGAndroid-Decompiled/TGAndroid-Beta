package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class uj8 extends FrameLayout {
    public final Paint a;
    public float b;
    public g9b c;
    public final p d;

    public uj8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        g9b g9bVar = this.c;
        if (g9bVar != null) {
            g9bVar.d();
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2) {
            float f3 = this.b;
            if (f3 == f) {
                return;
            }
            g9b g9bVar2 = new g9b(new tt4(f3 * 100.0f));
            h9b h9bVar = new h9b(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            h9bVar.b(f2);
            h9bVar.a(1.0f);
            g9bVar2.m = h9bVar;
            this.c = g9bVar2;
            g9bVar2.b(new a40(this, (byte) 10));
            this.c.a(new dz0(this, (byte) 7));
            this.c.h();
            return;
        }
        this.b = f;
        TextView textView = this.d.Y;
        if (textView != null) {
            textView.setAlpha((f * 0.2f) + 0.8f);
        }
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        super.onDraw(canvas);
        int i = l8c.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(l8c.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (xo6.a0) {
            M = getWidth() - cn.M(28.0f);
        } else {
            M = cn.M(28.0f);
        }
        canvas.drawCircle(M, -cn.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
