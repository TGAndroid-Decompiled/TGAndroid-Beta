package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ny1 implements View.OnTouchListener {
    public final byte a = 1;
    public final Rect b = new Rect();
    public final kp7 c;

    public ny1(fa8 fa8Var) {
        this.c = fa8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        oy1 oy1Var;
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        kp7 kp7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) kp7Var;
                if (motionEvent.getActionMasked() == 0 && (oy1Var = chatActivityEnterView.O0) != null && oy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                    }
                }
                return false;
            case 1:
                fa8 fa8Var = (fa8) kp7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var = fa8Var.L) != null && m8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        fa8Var.L.d(true);
                    }
                }
                return false;
            default:
                sb8 sb8Var = (sb8) kp7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = sb8Var.n0) != null && m8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        sb8Var.n0.d(true);
                    }
                }
                return false;
        }
    }

    public ny1(sb8 sb8Var) {
        this.c = sb8Var;
    }

    public ny1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
