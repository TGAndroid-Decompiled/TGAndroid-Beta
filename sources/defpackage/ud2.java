package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class ud2 extends View implements ptb {
    public final fgc a;
    public final stb b;
    public int c;
    public int d;
    public gd2 e;
    public float f;
    public int h;

    public ud2(Context context, stb stbVar) {
        super(context);
        this.b = stbVar;
        fgc fgcVar = new fgc();
        this.a = fgcVar;
        fgcVar.setCallback(this);
        fgcVar.n = qf6.M0(2131743466, null);
        fgcVar.o = qf6.M0(2131743467, null);
        fgcVar.p = qf6.M0(2131743465, null);
        fgcVar.j = new cp1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        Paint paint;
        boolean b1;
        stb stbVar = this.b;
        if (stbVar != null) {
            stbVar.c(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            wtb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = pl.M(18.0f);
        float M2 = pl.M(6.0f);
        float M3 = pl.M(18.0f) + this.c;
        float M4 = pl.M(6.0f) + this.d;
        float M5 = pl.M(18.0f);
        float M6 = pl.M(18.0f);
        if (stbVar != null) {
            paint = stbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = wtb.T0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, paint);
        if (stbVar != null) {
            b1 = stbVar.h();
        } else {
            b1 = wtb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(pl.M(18.0f), pl.M(6.0f), pl.M(18.0f) + this.c, pl.M(6.0f) + this.d, pl.M(18.0f), pl.M(18.0f), wtb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fgc fgcVar = this.a;
        fgcVar.setBounds(pl.M(18.0f), pl.M(6.0f), pl.M(18.0f) + this.c, pl.M(6.0f) + this.d);
        fgcVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - pl.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, pl.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(gd2 gd2Var) {
        this.e = gd2Var;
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
