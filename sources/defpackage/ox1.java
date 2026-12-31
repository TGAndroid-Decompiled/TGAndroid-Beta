package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ox1 implements View.OnTouchListener {
    public final byte a = 1;
    public final Rect b = new Rect();
    public final ss7 c;

    public ox1(ad8 ad8Var) {
        this.c = ad8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        px1 px1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        ss7 ss7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ss7Var;
                if (motionEvent.getActionMasked() == 0 && (px1Var = chatActivityEnterView.R0) != null && px1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.R0.dismiss();
                    }
                }
                return false;
            case 1:
                ad8 ad8Var = (ad8) ss7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = ad8Var.O) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ad8Var.O.d(true);
                    }
                }
                return false;
            default:
                pe8 pe8Var = (pe8) ss7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = pe8Var.q0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        pe8Var.q0.d(true);
                    }
                }
                return false;
        }
    }

    public ox1(pe8 pe8Var) {
        this.c = pe8Var;
    }

    public ox1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
