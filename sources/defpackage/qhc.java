package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class qhc extends View {
    public final rhc a;
    public cxc b;
    public final oqa c;
    public View d;

    public qhc(int i, z6c z6cVar, Context context) {
        super(context);
        oqa oqaVar = new oqa(z6cVar);
        this.c = oqaVar;
        rhc rhcVar = new rhc(i, this, z6cVar, oqaVar, false);
        this.a = rhcVar;
        rhcVar.t = new tsb(this, (byte) 26);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        d7c.H1(this, this.d, this.c);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(33.0f), 1073741824));
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.d(motionEvent, false) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void set(qh7 qh7Var) {
        rhc rhcVar = this.a;
        rhcVar.e(qh7Var);
        if (isAttachedToWindow()) {
            rhcVar.a();
        }
    }

    public void setOnTopicClickListener(cxc cxcVar) {
        this.b = cxcVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
