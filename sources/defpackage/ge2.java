package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class ge2 extends View implements oxb {
    public final ekc a;
    public final uha b;
    public int c;
    public int d;
    public sd2 e;
    public float f;
    public int h;

    public ge2(Context context, rxb rxbVar) {
        super(context);
        this.b = new uha(rxbVar);
        ekc ekcVar = new ekc();
        this.a = ekcVar;
        ekcVar.setCallback(this);
        ekcVar.n = fi6.M0(2131743385, null);
        ekcVar.o = fi6.M0(2131743386, null);
        ekcVar.p = fi6.M0(2131743384, null);
        ekcVar.j = new hp1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        float f = this.f;
        uha uhaVar = this.b;
        uhaVar.c(getMeasuredWidth(), this.h, 0.0f, f);
        RectF rectF = bm.P;
        rectF.set(bm.M(18.0f), bm.M(6.0f), bm.M(18.0f) + this.c, bm.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), uhaVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ekc ekcVar = this.a;
        ekcVar.setBounds(bm.M(18.0f), bm.M(6.0f), bm.M(18.0f) + this.c, bm.M(6.0f) + this.d);
        ekcVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - bm.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, bm.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(sd2 sd2Var) {
        this.e = sd2Var;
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
