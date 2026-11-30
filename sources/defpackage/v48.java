package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class v48 extends FrameLayout {
    public final Paint a;
    public float b;
    public hsa c;
    public final p d;

    public v48(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        hsa hsaVar = this.c;
        if (hsaVar != null) {
            hsaVar.d();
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
            hsa hsaVar2 = new hsa(new tl4(f3 * 100.0f));
            isa isaVar = new isa(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            isaVar.b(f2);
            isaVar.a(1.0f);
            hsaVar2.m = isaVar;
            this.c = hsaVar2;
            hsaVar2.b(new h10(this, (byte) 11));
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
        int i = pqb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(pqb.Vi);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (sc6.a0) {
            M = getWidth() - gl.M(28.0f);
        } else {
            M = gl.M(28.0f);
        }
        canvas.drawCircle(M, -gl.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
