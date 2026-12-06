package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
public final class h31 extends ib9 {
    public final byte n1 = 0;
    public final Object o1;

    public h31(ty2 ty2Var, Context context, int i, nvb nvbVar) {
        super(4, i, nvbVar, context, null);
        this.o1 = ty2Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        z31 z31Var;
        switch (this.n1) {
            case 0:
                k31 k31Var = (k31) this.o1;
                if (motionEvent.getAction() == 0) {
                    z31 z31Var2 = k31Var.n;
                    if (z31Var2 != null) {
                        z31Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (z31Var = k31Var.n) != null) {
                    z31Var.i(true);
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
                ty2 ty2Var = (ty2) this.o1;
                if (getReactionsWindow() != null) {
                    z = true;
                } else {
                    z = false;
                }
                WindowManager.LayoutParams layoutParams = ty2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) ty2Var.w.getSystemService("window")).updateViewLayout(ty2Var.y, ty2Var.x);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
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
                z31 z31Var = z31.x;
                if (z31Var != null) {
                    z31Var.i(false);
                }
                ((k31) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 23));
                return;
            default:
                return;
        }
    }

    public h31(k31 k31Var, e eVar, Context context, int i, nvb nvbVar) {
        super(3, i, nvbVar, context, eVar);
        this.o1 = k31Var;
    }
}
