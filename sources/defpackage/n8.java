package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class n8 extends FrameLayout {
    public final d51 a;
    public final View b;
    public final trb c;
    public final Paint d;
    public boolean e;

    public n8(Context context, trb trbVar) {
        super(context);
        this.d = new Paint(1);
        this.c = trbVar;
        View view = new View(context);
        this.b = view;
        addView(view, rwe.o(-1, -1));
        d51 d51Var = new d51(trbVar, context, true);
        this.a = d51Var;
        addView(d51Var, rwe.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        d51 d51Var = this.a;
        d51Var.k();
        d51Var.setShowZero(true);
        d51Var.setEnabled(true);
        d51Var.c(i, z);
        d51Var.i(xd6.M0(2131753178, null), z, true);
        vsb.h(xrb.h5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int v0 = xrb.v0(xrb.a7, this.c);
            Paint paint = this.d;
            paint.setColor(v0);
            paint.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        d51 d51Var = this.a;
        d51Var.setShowZero(false);
        d51Var.setEnabled(true);
        d51Var.i(xd6.a0("Close", null, 2131751998, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        String a0;
        this.e = false;
        d51 d51Var = this.a;
        d51Var.setShowZero(false);
        d51Var.setEnabled(true);
        if (z) {
            a0 = xd6.a0("BoostingUseLink", null, 2131753159, new Object[0]);
        } else {
            a0 = xd6.a0("OK", null, 2131747550, new Object[0]);
        }
        d51Var.i(a0, false, true);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
