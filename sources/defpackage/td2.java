package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class td2 extends View implements otb {
    public final egc a;
    public final rtb b;
    public int c;
    public int d;
    public fd2 e;
    public float f;
    public int h;

    public td2(Context context, rtb rtbVar) {
        super(context);
        this.b = rtbVar;
        egc egcVar = new egc();
        this.a = egcVar;
        egcVar.setCallback(this);
        egcVar.n = of6.M0(2131743468, null);
        egcVar.o = of6.M0(2131743469, null);
        egcVar.p = of6.M0(2131743467, null);
        egcVar.j = new ap1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        Paint paint;
        boolean b1;
        rtb rtbVar = this.b;
        if (rtbVar != null) {
            rtbVar.c(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            wtb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = ol.M(18.0f);
        float M2 = ol.M(6.0f);
        float M3 = ol.M(18.0f) + this.c;
        float M4 = ol.M(6.0f) + this.d;
        float M5 = ol.M(18.0f);
        float M6 = ol.M(18.0f);
        if (rtbVar != null) {
            paint = rtbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = wtb.T0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, paint);
        if (rtbVar != null) {
            b1 = rtbVar.h();
        } else {
            b1 = wtb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(ol.M(18.0f), ol.M(6.0f), ol.M(18.0f) + this.c, ol.M(6.0f) + this.d, ol.M(18.0f), ol.M(18.0f), wtb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        egc egcVar = this.a;
        egcVar.setBounds(ol.M(18.0f), ol.M(6.0f), ol.M(18.0f) + this.c, ol.M(6.0f) + this.d);
        egcVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - ol.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, ol.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(fd2 fd2Var) {
        this.e = fd2Var;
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
