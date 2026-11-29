package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class c1c extends View {
    public final d1c a;
    public rfc b;
    public final wqb c;
    public int d;

    public c1c(int i, wqb wqbVar, Context context) {
        super(context);
        this.c = wqbVar;
        d1c d1cVar = new d1c(i, this, wqbVar, false);
        this.a = d1cVar;
        d1cVar.s = new l0c(this, (byte) 1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        wqb wqbVar = this.c;
        if (wqbVar != null) {
            wqbVar.b(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            brb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(33.0f), 1073741824));
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.d(motionEvent, false) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void set(s67 s67Var) {
        d1c d1cVar = this.a;
        d1cVar.e(s67Var);
        if (isAttachedToWindow()) {
            d1cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(rfc rfcVar) {
        this.b = rfcVar;
    }
}
