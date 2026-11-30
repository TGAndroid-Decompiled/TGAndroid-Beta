package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class d68 extends FrameLayout {
    public final Paint a;
    public float b;
    public pta c;
    public final p d;

    public d68(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        pta ptaVar = this.c;
        if (ptaVar != null) {
            ptaVar.d();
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
            pta ptaVar2 = new pta(new yl4(f3 * 100.0f));
            qta qtaVar = new qta(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            qtaVar.b(f2);
            qtaVar.a(1.0f);
            ptaVar2.m = qtaVar;
            this.c = ptaVar2;
            ptaVar2.b(new h10(this, (byte) 11));
            this.c.a(new iw0(this, (byte) 6));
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
        int i = xrb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(xrb.Vi);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (xd6.a0) {
            M = getWidth() - hl.M(28.0f);
        } else {
            M = hl.M(28.0f);
        }
        canvas.drawCircle(M, -hl.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
