package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
public final class e21 extends q69 {
    public final byte n1 = 1;
    public final Object o1;

    public e21(ax2 ax2Var, Context context, int i, kqb kqbVar) {
        super(4, i, kqbVar, context, null);
        this.o1 = ax2Var;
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
                ax2 ax2Var = (ax2) this.o1;
                if (getReactionsWindow() != null) {
                    z = true;
                } else {
                    z = false;
                }
                WindowManager.LayoutParams layoutParams = ax2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) ax2Var.w.getSystemService("window")).updateViewLayout(ax2Var.y, ax2Var.x);
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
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

    public e21(h21 h21Var, e eVar, Context context, int i, kqb kqbVar) {
        super(3, i, kqbVar, context, eVar);
        this.o1 = h21Var;
    }
}
