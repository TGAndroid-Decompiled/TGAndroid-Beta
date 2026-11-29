package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class f58 extends FrameLayout {
    public final Paint a;
    public float b;
    public qsa c;
    public final p d;

    public f58(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        qsa qsaVar = this.c;
        if (qsaVar != null) {
            qsaVar.d();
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
            qsa qsaVar2 = new qsa(new bm4(f3 * 100.0f));
            rsa rsaVar = new rsa(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            rsaVar.b(f2);
            rsaVar.a(1.0f);
            qsaVar2.m = rsaVar;
            this.c = qsaVar2;
            qsaVar2.b(new h20(this, (byte) 11));
            this.c.a(new hx0(this, (byte) 6));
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
        int L;
        super.onDraw(canvas);
        int i = brb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(brb.Vi);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (nd6.a0) {
            L = getWidth() - hm.L(28.0f);
        } else {
            L = hm.L(28.0f);
        }
        canvas.drawCircle(L, -hm.L(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
