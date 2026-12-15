package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class l44 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public l44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p54 p54Var = ((p44) obj).G;
                if (motionEvent.getAction() == 0) {
                    p54Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    p54Var.f = false;
                }
                return false;
            case 1:
                p54 p54Var2 = ((d54) obj).H;
                if (motionEvent.getAction() == 0) {
                    p54Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    p54Var2.f = false;
                }
                return false;
            case 2:
                p54 p54Var3 = ((k54) obj).R;
                if (motionEvent.getAction() == 0) {
                    p54Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    p54Var3.f = false;
                }
                return false;
            default:
                je6 je6Var = (je6) obj;
                he6 he6Var = je6Var.H;
                Handler handler = je6Var.L;
                nq nqVar = je6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && nqVar != null && nqVar.isShowing() && x >= 0 && x < nqVar.getWidth() && y >= 0 && y < nqVar.getHeight()) {
                    handler.postDelayed(he6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(he6Var);
                }
                return false;
        }
    }
}
