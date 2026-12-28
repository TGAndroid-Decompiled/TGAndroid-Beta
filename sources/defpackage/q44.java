package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class q44 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public q44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t54 t54Var = ((u44) obj).J;
                if (motionEvent.getAction() == 0) {
                    t54Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    t54Var.f = false;
                }
                return false;
            case 1:
                t54 t54Var2 = ((h34) obj).K;
                if (motionEvent.getAction() == 0) {
                    t54Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    t54Var2.f = false;
                }
                return false;
            case 2:
                t54 t54Var3 = ((o54) obj).U;
                if (motionEvent.getAction() == 0) {
                    t54Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    t54Var3.f = false;
                }
                return false;
            default:
                ne6 ne6Var = (ne6) obj;
                le6 le6Var = ne6Var.K;
                Handler handler = ne6Var.O;
                zq zqVar = ne6Var.S;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && zqVar != null && zqVar.isShowing() && x >= 0 && x < zqVar.getWidth() && y >= 0 && y < zqVar.getHeight()) {
                    handler.postDelayed(le6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(le6Var);
                }
                return false;
        }
    }
}
