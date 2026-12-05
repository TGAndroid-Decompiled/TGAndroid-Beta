package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class o8 extends FrameLayout {
    public final b61 a;
    public final View b;
    public final hvb c;
    public final Paint d;
    public boolean e;

    public o8(Context context, hvb hvbVar) {
        super(context);
        this.d = new Paint(1);
        this.c = hvbVar;
        View view = new View(context);
        this.b = view;
        addView(view, j0f.o(-1, -1));
        b61 b61Var = new b61(hvbVar, context, true);
        this.a = b61Var;
        addView(b61Var, j0f.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        b61 b61Var = this.a;
        b61Var.k();
        b61Var.setShowZero(true);
        b61Var.setEnabled(true);
        b61Var.c(i, z);
        b61Var.i(ag6.M0(2131753178, null), z, true);
        jwb.h(lvb.h5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int v0 = lvb.v0(lvb.a7, this.c);
            Paint paint = this.d;
            paint.setColor(v0);
            paint.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        b61 b61Var = this.a;
        b61Var.setShowZero(false);
        b61Var.setEnabled(true);
        b61Var.i(ag6.a0("Close", null, 2131751998, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        String a0;
        this.e = false;
        b61 b61Var = this.a;
        b61Var.setShowZero(false);
        b61Var.setEnabled(true);
        if (z) {
            a0 = ag6.a0("BoostingUseLink", null, 2131753159, new Object[0]);
        } else {
            a0 = ag6.a0("OK", null, 2131747505, new Object[0]);
        }
        b61Var.i(a0, false, true);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
