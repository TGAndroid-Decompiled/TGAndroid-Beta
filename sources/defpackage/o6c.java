package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class o6c extends FrameLayout implements fwb {
    public final lf0 a;
    public final TextView b;
    public TLRPC.TL_forumTopic c;
    public boolean d;

    public o6c(Context context) {
        super(context);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        bh4.w(textView, nwb.G6, null, 1, 16.0f);
        if (kh6.a0) {
            addView(lf0Var, k1f.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, k1f.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
            return;
        }
        addView(lf0Var, k1f.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
        addView(textView, k1f.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int M = bm.M(56.0f);
            if (kh6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, nwb.j0);
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, nwb.j0);
            }
        }
    }

    public TLRPC.TL_forumTopic getTopic() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    public void setTopic(TLRPC.TL_forumTopic tL_forumTopic) {
        this.c = tL_forumTopic;
        boolean isEmpty = TextUtils.isEmpty(tL_forumTopic.searchQuery);
        String str = tL_forumTopic.title;
        TextView textView = this.b;
        if (isEmpty) {
            textView.setText(bm.D2(str));
        } else {
            textView.setText(bm.x1(bm.D2(str), tL_forumTopic.searchQuery, null));
        }
        lf0 lf0Var = this.a;
        bs4.q(lf0Var, tL_forumTopic, false, false, null);
        if (lf0Var != null && lf0Var.getImageReceiver() != null && (lf0Var.getImageReceiver().t() instanceof as4)) {
            ((as4) lf0Var.getImageReceiver().t()).a(nwb.x0(null, nwb.c9, false));
        }
    }

    @Override
    public final void updateColors() {
        lf0 lf0Var = this.a;
        if (lf0Var != null) {
            try {
                if (lf0Var.getImageReceiver() != null && (lf0Var.getImageReceiver().t() instanceof as4)) {
                    ((as4) lf0Var.getImageReceiver().t()).a(nwb.x0(null, nwb.c9, false));
                    lf0Var.invalidate();
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
