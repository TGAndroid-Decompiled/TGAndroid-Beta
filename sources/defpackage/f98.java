package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class f98 extends FrameLayout {
    public final Paint a;
    public float b;
    public axa c;
    public final p d;

    public f98(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        axa axaVar = this.c;
        if (axaVar != null) {
            axaVar.d();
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
            axa axaVar2 = new axa(new zn4(f3 * 100.0f));
            bxa bxaVar = new bxa(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            bxaVar.b(f2);
            bxaVar.a(1.0f);
            axaVar2.m = bxaVar;
            this.c = axaVar2;
            axaVar2.b(new g20(this, (byte) 10));
            this.c.a(new gx0(this, (byte) 7));
            this.c.h();
            return;
        }
        this.b = f;
        TextView textView = this.d.V;
        if (textView != null) {
            textView.setAlpha((f * 0.2f) + 0.8f);
        }
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        super.onDraw(canvas);
        int i = lvb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(lvb.Vi);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (ag6.a0) {
            M = getWidth() - pl.M(28.0f);
        } else {
            M = pl.M(28.0f);
        }
        canvas.drawCircle(M, -pl.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
