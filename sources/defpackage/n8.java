package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class n8 extends FrameLayout {
    public final a61 a;
    public final View b;
    public final rtb c;
    public final Paint d;
    public boolean e;

    public n8(Context context, rtb rtbVar) {
        super(context);
        this.d = new Paint(1);
        this.c = rtbVar;
        View view = new View(context);
        this.b = view;
        addView(view, sye.o(-1, -1));
        a61 a61Var = new a61(rtbVar, context, true);
        this.a = a61Var;
        addView(a61Var, sye.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        a61 a61Var = this.a;
        a61Var.k();
        a61Var.setShowZero(true);
        a61Var.setEnabled(true);
        a61Var.c(i, z);
        a61Var.i(of6.M0(2131753178, null), z, true);
        uub.h(wtb.h5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int v0 = wtb.v0(wtb.a7, this.c);
            Paint paint = this.d;
            paint.setColor(v0);
            paint.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        a61 a61Var = this.a;
        a61Var.setShowZero(false);
        a61Var.setEnabled(true);
        a61Var.i(of6.a0("Close", null, 2131751998, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        String a0;
        this.e = false;
        a61 a61Var = this.a;
        a61Var.setShowZero(false);
        a61Var.setEnabled(true);
        if (z) {
            a0 = of6.a0("BoostingUseLink", null, 2131753159, new Object[0]);
        } else {
            a0 = of6.a0("OK", null, 2131747545, new Object[0]);
        }
        a61Var.i(a0, false, true);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
