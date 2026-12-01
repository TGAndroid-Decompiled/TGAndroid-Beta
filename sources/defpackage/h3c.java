package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class h3c extends View {
    public final i3c a;
    public vhc b;
    public final atb c;
    public int d;

    public h3c(int i, atb atbVar, Context context) {
        super(context);
        this.c = atbVar;
        i3c i3cVar = new i3c(i, this, atbVar, false);
        this.a = i3cVar;
        i3cVar.s = new hxb(this, (byte) 4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        atb atbVar = this.c;
        if (atbVar != null) {
            atbVar.c(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            etb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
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

    public void set(z77 z77Var) {
        i3c i3cVar = this.a;
        i3cVar.e(z77Var);
        if (isAttachedToWindow()) {
            i3cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(vhc vhcVar) {
        this.b = vhcVar;
    }
}
