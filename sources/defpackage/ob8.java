package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class ob8 extends FrameLayout {
    public final Paint a;
    public float b;
    public nza c;
    public final p d;

    public ob8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        nza nzaVar = this.c;
        if (nzaVar != null) {
            nzaVar.d();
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
            nza nzaVar2 = new nza(new vo4(f3 * 100.0f));
            oza ozaVar = new oza(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            ozaVar.b(f2);
            ozaVar.a(1.0f);
            nzaVar2.m = ozaVar;
            this.c = nzaVar2;
            nzaVar2.b(new p20(this, (byte) 10));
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
        int i = eyb.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(eyb.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (ii6.a0) {
            M = getWidth() - bm.M(28.0f);
        } else {
            M = bm.M(28.0f);
        }
        canvas.drawCircle(M, -bm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
