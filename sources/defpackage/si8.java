package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class si8 extends FrameLayout {
    public final Paint a;
    public float b;
    public h8b c;
    public final p d;

    public si8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        h8b h8bVar = this.c;
        if (h8bVar != null) {
            h8bVar.d();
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
            h8b h8bVar2 = new h8b(new rt4(f3 * 100.0f));
            i8b i8bVar = new i8b(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            i8bVar.b(f2);
            i8bVar.a(1.0f);
            h8bVar2.m = i8bVar;
            this.c = h8bVar2;
            h8bVar2.b(new a40(this, (byte) 10));
            this.c.a(new cz0(this, (byte) 7));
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
        int i = d7c.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(d7c.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (uo6.a0) {
            M = getWidth() - cn.M(28.0f);
        } else {
            M = cn.M(28.0f);
        }
        canvas.drawCircle(M, -cn.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
