package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class uy1 implements View.OnTouchListener {
    public final byte a = 2;
    public final Rect b = new Rect();
    public final qv7 c;

    public uy1(pg8 pg8Var) {
        this.c = pg8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        vy1 vy1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        qv7 qv7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) qv7Var;
                if (motionEvent.getActionMasked() == 0 && (vy1Var = chatActivityEnterView.O0) != null && vy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                    }
                }
                return false;
            case 1:
                pg8 pg8Var = (pg8) qv7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = pg8Var.L) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        pg8Var.L.d(true);
                    }
                }
                return false;
            default:
                ci8 ci8Var = (ci8) qv7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = ci8Var.n0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ci8Var.n0.d(true);
                    }
                }
                return false;
        }
    }

    public uy1(ci8 ci8Var) {
        this.c = ci8Var;
    }

    public uy1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
