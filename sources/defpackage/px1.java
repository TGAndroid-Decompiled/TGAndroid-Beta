package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class px1 implements View.OnTouchListener {
    public final byte a = 1;
    public final Rect b = new Rect();
    public final hq7 c;

    public px1(bb8 bb8Var) {
        this.c = bb8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        qx1 qx1Var;
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        hq7 hq7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) hq7Var;
                if (motionEvent.getActionMasked() == 0 && (qx1Var = chatActivityEnterView.O0) != null && qx1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                    }
                }
                return false;
            case 1:
                bb8 bb8Var = (bb8) hq7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var = bb8Var.L) != null && m8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        bb8Var.L.d(true);
                    }
                }
                return false;
            default:
                qc8 qc8Var = (qc8) hq7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = qc8Var.n0) != null && m8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        qc8Var.n0.d(true);
                    }
                }
                return false;
        }
    }

    public px1(qc8 qc8Var) {
        this.c = qc8Var;
    }

    public px1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
