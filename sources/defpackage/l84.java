package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class l84 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public l84(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p94 p94Var = ((p84) obj).J;
                if (motionEvent.getAction() == 0) {
                    p94Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    p94Var.f = false;
                }
                return false;
            case 1:
                p94 p94Var2 = ((d94) obj).K;
                if (motionEvent.getAction() == 0) {
                    p94Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    p94Var2.f = false;
                }
                return false;
            case 2:
                p94 p94Var3 = ((k94) obj).U;
                if (motionEvent.getAction() == 0) {
                    p94Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    p94Var3.f = false;
                }
                return false;
            default:
                yk6 yk6Var = (yk6) obj;
                wk6 wk6Var = yk6Var.K;
                Handler handler = yk6Var.O;
                or orVar = yk6Var.S;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && orVar != null && orVar.isShowing() && x >= 0 && x < orVar.getWidth() && y >= 0 && y < orVar.getHeight()) {
                    handler.postDelayed(wk6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(wk6Var);
                }
                return false;
        }
    }
}
