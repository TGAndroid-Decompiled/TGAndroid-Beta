package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class mc2 extends View implements hqb {
    public final wcc a;
    public final kqb b;
    public int c;
    public int d;
    public yb2 e;
    public float f;
    public int h;

    public mc2(Context context, kqb kqbVar) {
        super(context);
        this.b = kqbVar;
        wcc wccVar = new wcc();
        this.a = wccVar;
        wccVar.setCallback(this);
        wccVar.n = sc6.M0(2131743474, null);
        wccVar.o = sc6.M0(2131743475, null);
        wccVar.p = sc6.M0(2131743473, null);
        wccVar.j = new io1(this, (byte) 27);
    }

    public final void a(Canvas canvas) {
        Paint paint;
        boolean b1;
        kqb kqbVar = this.b;
        if (kqbVar != null) {
            kqbVar.b(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            pqb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = gl.M(18.0f);
        float M2 = gl.M(6.0f);
        float M3 = gl.M(18.0f) + this.c;
        float M4 = gl.M(6.0f) + this.d;
        float M5 = gl.M(18.0f);
        float M6 = gl.M(18.0f);
        if (kqbVar != null) {
            paint = kqbVar.d("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = pqb.T0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, paint);
        if (kqbVar != null) {
            b1 = kqbVar.g();
        } else {
            b1 = pqb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(gl.M(18.0f), gl.M(6.0f), gl.M(18.0f) + this.c, gl.M(6.0f) + this.d, gl.M(18.0f), gl.M(18.0f), pqb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        wcc wccVar = this.a;
        wccVar.setBounds(gl.M(18.0f), gl.M(6.0f), gl.M(18.0f) + this.c, gl.M(6.0f) + this.d);
        wccVar.draw(canvas);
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

    public void setDelegate(yb2 yb2Var) {
        this.e = yb2Var;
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
