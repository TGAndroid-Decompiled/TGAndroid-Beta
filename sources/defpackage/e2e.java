package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class e2e extends View {
    public final f2e a;
    public qhe b;
    public final gra c;
    public View d;

    public e2e(int i, krd krdVar, Context context) {
        super(context);
        gra graVar = new gra(krdVar);
        this.c = graVar;
        f2e f2eVar = new f2e(i, this, krdVar, graVar, false);
        this.a = f2eVar;
        f2eVar.t = new oub(this, (byte) 24);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ord.H1(this, this.d, this.c);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(33.0f), 1073741824));
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.d(motionEvent, false) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void set(vh7 vh7Var) {
        f2e f2eVar = this.a;
        f2eVar.e(vh7Var);
        if (isAttachedToWindow()) {
            f2eVar.a();
        }
    }

    public void setOnTopicClickListener(qhe qheVar) {
        this.b = qheVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
