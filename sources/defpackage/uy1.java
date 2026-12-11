package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class uy1 implements View.OnTouchListener {
    public final byte a = 1;
    public final Rect b = new Rect();
    public final nu7 c;

    public uy1(hf8 hf8Var) {
        this.c = hf8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        vy1 vy1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        nu7 nu7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) nu7Var;
                if (motionEvent.getActionMasked() == 0 && (vy1Var = chatActivityEnterView.O0) != null && vy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                    }
                }
                return false;
            case 1:
                hf8 hf8Var = (hf8) nu7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = hf8Var.L) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        hf8Var.L.d(true);
                    }
                }
                return false;
            default:
                vg8 vg8Var = (vg8) nu7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = vg8Var.n0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        vg8Var.n0.d(true);
                    }
                }
                return false;
        }
    }

    public uy1(vg8 vg8Var) {
        this.c = vg8Var;
    }

    public uy1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
