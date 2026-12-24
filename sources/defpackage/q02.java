package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class q02 implements View.OnTouchListener {
    public final byte a = 2;
    public final Rect b = new Rect();
    public final f38 c;

    public q02(ro8 ro8Var) {
        this.c = ro8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        r02 r02Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        f38 f38Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) f38Var;
                if (motionEvent.getActionMasked() == 0 && (r02Var = chatActivityEnterView.R0) != null && r02Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.R0.dismiss();
                    }
                }
                return false;
            case 1:
                ro8 ro8Var = (ro8) f38Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = ro8Var.O) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ro8Var.O.d(true);
                    }
                }
                return false;
            default:
                gq8 gq8Var = (gq8) f38Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = gq8Var.q0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        gq8Var.q0.d(true);
                    }
                }
                return false;
        }
    }

    public q02(gq8 gq8Var) {
        this.c = gq8Var;
    }

    public q02(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
