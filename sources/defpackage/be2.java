package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class be2 extends View implements bwb {
    public final lic a;
    public final ewb b;
    public int c;
    public int d;
    public nd2 e;
    public float f;
    public int h;

    public be2(Context context, ewb ewbVar) {
        super(context);
        this.b = ewbVar;
        lic licVar = new lic();
        this.a = licVar;
        licVar.setCallback(this);
        licVar.n = jh6.M0(2131743401, null);
        licVar.o = jh6.M0(2131743402, null);
        licVar.p = jh6.M0(2131743400, null);
        licVar.j = new jp1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        Paint paint;
        boolean d1;
        ewb ewbVar = this.b;
        if (ewbVar != null) {
            ewbVar.c(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            jwb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = am.M(18.0f);
        float M2 = am.M(6.0f);
        float M3 = am.M(18.0f) + this.c;
        float M4 = am.M(6.0f) + this.d;
        float M5 = am.M(18.0f);
        float M6 = am.M(18.0f);
        if (ewbVar != null) {
            paint = ewbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = jwb.U0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, paint);
        if (ewbVar != null) {
            d1 = ewbVar.h();
        } else {
            d1 = jwb.d1();
        }
        if (d1) {
            canvas.drawRoundRect(am.M(18.0f), am.M(6.0f), am.M(18.0f) + this.c, am.M(6.0f) + this.d, am.M(18.0f), am.M(18.0f), jwb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        lic licVar = this.a;
        licVar.setBounds(am.M(18.0f), am.M(6.0f), am.M(18.0f) + this.c, am.M(6.0f) + this.d);
        licVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - am.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, am.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(nd2 nd2Var) {
        this.e = nd2Var;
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
