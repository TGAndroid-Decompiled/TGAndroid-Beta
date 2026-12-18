package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class e74 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public e74(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                i84 i84Var = ((i74) obj).J;
                if (motionEvent.getAction() == 0) {
                    i84Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    i84Var.f = false;
                }
                return false;
            case 1:
                i84 i84Var2 = ((w74) obj).K;
                if (motionEvent.getAction() == 0) {
                    i84Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    i84Var2.f = false;
                }
                return false;
            case 2:
                i84 i84Var3 = ((d84) obj).U;
                if (motionEvent.getAction() == 0) {
                    i84Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    i84Var3.f = false;
                }
                return false;
            default:
                pj6 pj6Var = (pj6) obj;
                nj6 nj6Var = pj6Var.K;
                Handler handler = pj6Var.O;
                oq oqVar = pj6Var.S;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && oqVar != null && oqVar.isShowing() && x >= 0 && x < oqVar.getWidth() && y >= 0 && y < oqVar.getHeight()) {
                    handler.postDelayed(nj6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(nj6Var);
                }
                return false;
        }
    }
}
