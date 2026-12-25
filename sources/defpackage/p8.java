package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class p8 extends FrameLayout {
    public final d81 a;
    public final View b;
    public final z6c c;
    public final Paint d;
    public boolean e;

    public p8(Context context, z6c z6cVar) {
        super(context);
        this.d = new Paint(1);
        this.c = z6cVar;
        View view = new View(context);
        this.b = view;
        addView(view, eff.o(-1, -1));
        d81 d81Var = new d81(z6cVar, context, true);
        this.a = d81Var;
        addView(d81Var, eff.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        d81 d81Var = this.a;
        d81Var.k();
        d81Var.setShowZero(true);
        d81Var.setEnabled(true);
        d81Var.c(i, z);
        d81Var.i(uo6.M0(2131753148, null), z, true);
        f8c.h(d7c.b5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int u0 = d7c.u0(d7c.U6, this.c);
            Paint paint = this.d;
            paint.setColor(u0);
            paint.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        d81 d81Var = this.a;
        d81Var.setShowZero(false);
        d81Var.setEnabled(true);
        d81Var.i(uo6.a0("Close", null, 2131751964, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        String a0;
        this.e = false;
        d81 d81Var = this.a;
        d81Var.setShowZero(false);
        d81Var.setEnabled(true);
        if (z) {
            a0 = uo6.a0("BoostingUseLink", null, 2131753129, new Object[0]);
        } else {
            a0 = uo6.a0("OK", null, 2131747396, new Object[0]);
        }
        d81Var.i(a0, false, true);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
