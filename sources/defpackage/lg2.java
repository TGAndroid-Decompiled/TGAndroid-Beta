package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class lg2 extends View implements w6c {
    public final guc a;
    public final oqa b;
    public int c;
    public int d;
    public wf2 e;
    public float f;
    public int h;

    public lg2(Context context, z6c z6cVar) {
        super(context);
        this.b = new oqa(z6cVar);
        guc gucVar = new guc();
        this.a = gucVar;
        gucVar.setCallback(this);
        gucVar.n = uo6.M0(2131743276, null);
        gucVar.o = uo6.M0(2131743277, null);
        gucVar.p = uo6.M0(2131743275, null);
        gucVar.j = new dd2(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        float f = this.f;
        oqa oqaVar = this.b;
        oqaVar.c(getMeasuredWidth(), this.h, 0.0f, f);
        RectF rectF = cn.P;
        rectF.set(cn.M(18.0f), cn.M(6.0f), cn.M(18.0f) + this.c, cn.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), oqaVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        guc gucVar = this.a;
        gucVar.setBounds(cn.M(18.0f), cn.M(6.0f), cn.M(18.0f) + this.c, cn.M(6.0f) + this.d);
        gucVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - cn.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, cn.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(wf2 wf2Var) {
        this.e = wf2Var;
    }

    @Override
    public final void updateColors() {
        this.a.b();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.a) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
