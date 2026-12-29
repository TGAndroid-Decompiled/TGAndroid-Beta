package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class r44 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public r44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                u54 u54Var = ((v44) obj).J;
                if (motionEvent.getAction() == 0) {
                    u54Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    u54Var.f = false;
                }
                return false;
            case 1:
                u54 u54Var2 = ((i34) obj).K;
                if (motionEvent.getAction() == 0) {
                    u54Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    u54Var2.f = false;
                }
                return false;
            case 2:
                u54 u54Var3 = ((p54) obj).U;
                if (motionEvent.getAction() == 0) {
                    u54Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    u54Var3.f = false;
                }
                return false;
            default:
                re6 re6Var = (re6) obj;
                pe6 pe6Var = re6Var.K;
                Handler handler = re6Var.O;
                zq zqVar = re6Var.S;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && zqVar != null && zqVar.isShowing() && x >= 0 && x < zqVar.getWidth() && y >= 0 && y < zqVar.getHeight()) {
                    handler.postDelayed(pe6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(pe6Var);
                }
                return false;
        }
    }
}
