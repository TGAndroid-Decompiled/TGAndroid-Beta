package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class by1 implements View.OnTouchListener {
    public final byte a = 1;
    public final Rect b = new Rect();
    public final gr7 c;

    public by1(cc8 cc8Var) {
        this.c = cc8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        cy1 cy1Var;
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        gr7 gr7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) gr7Var;
                if (motionEvent.getActionMasked() == 0 && (cy1Var = chatActivityEnterView.O0) != null && cy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                    }
                }
                return false;
            case 1:
                cc8 cc8Var = (cc8) gr7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var = cc8Var.L) != null && m8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        cc8Var.L.d(true);
                    }
                }
                return false;
            default:
                qd8 qd8Var = (qd8) gr7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = qd8Var.n0) != null && m8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        qd8Var.n0.d(true);
                    }
                }
                return false;
        }
    }

    public by1(qd8 qd8Var) {
        this.c = qd8Var;
    }

    public by1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
