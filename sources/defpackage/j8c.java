package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class j8c extends View {
    public final k8c a;
    public xmc b;
    public final xha c;
    public int d;

    public j8c(int i, yxb yxbVar, Context context) {
        super(context);
        xha xhaVar = new xha(yxbVar);
        this.c = xhaVar;
        k8c k8cVar = new k8c(i, this, yxbVar, xhaVar, false);
        this.a = k8cVar;
        k8cVar.t = new cub(this, (byte) 15);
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

    public void set(ab7 ab7Var) {
        k8c k8cVar = this.a;
        k8cVar.e(ab7Var);
        if (isAttachedToWindow()) {
            k8cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(xmc xmcVar) {
        this.b = xmcVar;
    }
}
