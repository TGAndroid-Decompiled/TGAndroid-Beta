package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
public final class d31 extends x69 {
    public final byte n1 = 0;
    public final Object o1;

    public d31(xx2 xx2Var, Context context, int i, wqb wqbVar) {
        super(4, i, wqbVar, context, null);
        this.o1 = xx2Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        v31 v31Var;
        switch (this.n1) {
            case 0:
                g31 g31Var = (g31) this.o1;
                if (motionEvent.getAction() == 0) {
                    v31 v31Var2 = g31Var.n;
                    if (v31Var2 != null) {
                        v31Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (v31Var = g31Var.n) != null) {
                    v31Var.i(true);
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
                xx2 xx2Var = (xx2) this.o1;
                if (getReactionsWindow() != null) {
                    z = true;
                } else {
                    z = false;
                }
                WindowManager.LayoutParams layoutParams = xx2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) xx2Var.w.getSystemService("window")).updateViewLayout(xx2Var.y, xx2Var.x);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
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
                v31 v31Var = v31.x;
                if (v31Var != null) {
                    v31Var.i(false);
                }
                ((g31) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 24));
                return;
            default:
                return;
        }
    }

    public d31(g31 g31Var, e eVar, Context context, int i, wqb wqbVar) {
        super(3, i, wqbVar, context, eVar);
        this.o1 = g31Var;
    }
}
