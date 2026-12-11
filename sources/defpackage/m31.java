package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
public final class m31 extends ec9 {
    public final byte n1 = 0;
    public final Object o1;

    public m31(vy2 vy2Var, Context context, int i, ewb ewbVar) {
        super(4, i, ewbVar, context, null);
        this.o1 = vy2Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e41 e41Var;
        switch (this.n1) {
            case 0:
                p31 p31Var = (p31) this.o1;
                if (motionEvent.getAction() == 0) {
                    e41 e41Var2 = p31Var.n;
                    if (e41Var2 != null) {
                        e41Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (e41Var = p31Var.n) != null) {
                    e41Var.i(true);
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
                vy2 vy2Var = (vy2) this.o1;
                if (getReactionsWindow() != null) {
                    z = true;
                } else {
                    z = false;
                }
                WindowManager.LayoutParams layoutParams = vy2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) vy2Var.w.getSystemService("window")).updateViewLayout(vy2Var.y, vy2Var.x);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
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
                e41 e41Var = e41.x;
                if (e41Var != null) {
                    e41Var.i(false);
                }
                ((p31) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 24));
                return;
            default:
                return;
        }
    }

    public m31(p31 p31Var, e eVar, Context context, int i, ewb ewbVar) {
        super(3, i, ewbVar, context, eVar);
        this.o1 = p31Var;
    }
}
