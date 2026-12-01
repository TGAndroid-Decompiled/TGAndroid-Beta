package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class s24 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public s24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                w34 w34Var = ((w24) obj).G;
                if (motionEvent.getAction() == 0) {
                    w34Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    w34Var.f = false;
                }
                return false;
            case 1:
                w34 w34Var2 = ((k34) obj).H;
                if (motionEvent.getAction() == 0) {
                    w34Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    w34Var2.f = false;
                }
                return false;
            case 2:
                w34 w34Var3 = ((r34) obj).R;
                if (motionEvent.getAction() == 0) {
                    w34Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    w34Var3.f = false;
                }
                return false;
            default:
                wa6 wa6Var = (wa6) obj;
                ua6 ua6Var = wa6Var.H;
                Handler handler = wa6Var.L;
                mp mpVar = wa6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && mpVar != null && mpVar.isShowing() && x >= 0 && x < mpVar.getWidth() && y >= 0 && y < mpVar.getHeight()) {
                    handler.postDelayed(ua6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(ua6Var);
                }
                return false;
        }
    }
}
