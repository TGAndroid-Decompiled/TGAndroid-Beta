package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class kb8 extends FrameLayout {
    public final Paint a;
    public float b;
    public jza c;
    public final p d;

    public kb8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        jza jzaVar = this.c;
        if (jzaVar != null) {
            jzaVar.d();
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
            jza jzaVar2 = new jza(new so4(f3 * 100.0f));
            kza kzaVar = new kza(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            kzaVar.b(f2);
            kzaVar.a(1.0f);
            jzaVar2.m = kzaVar;
            this.c = jzaVar2;
            jzaVar2.b(new p20(this, (byte) 10));
            this.c.a(new qx0(this, (byte) 7));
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
        int i = vxb.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(vxb.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (fi6.a0) {
            M = getWidth() - bm.M(28.0f);
        } else {
            M = bm.M(28.0f);
        }
        canvas.drawCircle(M, -bm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
