package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class a4c extends View {
    public final b4c a;
    public qic b;
    public final stb c;
    public int d;

    public a4c(int i, stb stbVar, Context context) {
        super(context);
        this.c = stbVar;
        b4c b4cVar = new b4c(i, this, stbVar, false);
        this.a = b4cVar;
        b4cVar.s = new byb(this, (byte) 3);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        stb stbVar = this.c;
        if (stbVar != null) {
            stbVar.c(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            wtb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(33.0f), 1073741824));
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.d(motionEvent, false) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void set(u87 u87Var) {
        b4c b4cVar = this.a;
        b4cVar.e(u87Var);
        if (isAttachedToWindow()) {
            b4cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(qic qicVar) {
        this.b = qicVar;
    }
}
