package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ny1 implements View.OnTouchListener {
    public final byte a = 1;
    public final Rect b = new Rect();
    public final tw7 c;

    public ny1(ei8 ei8Var) {
        this.c = ei8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        oy1 oy1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        tw7 tw7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) tw7Var;
                if (motionEvent.getActionMasked() == 0 && (oy1Var = chatActivityEnterView.O0) != null && oy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                    }
                }
                return false;
            case 1:
                ei8 ei8Var = (ei8) tw7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = ei8Var.L) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ei8Var.L.d(true);
                    }
                }
                return false;
            default:
                rj8 rj8Var = (rj8) tw7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = rj8Var.n0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        rj8Var.n0.d(true);
                    }
                }
                return false;
        }
    }

    public ny1(rj8 rj8Var) {
        this.c = rj8Var;
    }

    public ny1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
