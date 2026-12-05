package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class oka implements View.OnTouchListener {
    public final byte a;
    public final Rect b;
    public final fla c;

    public oka(fla flaVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = flaVar;
                this.b = new Rect();
                return;
            default:
                this.c = flaVar;
                this.b = new Rect();
                return;
        }
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        n8 n8Var;
        n8 n8Var2;
        byte b = this.a;
        fla flaVar = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                if (motionEvent.getActionMasked() == 0 && (n8Var = flaVar.A2) != null && n8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        flaVar.A2.d(true);
                    }
                }
                return false;
            default:
                if (motionEvent.getActionMasked() == 0 && (n8Var2 = flaVar.A2) != null && n8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        flaVar.A2.d(true);
                    }
                }
                return false;
        }
    }
}
