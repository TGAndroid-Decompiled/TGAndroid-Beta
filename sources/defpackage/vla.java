package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class vla implements View.OnTouchListener {
    public final byte a;
    public final Rect b;
    public final nma c;

    public vla(nma nmaVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = nmaVar;
                this.b = new Rect();
                return;
            default:
                this.c = nmaVar;
                this.b = new Rect();
                return;
        }
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        nma nmaVar = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                if (motionEvent.getActionMasked() == 0 && (o8Var = nmaVar.A2) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        nmaVar.A2.d(true);
                    }
                }
                return false;
            default:
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = nmaVar.A2) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        nmaVar.A2.d(true);
                    }
                }
                return false;
        }
    }
}
