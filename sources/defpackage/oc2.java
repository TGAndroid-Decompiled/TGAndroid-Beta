package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class oc2 extends View implements tue {
    public final ghf a;
    public final qca b;
    public int c;
    public int d;
    public ac2 e;
    public float f;
    public int h;

    public oc2(Context context, wue wueVar) {
        super(context);
        this.b = new qca(wueVar);
        ghf ghfVar = new ghf();
        this.a = ghfVar;
        ghfVar.setCallback(this);
        ghfVar.n = rf6.M0(2131743240, null);
        ghfVar.o = rf6.M0(2131743241, null);
        ghfVar.p = rf6.M0(2131743239, null);
        ghfVar.j = new p92(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        float f = this.f;
        qca qcaVar = this.b;
        qcaVar.c(getMeasuredWidth(), this.h, 0.0f, f);
        RectF rectF = pm.P;
        rectF.set(pm.M(18.0f), pm.M(6.0f), pm.M(18.0f) + this.c, pm.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, pm.M(18.0f), pm.M(18.0f), qcaVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ghf ghfVar = this.a;
        ghfVar.setBounds(pm.M(18.0f), pm.M(6.0f), pm.M(18.0f) + this.c, pm.M(6.0f) + this.d);
        ghfVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - pm.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, pm.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(ac2 ac2Var) {
        this.e = ac2Var;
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
