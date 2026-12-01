package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class gd2 extends View implements ssb {
    public final ffc a;
    public final vsb b;
    public int c;
    public int d;
    public sc2 e;
    public float f;
    public int h;

    public gd2(Context context, vsb vsbVar) {
        super(context);
        this.b = vsbVar;
        ffc ffcVar = new ffc();
        this.a = ffcVar;
        ffcVar.setCallback(this);
        ffcVar.n = ue6.M0(2131743474, null);
        ffcVar.o = ue6.M0(2131743475, null);
        ffcVar.p = ue6.M0(2131743473, null);
        ffcVar.j = new no1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        Paint paint;
        boolean b1;
        vsb vsbVar = this.b;
        if (vsbVar != null) {
            vsbVar.c(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            zsb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = gl.M(18.0f);
        float M2 = gl.M(6.0f);
        float M3 = gl.M(18.0f) + this.c;
        float M4 = gl.M(6.0f) + this.d;
        float M5 = gl.M(18.0f);
        float M6 = gl.M(18.0f);
        if (vsbVar != null) {
            paint = vsbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = zsb.T0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, paint);
        if (vsbVar != null) {
            b1 = vsbVar.h();
        } else {
            b1 = zsb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(gl.M(18.0f), gl.M(6.0f), gl.M(18.0f) + this.c, gl.M(6.0f) + this.d, gl.M(18.0f), gl.M(18.0f), zsb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ffc ffcVar = this.a;
        ffcVar.setBounds(gl.M(18.0f), gl.M(6.0f), gl.M(18.0f) + this.c, gl.M(6.0f) + this.d);
        ffcVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - gl.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, gl.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(sc2 sc2Var) {
        this.e = sc2Var;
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
