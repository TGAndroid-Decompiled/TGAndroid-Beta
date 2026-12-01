package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class c3c extends View {
    public final d3c a;
    public phc b;
    public final vsb c;
    public int d;

    public c3c(int i, vsb vsbVar, Context context) {
        super(context);
        this.c = vsbVar;
        d3c d3cVar = new d3c(i, this, vsbVar, false);
        this.a = d3cVar;
        d3cVar.s = new cxb(this, (byte) 4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        vsb vsbVar = this.c;
        if (vsbVar != null) {
            vsbVar.c(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            zsb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
        }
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(33.0f), 1073741824));
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.d(motionEvent, false) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void set(z77 z77Var) {
        d3c d3cVar = this.a;
        d3cVar.e(z77Var);
        if (isAttachedToWindow()) {
            d3cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(phc phcVar) {
        this.b = phcVar;
    }
}
