package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class eg2 extends View implements hrd {
    public final uee a;
    public final gra b;
    public int c;
    public int d;
    public pf2 e;
    public float f;
    public int h;

    public eg2(Context context, krd krdVar) {
        super(context);
        this.b = new gra(krdVar);
        uee ueeVar = new uee();
        this.a = ueeVar;
        ueeVar.setCallback(this);
        ueeVar.n = qo6.M0(2131743276, null);
        ueeVar.o = qo6.M0(2131743277, null);
        ueeVar.p = qo6.M0(2131743275, null);
        ueeVar.j = new xc2(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        float f = this.f;
        gra graVar = this.b;
        graVar.c(getMeasuredWidth(), this.h, 0.0f, f);
        RectF rectF = an.P;
        rectF.set(an.M(18.0f), an.M(6.0f), an.M(18.0f) + this.c, an.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), graVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        uee ueeVar = this.a;
        ueeVar.setBounds(an.M(18.0f), an.M(6.0f), an.M(18.0f) + this.c, an.M(6.0f) + this.d);
        ueeVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - an.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, an.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(pf2 pf2Var) {
        this.e = pf2Var;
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
