package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.m;
public final class kb8 extends FrameLayout {
    public final Paint a;
    public float b;
    public xxa c;
    public final m d;

    public kb8(m mVar, Context context) {
        super(context);
        this.d = mVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        xxa xxaVar = this.c;
        if (xxaVar != null) {
            xxaVar.d();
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
            xxa xxaVar2 = new xxa(new op4(f3 * 100.0f));
            yxa yxaVar = new yxa(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            yxaVar.b(f2);
            yxaVar.a(1.0f);
            xxaVar2.m = yxaVar;
            this.c = xxaVar2;
            xxaVar2.b(new j30(this, (byte) 10));
            this.c.a(new yx0(this, (byte) 7));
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
        int i = aje.I6;
        m mVar = this.d;
        canvas.drawColor(mVar.getThemedColor(i));
        int themedColor = mVar.getThemedColor(aje.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (ki6.a0) {
            M = getWidth() - nm.M(28.0f);
        } else {
            M = nm.M(28.0f);
        }
        canvas.drawCircle(M, -nm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
