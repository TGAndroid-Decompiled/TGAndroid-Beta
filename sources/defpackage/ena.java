package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class ena implements View.OnTouchListener {
    public final byte a;
    public final Rect b;
    public final wna c;

    public ena(wna wnaVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = wnaVar;
                this.b = new Rect();
                return;
            default:
                this.c = wnaVar;
                this.b = new Rect();
                return;
        }
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        wna wnaVar = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                if (motionEvent.getActionMasked() == 0 && (o8Var = wnaVar.A2) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        wnaVar.A2.d(true);
                    }
                }
                return false;
            default:
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = wnaVar.A2) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        wnaVar.A2.d(true);
                    }
                }
                return false;
        }
    }
}
