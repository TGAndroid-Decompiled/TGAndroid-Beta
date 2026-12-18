package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ez1 extends r12 {
    public final Rect J;
    public final ChatActivityEnterView K;

    public ez1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity, 24);
        this.K = chatActivityEnterView;
        this.J = new Rect();
    }

    @Override
    public final void draw(Canvas canvas) {
        Drawable drawable;
        float f = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.K;
        if (chatActivityEnterView.k0()) {
            if (chatActivityEnterView.s1 == null) {
                Drawable mutate = getResources().getDrawable(2131231509).mutate();
                chatActivityEnterView.s1 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            int measuredWidth = getMeasuredWidth() / 2;
            int measuredHeight = getMeasuredHeight() / 2;
            int M = cm.M(12.0f);
            chatActivityEnterView.s1.setBounds(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
            chatActivityEnterView.s1.draw(canvas);
        } else if (chatActivityEnterView.e1) {
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight2 = getMeasuredHeight();
            Rect rect = this.J;
            rect.set(0, 0, measuredWidth2, measuredHeight2);
            rect.inset(cm.M(7.5f), cm.M(7.5f));
            if (getCurrentState() == p12.b) {
                drawable = chatActivityEnterView.F4;
            } else {
                drawable = chatActivityEnterView.E4;
            }
            drawable.setBounds(rect);
            drawable.draw(canvas);
        } else {
            super.draw(canvas);
        }
    }
}
