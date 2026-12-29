package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.m;
public final class ed8 extends FrameLayout {
    public final Paint a;
    public float b;
    public sza c;
    public final m d;

    public ed8(m mVar, Context context) {
        super(context);
        this.d = mVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        sza szaVar = this.c;
        if (szaVar != null) {
            szaVar.d();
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
            sza szaVar2 = new sza(new pp4(f3 * 100.0f));
            tza tzaVar = new tza(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            tzaVar.b(f2);
            tzaVar.a(1.0f);
            szaVar2.m = tzaVar;
            this.c = szaVar2;
            szaVar2.b(new j30(this, (byte) 10));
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
        int i = yle.I6;
        m mVar = this.d;
        canvas.drawColor(mVar.getThemedColor(i));
        int themedColor = mVar.getThemedColor(yle.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (fj6.a0) {
            M = getWidth() - nm.M(28.0f);
        } else {
            M = nm.M(28.0f);
        }
        canvas.drawCircle(M, -nm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
