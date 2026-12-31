package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class c5f extends View {
    public final d5f a;
    public yjf b;
    public final qca c;
    public View d;

    public c5f(int i, wue wueVar, Context context) {
        super(context);
        qca qcaVar = new qca(wueVar);
        this.c = qcaVar;
        d5f d5fVar = new d5f(i, this, wueVar, qcaVar, false);
        this.a = d5fVar;
        d5fVar.t = new ocb(this, (byte) 26);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ave.H1(this, this.d, this.c);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(33.0f), 1073741824));
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.d(motionEvent, false) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void set(z77 z77Var) {
        d5f d5fVar = this.a;
        d5fVar.e(z77Var);
        if (isAttachedToWindow()) {
            d5fVar.a();
        }
    }

    public void setOnTopicClickListener(yjf yjfVar) {
        this.b = yjfVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
