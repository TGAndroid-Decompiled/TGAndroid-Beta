package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class p8 extends FrameLayout {
    public final l61 a;
    public final View b;
    public final k0c c;
    public final Paint d;
    public boolean e;

    public p8(Context context, k0c k0cVar) {
        super(context);
        this.d = new Paint(1);
        this.c = k0cVar;
        View view = new View(context);
        this.b = view;
        addView(view, o6f.o(-1, -1));
        l61 l61Var = new l61(k0cVar, context, true);
        this.a = l61Var;
        addView(l61Var, o6f.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        l61 l61Var = this.a;
        l61Var.k();
        l61Var.setShowZero(true);
        l61Var.setEnabled(true);
        l61Var.c(i, z);
        l61Var.i(wi6.M0(2131753180, null), z, true);
        r1c.h(p0c.b5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int u0 = p0c.u0(p0c.U6, this.c);
            Paint paint = this.d;
            paint.setColor(u0);
            paint.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        l61 l61Var = this.a;
        l61Var.setShowZero(false);
        l61Var.setEnabled(true);
        l61Var.i(wi6.a0("Close", null, 2131751997, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        String a0;
        this.e = false;
        l61 l61Var = this.a;
        l61Var.setShowZero(false);
        l61Var.setEnabled(true);
        if (z) {
            a0 = wi6.a0("BoostingUseLink", null, 2131753161, new Object[0]);
        } else {
            a0 = wi6.a0("OK", null, 2131747424, new Object[0]);
        }
        l61Var.i(a0, false, true);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
