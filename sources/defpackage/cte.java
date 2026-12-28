package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class cte extends FrameLayout implements tie {
    public final cg0 a;
    public final TextView b;
    public TLRPC.TL_forumTopic c;
    public boolean d;

    public cte(Context context) {
        super(context);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        rh4.w(textView, aje.A6, null, 1, 16.0f);
        if (ki6.a0) {
            addView(cg0Var, nqh.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, nqh.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
            return;
        }
        addView(cg0Var, nqh.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
        addView(textView, nqh.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int M = nm.M(56.0f);
            if (ki6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, aje.h0);
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, aje.h0);
            }
        }
    }

    public TLRPC.TL_forumTopic getTopic() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
    }

    public void setTopic(TLRPC.TL_forumTopic tL_forumTopic) {
        this.c = tL_forumTopic;
        boolean isEmpty = TextUtils.isEmpty(tL_forumTopic.searchQuery);
        String str = tL_forumTopic.title;
        TextView textView = this.b;
        if (isEmpty) {
            textView.setText(nm.E2(str));
        } else {
            textView.setText(nm.y1(nm.E2(str), tL_forumTopic.searchQuery, null));
        }
        cg0 cg0Var = this.a;
        kt4.p(cg0Var, tL_forumTopic, false, false, null);
        if (cg0Var != null && cg0Var.getImageReceiver() != null && (cg0Var.getImageReceiver().s() instanceof jt4)) {
            ((jt4) cg0Var.getImageReceiver().s()).a(aje.v0(null, aje.W8, false));
        }
    }

    @Override
    public final void updateColors() {
        cg0 cg0Var = this.a;
        if (cg0Var != null) {
            try {
                if (cg0Var.getImageReceiver() != null && (cg0Var.getImageReceiver().s() instanceof jt4)) {
                    ((jt4) cg0Var.getImageReceiver().s()).a(aje.v0(null, aje.W8, false));
                    cg0Var.invalidate();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
