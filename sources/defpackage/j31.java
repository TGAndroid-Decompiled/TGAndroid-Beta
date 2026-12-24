package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
public final class j31 extends hf9 {
    public final byte n1 = 1;
    public final Object o1;

    public j31(fz2 fz2Var, Context context, int i, k0c k0cVar) {
        super(4, i, k0cVar, context, null);
        this.o1 = fz2Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        b41 b41Var;
        switch (this.n1) {
            case 0:
                m31 m31Var = (m31) this.o1;
                if (motionEvent.getAction() == 0) {
                    b41 b41Var2 = m31Var.n;
                    if (b41Var2 != null) {
                        b41Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (b41Var = m31Var.n) != null) {
                    b41Var.i(true);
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
                fz2 fz2Var = (fz2) this.o1;
                if (getReactionsWindow() != null) {
                    z = true;
                } else {
                    z = false;
                }
                WindowManager.LayoutParams layoutParams = fz2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) fz2Var.w.getSystemService("window")).updateViewLayout(fz2Var.y, fz2Var.x);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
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
                b41 b41Var = b41.x;
                if (b41Var != null) {
                    b41Var.i(false);
                }
                ((m31) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 24));
                return;
            default:
                return;
        }
    }

    public j31(m31 m31Var, e eVar, Context context, int i, k0c k0cVar) {
        super(3, i, k0cVar, context, eVar);
        this.o1 = m31Var;
    }
}
