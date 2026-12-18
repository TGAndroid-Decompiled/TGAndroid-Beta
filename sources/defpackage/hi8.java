package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class hi8 extends FrameLayout {
    public final Paint a;
    public float b;
    public j7b c;
    public final p d;

    public hi8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        j7b j7bVar = this.c;
        if (j7bVar != null) {
            j7bVar.d();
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
            j7b j7bVar2 = new j7b(new ns4(f3 * 100.0f));
            k7b k7bVar = new k7b(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            k7bVar.b(f2);
            k7bVar.a(1.0f);
            j7bVar2.m = k7bVar;
            this.c = j7bVar2;
            j7bVar2.b(new z20(this, (byte) 10));
            this.c.a(new ey0(this, (byte) 7));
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
        int i = j6c.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(j6c.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (on6.a0) {
            M = getWidth() - cm.M(28.0f);
        } else {
            M = cm.M(28.0f);
        }
        canvas.drawCircle(M, -cm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
