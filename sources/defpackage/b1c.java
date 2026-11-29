package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class b1c extends FrameLayout implements tqb {
    public final df0 a;
    public final TextView b;
    public TLRPC.TL_forumTopic c;
    public boolean d;

    public b1c(Context context) {
        super(context);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        te4.w(textView, brb.G6, null, 1, 16.0f);
        if (nd6.a0) {
            addView(df0Var, dve.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, dve.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
            return;
        }
        addView(df0Var, dve.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
        addView(textView, dve.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int L = hm.L(56.0f);
            if (nd6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - L, getMeasuredHeight() - 1, brb.j0);
            } else {
                canvas.drawLine(L, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, brb.j0);
            }
        }
    }

    public TLRPC.TL_forumTopic getTopic() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
    }

    public void setTopic(TLRPC.TL_forumTopic tL_forumTopic) {
        this.c = tL_forumTopic;
        boolean isEmpty = TextUtils.isEmpty(tL_forumTopic.searchQuery);
        String str = tL_forumTopic.title;
        TextView textView = this.b;
        if (isEmpty) {
            textView.setText(hm.A2(str));
        } else {
            textView.setText(hm.u1(hm.A2(str), tL_forumTopic.searchQuery, null));
        }
        df0 df0Var = this.a;
        up4.q(df0Var, tL_forumTopic, false, false, null);
        if (df0Var != null && df0Var.getImageReceiver() != null && (df0Var.getImageReceiver().t() instanceof tp4)) {
            ((tp4) df0Var.getImageReceiver().t()).a(brb.w0(null, brb.c9, false));
        }
    }

    @Override
    public final void updateColors() {
        df0 df0Var = this.a;
        if (df0Var != null) {
            try {
                if (df0Var.getImageReceiver() != null && (df0Var.getImageReceiver().t() instanceof tp4)) {
                    ((tp4) df0Var.getImageReceiver().t()).a(brb.w0(null, brb.c9, false));
                    df0Var.invalidate();
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
