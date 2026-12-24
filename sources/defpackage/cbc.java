package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class cbc extends View {
    public final dbc a;
    public cqc b;
    public final wja c;
    public View d;

    public cbc(int i, k0c k0cVar, Context context) {
        super(context);
        wja wjaVar = new wja(k0cVar);
        this.c = wjaVar;
        dbc dbcVar = new dbc(i, this, k0cVar, wjaVar, false);
        this.a = dbcVar;
        dbcVar.t = new eyb(this, (byte) 13);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        p0c.G1(this, this.d, this.c);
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

    public void set(fc7 fc7Var) {
        dbc dbcVar = this.a;
        dbcVar.e(fc7Var);
        if (isAttachedToWindow()) {
            dbcVar.a();
        }
    }

    public void setOnTopicClickListener(cqc cqcVar) {
        this.b = cqcVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
