package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class nc2 extends View implements qrb {
    public final dec a;
    public final trb b;
    public int c;
    public int d;
    public zb2 e;
    public float f;
    public int h;

    public nc2(Context context, trb trbVar) {
        super(context);
        this.b = trbVar;
        dec decVar = new dec();
        this.a = decVar;
        decVar.setCallback(this);
        decVar.n = xd6.M0(2131743474, null);
        decVar.o = xd6.M0(2131743475, null);
        decVar.p = xd6.M0(2131743473, null);
        decVar.j = new io1(this, (byte) 27);
    }

    public final void a(Canvas canvas) {
        Paint paint;
        boolean b1;
        trb trbVar = this.b;
        if (trbVar != null) {
            trbVar.b(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            xrb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = hl.M(18.0f);
        float M2 = hl.M(6.0f);
        float M3 = hl.M(18.0f) + this.c;
        float M4 = hl.M(6.0f) + this.d;
        float M5 = hl.M(18.0f);
        float M6 = hl.M(18.0f);
        if (trbVar != null) {
            paint = trbVar.d("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = xrb.T0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, paint);
        if (trbVar != null) {
            b1 = trbVar.g();
        } else {
            b1 = xrb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(hl.M(18.0f), hl.M(6.0f), hl.M(18.0f) + this.c, hl.M(6.0f) + this.d, hl.M(18.0f), hl.M(18.0f), xrb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        dec decVar = this.a;
        decVar.setBounds(hl.M(18.0f), hl.M(6.0f), hl.M(18.0f) + this.c, hl.M(6.0f) + this.d);
        decVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - hl.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, hl.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(zb2 zb2Var) {
        this.e = zb2Var;
    }

    @Override
    public final void updateColors() {
        this.a.b();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.a) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
