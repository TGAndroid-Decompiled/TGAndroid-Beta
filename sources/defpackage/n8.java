package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class n8 extends FrameLayout {
    public final w61 a;
    public final View b;
    public final ule c;
    public final Paint d;
    public boolean e;

    public n8(Context context, ule uleVar) {
        super(context);
        this.d = new Paint(1);
        this.c = uleVar;
        View view = new View(context);
        this.b = view;
        addView(view, euh.o(-1, -1));
        w61 w61Var = new w61(uleVar, context, true);
        this.a = w61Var;
        addView(w61Var, euh.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        w61 w61Var = this.a;
        w61Var.k();
        w61Var.setShowZero(true);
        w61Var.setEnabled(true);
        w61Var.c(i, z);
        w61Var.i(fj6.M0(2131753148, null), z, true);
        ane.h(yle.b5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int u0 = yle.u0(yle.U6, this.c);
            Paint paint = this.d;
            paint.setColor(u0);
            paint.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        w61 w61Var = this.a;
        w61Var.setShowZero(false);
        w61Var.setEnabled(true);
        w61Var.i(fj6.a0("Close", null, 2131751964, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        String a0;
        this.e = false;
        w61 w61Var = this.a;
        w61Var.setShowZero(false);
        w61Var.setEnabled(true);
        if (z) {
            a0 = fj6.a0("BoostingUseLink", null, 2131753129, new Object[0]);
        } else {
            a0 = fj6.a0("OK", null, 2131747363, new Object[0]);
        }
        w61Var.i(a0, false, true);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
