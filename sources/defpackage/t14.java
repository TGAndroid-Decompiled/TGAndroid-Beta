package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class t14 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public t14(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                x24 x24Var = ((x14) obj).G;
                if (motionEvent.getAction() == 0) {
                    x24Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    x24Var.f = false;
                }
                return false;
            case 1:
                x24 x24Var2 = ((l24) obj).H;
                if (motionEvent.getAction() == 0) {
                    x24Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    x24Var2.f = false;
                }
                return false;
            case 2:
                x24 x24Var3 = ((s24) obj).R;
                if (motionEvent.getAction() == 0) {
                    x24Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    x24Var3.f = false;
                }
                return false;
            default:
                v86 v86Var = (v86) obj;
                t86 t86Var = v86Var.H;
                Handler handler = v86Var.L;
                np npVar = v86Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && npVar != null && npVar.isShowing() && x >= 0 && x < npVar.getWidth() && y >= 0 && y < npVar.getHeight()) {
                    handler.postDelayed(t86Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(t86Var);
                }
                return false;
        }
    }
}
