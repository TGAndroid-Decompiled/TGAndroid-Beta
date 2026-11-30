package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
public final class e21 extends w79 {
    public final byte n1 = 1;
    public final Object o1;

    public e21(cx2 cx2Var, Context context, int i, trb trbVar) {
        super(4, i, trbVar, context, null);
        this.o1 = cx2Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        w21 w21Var;
        switch (this.n1) {
            case 0:
                h21 h21Var = (h21) this.o1;
                if (motionEvent.getAction() == 0) {
                    w21 w21Var2 = h21Var.n;
                    if (w21Var2 != null) {
                        w21Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (w21Var = h21Var.n) != null) {
                    w21Var.i(true);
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
                cx2 cx2Var = (cx2) this.o1;
                if (getReactionsWindow() != null) {
                    z = true;
                } else {
                    z = false;
                }
                WindowManager.LayoutParams layoutParams = cx2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) cx2Var.w.getSystemService("window")).updateViewLayout(cx2Var.y, cx2Var.x);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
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
                w21 w21Var = w21.x;
                if (w21Var != null) {
                    w21Var.i(false);
                }
                ((h21) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 23));
                return;
            default:
                return;
        }
    }

    public e21(h21 h21Var, e eVar, Context context, int i, trb trbVar) {
        super(3, i, trbVar, context, eVar);
        this.o1 = h21Var;
    }
}
