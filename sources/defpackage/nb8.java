package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class nb8 extends FrameLayout {
    public final Paint a;
    public float b;
    public mza c;
    public final p d;

    public nb8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        mza mzaVar = this.c;
        if (mzaVar != null) {
            mzaVar.d();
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
            mza mzaVar2 = new mza(new uo4(f3 * 100.0f));
            nza nzaVar = new nza(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            nzaVar.b(f2);
            nzaVar.a(1.0f);
            mzaVar2.m = nzaVar;
            this.c = mzaVar2;
            mzaVar2.b(new p20(this, (byte) 10));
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
        int i = cyb.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(cyb.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (hi6.a0) {
            M = getWidth() - bm.M(28.0f);
        } else {
            M = bm.M(28.0f);
        }
        canvas.drawCircle(M, -bm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
