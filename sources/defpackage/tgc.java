package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class tgc extends FrameLayout implements c6c {
    public final xf0 a;
    public final TextView b;
    public TLRPC.TL_forumTopic c;
    public boolean d;

    public tgc(Context context) {
        super(context);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        nk4.w(textView, j6c.A6, null, 1, 16.0f);
        if (on6.a0) {
            addView(xf0Var, zdf.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, zdf.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
            return;
        }
        addView(xf0Var, zdf.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
        addView(textView, zdf.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int M = cm.M(56.0f);
            if (on6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, j6c.h0);
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, j6c.h0);
            }
        }
    }

    public TLRPC.TL_forumTopic getTopic() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
    }

    public void setTopic(TLRPC.TL_forumTopic tL_forumTopic) {
        this.c = tL_forumTopic;
        boolean isEmpty = TextUtils.isEmpty(tL_forumTopic.searchQuery);
        String str = tL_forumTopic.title;
        TextView textView = this.b;
        if (isEmpty) {
            textView.setText(cm.D2(str));
        } else {
            textView.setText(cm.x1(cm.D2(str), tL_forumTopic.searchQuery, null));
        }
        xf0 xf0Var = this.a;
        lw4.p(xf0Var, tL_forumTopic, false, false, null);
        if (xf0Var != null && xf0Var.getImageReceiver() != null && (xf0Var.getImageReceiver().s() instanceof kw4)) {
            ((kw4) xf0Var.getImageReceiver().s()).a(j6c.v0(null, j6c.W8, false));
        }
    }

    @Override
    public final void updateColors() {
        xf0 xf0Var = this.a;
        if (xf0Var != null) {
            try {
                if (xf0Var.getImageReceiver() != null && (xf0Var.getImageReceiver().s() instanceof kw4)) {
                    ((kw4) xf0Var.getImageReceiver().s()).a(j6c.v0(null, j6c.W8, false));
                    xf0Var.invalidate();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
