package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class p8 extends FrameLayout {
    public final f81 a;
    public final View b;
    public final h8c c;
    public final Paint d;
    public boolean e;

    public p8(Context context, h8c h8cVar) {
        super(context);
        this.d = new Paint(1);
        this.c = h8cVar;
        View view = new View(context);
        this.b = view;
        addView(view, mgf.o(-1, -1));
        f81 f81Var = new f81(h8cVar, context, true);
        this.a = f81Var;
        addView(f81Var, mgf.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        f81 f81Var = this.a;
        f81Var.k();
        f81Var.setShowZero(true);
        f81Var.setEnabled(true);
        f81Var.c(i, z);
        f81Var.i(xo6.M0(2131753148, null), z, true);
        n9c.h(l8c.b5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int u0 = l8c.u0(l8c.U6, this.c);
            Paint paint = this.d;
            paint.setColor(u0);
            paint.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        f81 f81Var = this.a;
        f81Var.setShowZero(false);
        f81Var.setEnabled(true);
        f81Var.i(xo6.a0("Close", null, 2131751964, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        String a0;
        this.e = false;
        f81 f81Var = this.a;
        f81Var.setShowZero(false);
        f81Var.setEnabled(true);
        if (z) {
            a0 = xo6.a0("BoostingUseLink", null, 2131753129, new Object[0]);
        } else {
            a0 = xo6.a0("OK", null, 2131747393, new Object[0]);
        }
        f81Var.i(a0, false, true);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
