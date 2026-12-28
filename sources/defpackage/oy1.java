package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class oy1 implements View.OnTouchListener {
    public final byte a = 1;
    public final Rect b = new Rect();
    public final uv7 c;

    public oy1(eg8 eg8Var) {
        this.c = eg8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        py1 py1Var;
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        uv7 uv7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) uv7Var;
                if (motionEvent.getActionMasked() == 0 && (py1Var = chatActivityEnterView.R0) != null && py1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.R0.dismiss();
                    }
                }
                return false;
            case 1:
                eg8 eg8Var = (eg8) uv7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var = eg8Var.O) != null && m8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        eg8Var.O.d(true);
                    }
                }
                return false;
            default:
                sh8 sh8Var = (sh8) uv7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = sh8Var.q0) != null && m8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        sh8Var.q0.d(true);
                    }
                }
                return false;
        }
    }

    public oy1(sh8 sh8Var) {
        this.c = sh8Var;
    }

    public oy1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
