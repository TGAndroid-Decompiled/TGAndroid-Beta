package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class pj8 extends FrameLayout {
    public final Paint a;
    public float b;
    public z8b c;
    public final p d;

    public pj8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        z8b z8bVar = this.c;
        if (z8bVar != null) {
            z8bVar.d();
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
            z8b z8bVar2 = new z8b(new mt4(f3 * 100.0f));
            a9b a9bVar = new a9b(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            a9bVar.b(f2);
            a9bVar.a(1.0f);
            z8bVar2.m = a9bVar;
            this.c = z8bVar2;
            z8bVar2.b(new y30(this, (byte) 10));
            this.c.a(new yy0(this, (byte) 7));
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
        int i = ord.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(ord.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (qo6.a0) {
            M = getWidth() - an.M(28.0f);
        } else {
            M = an.M(28.0f);
        }
        canvas.drawCircle(M, -an.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
