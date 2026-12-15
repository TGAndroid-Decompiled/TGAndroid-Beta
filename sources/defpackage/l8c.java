package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class l8c extends View {
    public final m8c a;
    public zmc b;
    public final yha c;
    public int d;

    public l8c(int i, ayb aybVar, Context context) {
        super(context);
        yha yhaVar = new yha(aybVar);
        this.c = yhaVar;
        m8c m8cVar = new m8c(i, this, aybVar, yhaVar, false);
        this.a = m8cVar;
        m8cVar.t = new fub(this, (byte) 15);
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

    public void set(bb7 bb7Var) {
        m8c m8cVar = this.a;
        m8cVar.e(bb7Var);
        if (isAttachedToWindow()) {
            m8cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(zmc zmcVar) {
        this.b = zmcVar;
    }
}
