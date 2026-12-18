package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
public final class e41 extends hk9 {
    public final byte q1 = 0;
    public final Object r1;

    public e41(n03 n03Var, Context context, int i, f6c f6cVar) {
        super(4, i, f6cVar, context, null);
        this.r1 = n03Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        w41 w41Var;
        switch (this.q1) {
            case 0:
                h41 h41Var = (h41) this.r1;
                if (motionEvent.getAction() == 0) {
                    w41 w41Var2 = h41Var.n;
                    if (w41Var2 != null) {
                        w41Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (w41Var = h41Var.n) != null) {
                    w41Var.i(true);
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
                n03 n03Var = (n03) this.r1;
                if (getReactionsWindow() != null) {
                    z = true;
                } else {
                    z = false;
                }
                WindowManager.LayoutParams layoutParams = n03Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) n03Var.w.getSystemService("window")).updateViewLayout(n03Var.y, n03Var.x);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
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
                w41 w41Var = w41.x;
                if (w41Var != null) {
                    w41Var.i(false);
                }
                ((h41) this.r1).d.getReactionsWindow().c.setOnClickListener(new j1(this, (byte) 24));
                return;
            default:
                return;
        }
    }

    public e41(h41 h41Var, e eVar, Context context, int i, f6c f6cVar) {
        super(3, i, f6cVar, context, eVar);
        this.r1 = h41Var;
    }
}
