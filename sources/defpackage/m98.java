package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class m98 extends FrameLayout {
    public final Paint a;
    public float b;
    public jxa c;
    public final p d;

    public m98(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        jxa jxaVar = this.c;
        if (jxaVar != null) {
            jxaVar.d();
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
            jxa jxaVar2 = new jxa(new ao4(f3 * 100.0f));
            kxa kxaVar = new kxa(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            kxaVar.b(f2);
            kxaVar.a(1.0f);
            jxaVar2.m = kxaVar;
            this.c = jxaVar2;
            jxaVar2.b(new l20(this, (byte) 10));
            this.c.a(new lx0(this, (byte) 7));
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
        int i = svb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(svb.Ti);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (fg6.a0) {
            M = getWidth() - ul.M(28.0f);
        } else {
            M = ul.M(28.0f);
        }
        canvas.drawCircle(M, -ul.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
