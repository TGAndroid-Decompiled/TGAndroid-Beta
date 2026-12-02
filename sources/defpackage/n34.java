package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class n34 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public n34(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r44 r44Var = ((r34) obj).G;
                if (motionEvent.getAction() == 0) {
                    r44Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    r44Var.f = false;
                }
                return false;
            case 1:
                r44 r44Var2 = ((f44) obj).H;
                if (motionEvent.getAction() == 0) {
                    r44Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    r44Var2.f = false;
                }
                return false;
            case 2:
                r44 r44Var3 = ((m44) obj).R;
                if (motionEvent.getAction() == 0) {
                    r44Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    r44Var3.f = false;
                }
                return false;
            default:
                qb6 qb6Var = (qb6) obj;
                ob6 ob6Var = qb6Var.H;
                Handler handler = qb6Var.L;
                zp zpVar = qb6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && zpVar != null && zpVar.isShowing() && x >= 0 && x < zpVar.getWidth() && y >= 0 && y < zpVar.getHeight()) {
                    handler.postDelayed(ob6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(ob6Var);
                }
                return false;
        }
    }
}
