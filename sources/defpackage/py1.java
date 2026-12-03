package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class py1 implements View.OnTouchListener {
    public final byte a = 2;
    public final Rect b = new Rect();
    public final as7 c;

    public py1(wc8 wc8Var) {
        this.c = wc8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        qy1 qy1Var;
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        as7 as7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) as7Var;
                if (motionEvent.getActionMasked() == 0 && (qy1Var = chatActivityEnterView.O0) != null && qy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                    }
                }
                return false;
            case 1:
                wc8 wc8Var = (wc8) as7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var = wc8Var.L) != null && m8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        wc8Var.L.d(true);
                    }
                }
                return false;
            default:
                ke8 ke8Var = (ke8) as7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = ke8Var.n0) != null && m8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ke8Var.n0.d(true);
                    }
                }
                return false;
        }
    }

    public py1(ke8 ke8Var) {
        this.c = ke8Var;
    }

    public py1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
