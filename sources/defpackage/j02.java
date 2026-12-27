package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class j02 implements View.OnTouchListener {
    public final byte a = 2;
    public final Rect b = new Rect();
    public final a38 c;

    public j02(no8 no8Var) {
        this.c = no8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        k02 k02Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        a38 a38Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) a38Var;
                if (motionEvent.getActionMasked() == 0 && (k02Var = chatActivityEnterView.R0) != null && k02Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.R0.dismiss();
                    }
                }
                return false;
            case 1:
                no8 no8Var = (no8) a38Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = no8Var.O) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        no8Var.O.d(true);
                    }
                }
                return false;
            default:
                bq8 bq8Var = (bq8) a38Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = bq8Var.q0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        bq8Var.q0.d(true);
                    }
                }
                return false;
        }
    }

    public j02(bq8 bq8Var) {
        this.c = bq8Var;
    }

    public j02(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
