package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class jf2 extends View implements c6c {
    public final htc a;
    public final xpa b;
    public int c;
    public int d;
    public ve2 e;
    public float f;
    public int h;

    public jf2(Context context, f6c f6cVar) {
        super(context);
        this.b = new xpa(f6cVar);
        htc htcVar = new htc();
        this.a = htcVar;
        htcVar.setCallback(this);
        htcVar.n = on6.M0(2131743349, null);
        htcVar.o = on6.M0(2131743350, null);
        htcVar.p = on6.M0(2131743348, null);
        htcVar.j = new fq1(this, (byte) 28);
    }

    public final void a(Canvas canvas) {
        float f = this.f;
        xpa xpaVar = this.b;
        xpaVar.c(getMeasuredWidth(), this.h, 0.0f, f);
        RectF rectF = cm.P;
        rectF.set(cm.M(18.0f), cm.M(6.0f), cm.M(18.0f) + this.c, cm.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, cm.M(18.0f), cm.M(18.0f), xpaVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        htc htcVar = this.a;
        htcVar.setBounds(cm.M(18.0f), cm.M(6.0f), cm.M(18.0f) + this.c, cm.M(6.0f) + this.d);
        htcVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - cm.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, cm.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(ve2 ve2Var) {
        this.e = ve2Var;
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
