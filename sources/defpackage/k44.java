package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class k44 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public k44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o54 o54Var = ((o44) obj).G;
                if (motionEvent.getAction() == 0) {
                    o54Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    o54Var.f = false;
                }
                return false;
            case 1:
                o54 o54Var2 = ((c54) obj).H;
                if (motionEvent.getAction() == 0) {
                    o54Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    o54Var2.f = false;
                }
                return false;
            case 2:
                o54 o54Var3 = ((j54) obj).R;
                if (motionEvent.getAction() == 0) {
                    o54Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    o54Var3.f = false;
                }
                return false;
            default:
                ie6 ie6Var = (ie6) obj;
                ge6 ge6Var = ie6Var.H;
                Handler handler = ie6Var.L;
                nq nqVar = ie6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && nqVar != null && nqVar.isShowing() && x >= 0 && x < nqVar.getWidth() && y >= 0 && y < nqVar.getHeight()) {
                    handler.postDelayed(ge6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(ge6Var);
                }
                return false;
        }
    }
}
