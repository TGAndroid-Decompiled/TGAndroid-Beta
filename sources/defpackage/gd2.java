package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class gd2 extends View implements xsb {
    public final kfc a;
    public final atb b;
    public int c;
    public int d;
    public sc2 e;
    public float f;
    public int h;

    public gd2(Context context, atb atbVar) {
        super(context);
        this.b = atbVar;
        kfc kfcVar = new kfc();
        this.a = kfcVar;
        kfcVar.setCallback(this);
        kfcVar.n = ue6.M0(2131743469, null);
        kfcVar.o = ue6.M0(2131743470, null);
        kfcVar.p = ue6.M0(2131743468, null);
        kfcVar.j = new no1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        Paint paint;
        boolean b1;
        atb atbVar = this.b;
        if (atbVar != null) {
            atbVar.c(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            etb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = gl.M(18.0f);
        float M2 = gl.M(6.0f);
        float M3 = gl.M(18.0f) + this.c;
        float M4 = gl.M(6.0f) + this.d;
        float M5 = gl.M(18.0f);
        float M6 = gl.M(18.0f);
        if (atbVar != null) {
            paint = atbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = etb.T0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, paint);
        if (atbVar != null) {
            b1 = atbVar.h();
        } else {
            b1 = etb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(gl.M(18.0f), gl.M(6.0f), gl.M(18.0f) + this.c, gl.M(6.0f) + this.d, gl.M(18.0f), gl.M(18.0f), etb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        kfc kfcVar = this.a;
        kfcVar.setBounds(gl.M(18.0f), gl.M(6.0f), gl.M(18.0f) + this.c, gl.M(6.0f) + this.d);
        kfcVar.draw(canvas);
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
