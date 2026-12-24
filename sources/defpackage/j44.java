package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class j44 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public j44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                n54 n54Var = ((n44) obj).G;
                if (motionEvent.getAction() == 0) {
                    n54Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    n54Var.f = false;
                }
                return false;
            case 1:
                n54 n54Var2 = ((b54) obj).H;
                if (motionEvent.getAction() == 0) {
                    n54Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    n54Var2.f = false;
                }
                return false;
            case 2:
                n54 n54Var3 = ((i54) obj).R;
                if (motionEvent.getAction() == 0) {
                    n54Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    n54Var3.f = false;
                }
                return false;
            default:
                xe6 xe6Var = (xe6) obj;
                ve6 ve6Var = xe6Var.H;
                Handler handler = xe6Var.L;
                nq nqVar = xe6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && nqVar != null && nqVar.isShowing() && x >= 0 && x < nqVar.getWidth() && y >= 0 && y < nqVar.getHeight()) {
                    handler.postDelayed(ve6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(ve6Var);
                }
                return false;
        }
    }
}
