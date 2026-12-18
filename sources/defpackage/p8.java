package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class p8 extends FrameLayout {
    public final f71 a;
    public final View b;
    public final f6c c;
    public final Paint d;
    public boolean e;

    public p8(Context context, f6c f6cVar) {
        super(context);
        this.d = new Paint(1);
        this.c = f6cVar;
        View view = new View(context);
        this.b = view;
        addView(view, zdf.o(-1, -1));
        f71 f71Var = new f71(f6cVar, context, true);
        this.a = f71Var;
        addView(f71Var, zdf.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        f71 f71Var = this.a;
        f71Var.k();
        f71Var.setShowZero(true);
        f71Var.setEnabled(true);
        f71Var.c(i, z);
        f71Var.i(on6.M0(2131753180, null), z, true);
        m7c.h(j6c.b5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int u0 = j6c.u0(j6c.U6, this.c);
            Paint paint = this.d;
            paint.setColor(u0);
            paint.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        f71 f71Var = this.a;
        f71Var.setShowZero(false);
        f71Var.setEnabled(true);
        f71Var.i(on6.a0("Close", null, 2131752000, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        String a0;
        this.e = false;
        f71 f71Var = this.a;
        f71Var.setShowZero(false);
        f71Var.setEnabled(true);
        if (z) {
            a0 = on6.a0("BoostingUseLink", null, 2131753161, new Object[0]);
        } else {
            a0 = on6.a0("OK", null, 2131747437, new Object[0]);
        }
        f71Var.i(a0, false, true);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
