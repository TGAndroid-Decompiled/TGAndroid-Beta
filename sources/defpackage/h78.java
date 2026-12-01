package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class h78 extends FrameLayout {
    public final Paint a;
    public float b;
    public uua c;
    public final p d;

    public h78(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        uua uuaVar = this.c;
        if (uuaVar != null) {
            uuaVar.d();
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
            uua uuaVar2 = new uua(new vm4(f3 * 100.0f));
            vua vuaVar = new vua(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            vuaVar.b(f2);
            vuaVar.a(1.0f);
            uuaVar2.m = vuaVar;
            this.c = uuaVar2;
            uuaVar2.b(new s10(this, (byte) 10));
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
        int i = etb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(etb.Vi);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (ue6.a0) {
            M = getWidth() - gl.M(28.0f);
        } else {
            M = gl.M(28.0f);
        }
        canvas.drawCircle(M, -gl.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
