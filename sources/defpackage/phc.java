package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class phc extends FrameLayout implements w6c {
    public final yg0 a;
    public final TextView b;
    public TLRPC.TL_forumTopic c;
    public boolean d;

    public phc(Context context) {
        super(context);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        pl4.w(textView, d7c.A6, null, 1, 16.0f);
        if (uo6.a0) {
            addView(yg0Var, eff.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, eff.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
            return;
        }
        addView(yg0Var, eff.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
        addView(textView, eff.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int M = cn.M(56.0f);
            if (uo6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, d7c.h0);
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, d7c.h0);
            }
        }
    }

    public TLRPC.TL_forumTopic getTopic() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
    }

    public void setTopic(TLRPC.TL_forumTopic tL_forumTopic) {
        this.c = tL_forumTopic;
        boolean isEmpty = TextUtils.isEmpty(tL_forumTopic.searchQuery);
        String str = tL_forumTopic.title;
        TextView textView = this.b;
        if (isEmpty) {
            textView.setText(cn.E2(str));
        } else {
            textView.setText(cn.y1(cn.E2(str), tL_forumTopic.searchQuery, null));
        }
        yg0 yg0Var = this.a;
        nx4.p(yg0Var, tL_forumTopic, false, false, null);
        if (yg0Var != null && yg0Var.getImageReceiver() != null && (yg0Var.getImageReceiver().s() instanceof mx4)) {
            ((mx4) yg0Var.getImageReceiver().s()).a(d7c.v0(null, d7c.W8, false));
        }
    }

    @Override
    public final void updateColors() {
        yg0 yg0Var = this.a;
        if (yg0Var != null) {
            try {
                if (yg0Var.getImageReceiver() != null && (yg0Var.getImageReceiver().s() instanceof mx4)) {
                    ((mx4) yg0Var.getImageReceiver().s()).a(d7c.v0(null, d7c.W8, false));
                    yg0Var.invalidate();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
