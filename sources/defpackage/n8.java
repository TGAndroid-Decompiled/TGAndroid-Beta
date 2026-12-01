package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class n8 extends FrameLayout {
    public final o51 a;
    public final View b;
    public final ysb c;
    public final Paint d;
    public boolean e;

    public n8(Context context, ysb ysbVar) {
        super(context);
        this.d = new Paint(1);
        this.c = ysbVar;
        View view = new View(context);
        this.b = view;
        addView(view, uxe.o(-1, -1));
        o51 o51Var = new o51(ysbVar, context, true);
        this.a = o51Var;
        addView(o51Var, uxe.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        o51 o51Var = this.a;
        o51Var.k();
        o51Var.setShowZero(true);
        o51Var.setEnabled(true);
        o51Var.c(i, z);
        o51Var.i(ve6.M0(2131753178, null), z, true);
        aub.h(ctb.h5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int v0 = ctb.v0(ctb.a7, this.c);
            Paint paint = this.d;
            paint.setColor(v0);
            paint.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        o51 o51Var = this.a;
        o51Var.setShowZero(false);
        o51Var.setEnabled(true);
        o51Var.i(ve6.a0("Close", null, 2131751998, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        String a0;
        this.e = false;
        o51 o51Var = this.a;
        o51Var.setShowZero(false);
        o51Var.setEnabled(true);
        if (z) {
            a0 = ve6.a0("BoostingUseLink", null, 2131753159, new Object[0]);
        } else {
            a0 = ve6.a0("OK", null, 2131747550, new Object[0]);
        }
        o51Var.i(a0, false, true);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
