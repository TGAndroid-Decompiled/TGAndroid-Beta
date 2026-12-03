package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class o34 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public o34(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s44 s44Var = ((s34) obj).G;
                if (motionEvent.getAction() == 0) {
                    s44Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    s44Var.f = false;
                }
                return false;
            case 1:
                s44 s44Var2 = ((g44) obj).H;
                if (motionEvent.getAction() == 0) {
                    s44Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    s44Var2.f = false;
                }
                return false;
            case 2:
                s44 s44Var3 = ((n44) obj).R;
                if (motionEvent.getAction() == 0) {
                    s44Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    s44Var3.f = false;
                }
                return false;
            default:
                rb6 rb6Var = (rb6) obj;
                pb6 pb6Var = rb6Var.H;
                Handler handler = rb6Var.L;
                aq aqVar = rb6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && aqVar != null && aqVar.isShowing() && x >= 0 && x < aqVar.getWidth() && y >= 0 && y < aqVar.getHeight()) {
                    handler.postDelayed(pb6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(pb6Var);
                }
                return false;
        }
    }
}
