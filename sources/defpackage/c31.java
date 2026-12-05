package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
public final class c31 extends za9 {
    public final byte n1 = 0;
    public final Object o1;

    public c31(oy2 oy2Var, Context context, int i, hvb hvbVar) {
        super(4, i, hvbVar, context, null);
        this.o1 = oy2Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        u31 u31Var;
        switch (this.n1) {
            case 0:
                f31 f31Var = (f31) this.o1;
                if (motionEvent.getAction() == 0) {
                    u31 u31Var2 = f31Var.n;
                    if (u31Var2 != null) {
                        u31Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (u31Var = f31Var.n) != null) {
                    u31Var.i(true);
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void g() {
        boolean z;
        switch (this.n1) {
            case 1:
                super.g();
                oy2 oy2Var = (oy2) this.o1;
                if (getReactionsWindow() != null) {
                    z = true;
                } else {
                    z = false;
                }
                WindowManager.LayoutParams layoutParams = oy2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) oy2Var.w.getSystemService("window")).updateViewLayout(oy2Var.y, oy2Var.x);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            default:
                super.g();
                return;
        }
    }

    @Override
    public final void j() {
        switch (this.n1) {
            case 0:
                u31 u31Var = u31.x;
                if (u31Var != null) {
                    u31Var.i(false);
                }
                ((f31) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 23));
                return;
            default:
                return;
        }
    }

    public c31(f31 f31Var, e eVar, Context context, int i, hvb hvbVar) {
        super(3, i, hvbVar, context, eVar);
        this.o1 = f31Var;
    }
}
