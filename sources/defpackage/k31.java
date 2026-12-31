package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
public final class k31 extends c99 {
    public final byte q1 = 0;
    public final Object r1;

    public k31(zw2 zw2Var, Context context, int i, wue wueVar) {
        super(4, i, wueVar, context, null);
        this.r1 = zw2Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        c41 c41Var;
        switch (this.q1) {
            case 0:
                n31 n31Var = (n31) this.r1;
                if (motionEvent.getAction() == 0) {
                    c41 c41Var2 = n31Var.n;
                    if (c41Var2 != null) {
                        c41Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (c41Var = n31Var.n) != null) {
                    c41Var.i(true);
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
                zw2 zw2Var = (zw2) this.r1;
                if (getReactionsWindow() != null) {
                    z = true;
                } else {
                    z = false;
                }
                WindowManager.LayoutParams layoutParams = zw2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) zw2Var.w.getSystemService("window")).updateViewLayout(zw2Var.y, zw2Var.x);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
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
                c41 c41Var = c41.x;
                if (c41Var != null) {
                    c41Var.i(false);
                }
                ((n31) this.r1).d.getReactionsWindow().c.setOnClickListener(new j1(this, (byte) 25));
                return;
            default:
                return;
        }
    }

    public k31(n31 n31Var, e eVar, Context context, int i, wue wueVar) {
        super(3, i, wueVar, context, eVar);
        this.r1 = n31Var;
    }
}
