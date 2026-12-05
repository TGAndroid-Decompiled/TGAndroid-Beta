package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class td2 extends View implements evb {
    public final uhc a;
    public final hvb b;
    public int c;
    public int d;
    public fd2 e;
    public float f;
    public int h;

    public td2(Context context, hvb hvbVar) {
        super(context);
        this.b = hvbVar;
        uhc uhcVar = new uhc();
        this.a = uhcVar;
        uhcVar.setCallback(this);
        uhcVar.n = ag6.M0(2131743423, null);
        uhcVar.o = ag6.M0(2131743424, null);
        uhcVar.p = ag6.M0(2131743422, null);
        uhcVar.j = new bp1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        Paint paint;
        boolean b1;
        hvb hvbVar = this.b;
        if (hvbVar != null) {
            hvbVar.c(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            lvb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = pl.M(18.0f);
        float M2 = pl.M(6.0f);
        float M3 = pl.M(18.0f) + this.c;
        float M4 = pl.M(6.0f) + this.d;
        float M5 = pl.M(18.0f);
        float M6 = pl.M(18.0f);
        if (hvbVar != null) {
            paint = hvbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = lvb.T0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, paint);
        if (hvbVar != null) {
            b1 = hvbVar.h();
        } else {
            b1 = lvb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(pl.M(18.0f), pl.M(6.0f), pl.M(18.0f) + this.c, pl.M(6.0f) + this.d, pl.M(18.0f), pl.M(18.0f), lvb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        uhc uhcVar = this.a;
        uhcVar.setBounds(pl.M(18.0f), pl.M(6.0f), pl.M(18.0f) + this.c, pl.M(6.0f) + this.d);
        uhcVar.draw(canvas);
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
