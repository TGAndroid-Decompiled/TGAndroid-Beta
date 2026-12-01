package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
public final class p21 extends a99 {
    public final byte n1 = 0;
    public final Object o1;

    public p21(vx2 vx2Var, Context context, int i, atb atbVar) {
        super(4, i, atbVar, context, null);
        this.o1 = vx2Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        h31 h31Var;
        switch (this.n1) {
            case 0:
                s21 s21Var = (s21) this.o1;
                if (motionEvent.getAction() == 0) {
                    h31 h31Var2 = s21Var.n;
                    if (h31Var2 != null) {
                        h31Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (h31Var = s21Var.n) != null) {
                    h31Var.i(true);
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
                vx2 vx2Var = (vx2) this.o1;
                if (getReactionsWindow() != null) {
                    z = true;
                } else {
                    z = false;
                }
                WindowManager.LayoutParams layoutParams = vx2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) vx2Var.w.getSystemService("window")).updateViewLayout(vx2Var.y, vx2Var.x);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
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
                h31 h31Var = h31.x;
                if (h31Var != null) {
                    h31Var.i(false);
                }
                ((s21) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 23));
                return;
            default:
                return;
        }
    }

    public p21(s21 s21Var, e eVar, Context context, int i, atb atbVar) {
        super(3, i, atbVar, context, eVar);
        this.o1 = s21Var;
    }
}
