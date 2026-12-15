package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class c8c extends View {
    public final d8c a;
    public qmc b;
    public final uha c;
    public int d;

    public c8c(int i, rxb rxbVar, Context context) {
        super(context);
        uha uhaVar = new uha(rxbVar);
        this.c = uhaVar;
        d8c d8cVar = new d8c(i, this, rxbVar, uhaVar, false);
        this.a = d8cVar;
        d8cVar.t = new vtb(this, (byte) 15);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.c.c(getMeasuredWidth(), this.d, 0.0f, 0.0f);
        this.a.c(canvas, getWidth(), 0.0f, 0.0f, 0.75f, 1.0f, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(33.0f), 1073741824));
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.d(motionEvent, false) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void set(xa7 xa7Var) {
        d8c d8cVar = this.a;
        d8cVar.e(xa7Var);
        if (isAttachedToWindow()) {
            d8cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(qmc qmcVar) {
        this.b = qmcVar;
    }
}
