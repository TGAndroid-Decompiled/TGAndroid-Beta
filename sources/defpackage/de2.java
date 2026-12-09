package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class de2 extends View implements fwb {
    public final vic a;
    public final iwb b;
    public int c;
    public int d;
    public pd2 e;
    public float f;
    public int h;

    public de2(Context context, iwb iwbVar) {
        super(context);
        this.b = iwbVar;
        vic vicVar = new vic();
        this.a = vicVar;
        vicVar.setCallback(this);
        vicVar.n = kh6.M0(2131743415, null);
        vicVar.o = kh6.M0(2131743416, null);
        vicVar.p = kh6.M0(2131743414, null);
        vicVar.j = new ab2(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        Paint paint;
        boolean d1;
        iwb iwbVar = this.b;
        if (iwbVar != null) {
            iwbVar.c(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            nwb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = bm.M(18.0f);
        float M2 = bm.M(6.0f);
        float M3 = bm.M(18.0f) + this.c;
        float M4 = bm.M(6.0f) + this.d;
        float M5 = bm.M(18.0f);
        float M6 = bm.M(18.0f);
        if (iwbVar != null) {
            paint = iwbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = nwb.U0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, paint);
        if (iwbVar != null) {
            d1 = iwbVar.h();
        } else {
            d1 = nwb.d1();
        }
        if (d1) {
            canvas.drawRoundRect(bm.M(18.0f), bm.M(6.0f), bm.M(18.0f) + this.c, bm.M(6.0f) + this.d, bm.M(18.0f), bm.M(18.0f), nwb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        vic vicVar = this.a;
        vicVar.setBounds(bm.M(18.0f), bm.M(6.0f), bm.M(18.0f) + this.c, bm.M(6.0f) + this.d);
        vicVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - bm.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, bm.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(pd2 pd2Var) {
        this.e = pd2Var;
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
