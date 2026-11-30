package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class r0c extends View {
    public final s0c a;
    public gfc b;
    public final kqb c;
    public int d;

    public r0c(int i, kqb kqbVar, Context context) {
        super(context);
        this.c = kqbVar;
        s0c s0cVar = new s0c(i, this, kqbVar, false);
        this.a = s0cVar;
        s0cVar.s = new ibb(this, (byte) 29);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        kqb kqbVar = this.c;
        if (kqbVar != null) {
            kqbVar.b(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            pqb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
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

    public void set(y57 y57Var) {
        s0c s0cVar = this.a;
        s0cVar.e(y57Var);
        if (isAttachedToWindow()) {
            s0cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(gfc gfcVar) {
        this.b = gfcVar;
    }
}
