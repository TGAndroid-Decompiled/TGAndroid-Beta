package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class p8 extends FrameLayout {
    public final o61 a;
    public final View b;
    public final cyb c;
    public final Paint d;
    public boolean e;

    public p8(Context context, cyb cybVar) {
        super(context);
        this.d = new Paint(1);
        this.c = cybVar;
        View view = new View(context);
        this.b = view;
        addView(view, l3f.o(-1, -1));
        o61 o61Var = new o61(cybVar, context, true);
        this.a = o61Var;
        addView(o61Var, l3f.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        o61 o61Var = this.a;
        o61Var.k();
        o61Var.setShowZero(true);
        o61Var.setEnabled(true);
        o61Var.c(i, z);
        o61Var.i(ki6.M0(2131753180, null), z, true);
        izb.h(gyb.b5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int u0 = gyb.u0(gyb.U6, this.c);
            Paint paint = this.d;
            paint.setColor(u0);
            paint.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        o61 o61Var = this.a;
        o61Var.setShowZero(false);
        o61Var.setEnabled(true);
        o61Var.i(ki6.a0("Close", null, 2131752000, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        String a0;
        this.e = false;
        o61 o61Var = this.a;
        o61Var.setShowZero(false);
        o61Var.setEnabled(true);
        if (z) {
            a0 = ki6.a0("BoostingUseLink", null, 2131753161, new Object[0]);
        } else {
            a0 = ki6.a0("OK", null, 2131747473, new Object[0]);
        }
        o61Var.i(a0, false, true);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
