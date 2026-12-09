package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class p6c extends View {
    public final q6c a;
    public glc b;
    public final iwb c;
    public int d;

    public p6c(int i, iwb iwbVar, Context context) {
        super(context);
        this.c = iwbVar;
        q6c q6cVar = new q6c(i, this, iwbVar, false);
        this.a = q6cVar;
        q6cVar.s = new psb(this, (byte) 14);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        iwb iwbVar = this.c;
        if (iwbVar != null) {
            iwbVar.c(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            nwb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(33.0f), 1073741824));
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.d(motionEvent, false) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void set(pa7 pa7Var) {
        q6c q6cVar = this.a;
        q6cVar.e(pa7Var);
        if (isAttachedToWindow()) {
            q6cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(glc glcVar) {
        this.b = glcVar;
    }
}
