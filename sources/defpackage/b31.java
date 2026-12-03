package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
public final class b31 extends q99 {
    public final byte n1 = 0;
    public final Object o1;

    public b31(oy2 oy2Var, Context context, int i, rtb rtbVar) {
        super(4, i, rtbVar, context, null);
        this.o1 = oy2Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        t31 t31Var;
        switch (this.n1) {
            case 0:
                e31 e31Var = (e31) this.o1;
                if (motionEvent.getAction() == 0) {
                    t31 t31Var2 = e31Var.n;
                    if (t31Var2 != null) {
                        t31Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (t31Var = e31Var.n) != null) {
                    t31Var.i(true);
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
                    ue4.g(e, true);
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
                t31 t31Var = t31.x;
                if (t31Var != null) {
                    t31Var.i(false);
                }
                ((e31) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 23));
                return;
            default:
                return;
        }
    }

    public b31(e31 e31Var, e eVar, Context context, int i, rtb rtbVar) {
        super(3, i, rtbVar, context, eVar);
        this.o1 = e31Var;
    }
}
