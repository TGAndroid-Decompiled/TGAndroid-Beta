package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class g78 extends FrameLayout {
    public final Paint a;
    public float b;
    public tua c;
    public final p d;

    public g78(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        tua tuaVar = this.c;
        if (tuaVar != null) {
            tuaVar.d();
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
            tua tuaVar2 = new tua(new wm4(f3 * 100.0f));
            uua uuaVar = new uua(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            uuaVar.b(f2);
            uuaVar.a(1.0f);
            tuaVar2.m = uuaVar;
            this.c = tuaVar2;
            tuaVar2.b(new s10(this, (byte) 10));
            this.c.a(new tw0(this, (byte) 7));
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
        int i = ctb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(ctb.Vi);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (ve6.a0) {
            M = getWidth() - gl.M(28.0f);
        } else {
            M = gl.M(28.0f);
        }
        canvas.drawCircle(M, -gl.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
