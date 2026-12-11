package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class u34 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public u34(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y44 y44Var = ((y34) obj).G;
                if (motionEvent.getAction() == 0) {
                    y44Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    y44Var.f = false;
                }
                return false;
            case 1:
                y44 y44Var2 = ((m44) obj).H;
                if (motionEvent.getAction() == 0) {
                    y44Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    y44Var2.f = false;
                }
                return false;
            case 2:
                y44 y44Var3 = ((t44) obj).R;
                if (motionEvent.getAction() == 0) {
                    y44Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    y44Var3.f = false;
                }
                return false;
            default:
                kd6 kd6Var = (kd6) obj;
                id6 id6Var = kd6Var.H;
                Handler handler = kd6Var.L;
                mq mqVar = kd6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && mqVar != null && mqVar.isShowing() && x >= 0 && x < mqVar.getWidth() && y >= 0 && y < mqVar.getHeight()) {
                    handler.postDelayed(id6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(id6Var);
                }
                return false;
        }
    }
}
