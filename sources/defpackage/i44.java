package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class i44 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public i44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                m54 m54Var = ((m44) obj).G;
                if (motionEvent.getAction() == 0) {
                    m54Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    m54Var.f = false;
                }
                return false;
            case 1:
                m54 m54Var2 = ((a54) obj).H;
                if (motionEvent.getAction() == 0) {
                    m54Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    m54Var2.f = false;
                }
                return false;
            case 2:
                m54 m54Var3 = ((h54) obj).R;
                if (motionEvent.getAction() == 0) {
                    m54Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    m54Var3.f = false;
                }
                return false;
            default:
                ge6 ge6Var = (ge6) obj;
                ee6 ee6Var = ge6Var.H;
                Handler handler = ge6Var.L;
                nq nqVar = ge6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && nqVar != null && nqVar.isShowing() && x >= 0 && x < nqVar.getWidth() && y >= 0 && y < nqVar.getHeight()) {
                    handler.postDelayed(ee6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(ee6Var);
                }
                return false;
        }
    }
}
