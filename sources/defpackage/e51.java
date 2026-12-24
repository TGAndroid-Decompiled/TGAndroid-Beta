package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
public final class e51 extends bm9 {
    public final byte q1 = 0;
    public final Object r1;

    public e51(p13 p13Var, Context context, int i, h8c h8cVar) {
        super(4, i, h8cVar, context, null);
        this.r1 = p13Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        w51 w51Var;
        switch (this.q1) {
            case 0:
                h51 h51Var = (h51) this.r1;
                if (motionEvent.getAction() == 0) {
                    w51 w51Var2 = h51Var.n;
                    if (w51Var2 != null) {
                        w51Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (w51Var = h51Var.n) != null) {
                    w51Var.i(true);
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void g() {
        boolean z;
        switch (this.q1) {
            case 1:
                super.g();
                p13 p13Var = (p13) this.r1;
                if (getReactionsWindow() != null) {
                    z = true;
                } else {
                    z = false;
                }
                WindowManager.LayoutParams layoutParams = p13Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) p13Var.w.getSystemService("window")).updateViewLayout(p13Var.y, p13Var.x);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                super.g();
                return;
        }
    }

    @Override
    public final void j() {
        switch (this.q1) {
            case 0:
                w51 w51Var = w51.x;
                if (w51Var != null) {
                    w51Var.i(false);
                }
                ((h51) this.r1).d.getReactionsWindow().c.setOnClickListener(new j1(this, (byte) 25));
                return;
            default:
                return;
        }
    }

    public e51(h51 h51Var, e eVar, Context context, int i, h8c h8cVar) {
        super(3, i, h8cVar, context, eVar);
        this.r1 = h51Var;
    }
}
