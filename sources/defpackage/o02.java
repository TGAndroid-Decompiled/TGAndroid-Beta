package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class o02 implements View.OnTouchListener {
    public final byte a = 2;
    public final Rect b = new Rect();
    public final r28 c;

    public o02(rn8 rn8Var) {
        this.c = rn8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        p02 p02Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        r28 r28Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) r28Var;
                if (motionEvent.getActionMasked() == 0 && (p02Var = chatActivityEnterView.R0) != null && p02Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.R0.dismiss();
                    }
                }
                return false;
            case 1:
                rn8 rn8Var = (rn8) r28Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = rn8Var.O) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        rn8Var.O.d(true);
                    }
                }
                return false;
            default:
                gp8 gp8Var = (gp8) r28Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = gp8Var.q0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        gp8Var.q0.d(true);
                    }
                }
                return false;
        }
    }

    public o02(gp8 gp8Var) {
        this.c = gp8Var;
    }

    public o02(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
