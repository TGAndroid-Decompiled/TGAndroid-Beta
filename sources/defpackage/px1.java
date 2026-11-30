package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class px1 implements View.OnTouchListener {
    public final byte a = 2;
    public final Rect b = new Rect();
    public final ap7 c;

    public px1(u98 u98Var) {
        this.c = u98Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        qx1 qx1Var;
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        ap7 ap7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ap7Var;
                if (motionEvent.getActionMasked() == 0 && (qx1Var = chatActivityEnterView.O0) != null && qx1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                    }
                }
                return false;
            case 1:
                u98 u98Var = (u98) ap7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var = u98Var.J) != null && m8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        u98Var.J.d(true);
                    }
                }
                return false;
            default:
                jb8 jb8Var = (jb8) ap7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = jb8Var.n0) != null && m8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        jb8Var.n0.d(true);
                    }
                }
                return false;
        }
    }

    public px1(jb8 jb8Var) {
        this.c = jb8Var;
    }

    public px1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
