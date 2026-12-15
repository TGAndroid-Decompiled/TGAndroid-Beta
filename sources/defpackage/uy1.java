package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class uy1 implements View.OnTouchListener {
    public final byte a = 1;
    public final Rect b = new Rect();
    public final kv7 c;

    public uy1(jg8 jg8Var) {
        this.c = jg8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        vy1 vy1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        kv7 kv7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) kv7Var;
                if (motionEvent.getActionMasked() == 0 && (vy1Var = chatActivityEnterView.O0) != null && vy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                    }
                }
                return false;
            case 1:
                jg8 jg8Var = (jg8) kv7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = jg8Var.L) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        jg8Var.L.d(true);
                    }
                }
                return false;
            default:
                wh8 wh8Var = (wh8) kv7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = wh8Var.n0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        wh8Var.n0.d(true);
                    }
                }
                return false;
        }
    }

    public uy1(wh8 wh8Var) {
        this.c = wh8Var;
    }

    public uy1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
