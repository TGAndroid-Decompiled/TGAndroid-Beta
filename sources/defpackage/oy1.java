package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class oy1 implements View.OnTouchListener {
    public final byte a = 2;
    public final Rect b = new Rect();
    public final zr7 c;

    public oy1(vc8 vc8Var) {
        this.c = vc8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        py1 py1Var;
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        zr7 zr7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) zr7Var;
                if (motionEvent.getActionMasked() == 0 && (py1Var = chatActivityEnterView.O0) != null && py1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                    }
                }
                return false;
            case 1:
                vc8 vc8Var = (vc8) zr7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var = vc8Var.L) != null && m8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        vc8Var.L.d(true);
                    }
                }
                return false;
            default:
                je8 je8Var = (je8) zr7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = je8Var.n0) != null && m8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        je8Var.n0.d(true);
                    }
                }
                return false;
        }
    }

    public oy1(je8 je8Var) {
        this.c = je8Var;
    }

    public oy1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
