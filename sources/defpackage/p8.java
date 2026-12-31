package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class p8 extends FrameLayout {
    public final k61 a;
    public final View b;
    public final wue c;
    public final Paint d;
    public boolean e;

    public p8(Context context, wue wueVar) {
        super(context);
        this.d = new Paint(1);
        this.c = wueVar;
        View view = new View(context);
        this.b = view;
        addView(view, g2i.o(-1, -1));
        k61 k61Var = new k61(wueVar, context, true);
        this.a = k61Var;
        addView(k61Var, g2i.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        k61 k61Var = this.a;
        k61Var.k();
        k61Var.setShowZero(true);
        k61Var.setEnabled(true);
        k61Var.c(i, z);
        k61Var.i(rf6.M0(2131753148, null), z, true);
        bwe.h(ave.b5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int u0 = ave.u0(ave.U6, this.c);
            Paint paint = this.d;
            paint.setColor(u0);
            paint.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        k61 k61Var = this.a;
        k61Var.setShowZero(false);
        k61Var.setEnabled(true);
        k61Var.i(rf6.a0("Close", null, 2131751964, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        String a0;
        this.e = false;
        k61 k61Var = this.a;
        k61Var.setShowZero(false);
        k61Var.setEnabled(true);
        if (z) {
            a0 = rf6.a0("BoostingUseLink", null, 2131753129, new Object[0]);
        } else {
            a0 = rf6.a0("OK", null, 2131747363, new Object[0]);
        }
        k61Var.i(a0, false, true);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
