package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class s34 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public s34(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                w44 w44Var = ((w34) obj).G;
                if (motionEvent.getAction() == 0) {
                    w44Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    w44Var.f = false;
                }
                return false;
            case 1:
                w44 w44Var2 = ((k44) obj).H;
                if (motionEvent.getAction() == 0) {
                    w44Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    w44Var2.f = false;
                }
                return false;
            case 2:
                w44 w44Var3 = ((r44) obj).R;
                if (motionEvent.getAction() == 0) {
                    w44Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    w44Var3.f = false;
                }
                return false;
            default:
                gc6 gc6Var = (gc6) obj;
                ec6 ec6Var = gc6Var.H;
                Handler handler = gc6Var.L;
                fq fqVar = gc6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && fqVar != null && fqVar.isShowing() && x >= 0 && x < fqVar.getWidth() && y >= 0 && y < fqVar.getHeight()) {
                    handler.postDelayed(ec6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(ec6Var);
                }
                return false;
        }
    }
}
