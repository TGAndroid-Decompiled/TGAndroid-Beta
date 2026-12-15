package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class n8c extends View {
    public final o8c a;
    public cnc b;
    public final aia c;
    public int d;

    public n8c(int i, cyb cybVar, Context context) {
        super(context);
        aia aiaVar = new aia(cybVar);
        this.c = aiaVar;
        o8c o8cVar = new o8c(i, this, cybVar, aiaVar, false);
        this.a = o8cVar;
        o8cVar.t = new wrb(this, (byte) 16);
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

    public void set(db7 db7Var) {
        o8c o8cVar = this.a;
        o8cVar.e(db7Var);
        if (isAttachedToWindow()) {
            o8cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(cnc cncVar) {
        this.b = cncVar;
    }
}
