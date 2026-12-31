package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.m;
public final class p88 extends FrameLayout {
    public final Paint a;
    public float b;
    public ata c;
    public final m d;

    public p88(m mVar, Context context) {
        super(context);
        this.d = mVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        ata ataVar = this.c;
        if (ataVar != null) {
            ataVar.d();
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
            ata ataVar2 = new ata(new dn4(f3 * 100.0f));
            bta btaVar = new bta(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            btaVar.b(f2);
            btaVar.a(1.0f);
            ataVar2.m = btaVar;
            this.c = ataVar2;
            ataVar2.b(new e30(this, (byte) 10));
            this.c.a(new nx0(this, (byte) 7));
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
        int i = ave.I6;
        m mVar = this.d;
        canvas.drawColor(mVar.getThemedColor(i));
        int themedColor = mVar.getThemedColor(ave.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (rf6.a0) {
            M = getWidth() - pm.M(28.0f);
        } else {
            M = pm.M(28.0f);
        }
        canvas.drawCircle(M, -pm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
