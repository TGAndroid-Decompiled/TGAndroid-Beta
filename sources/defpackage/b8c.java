package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class b8c extends FrameLayout implements oxb {
    public final mf0 a;
    public final TextView b;
    public TLRPC.TL_forumTopic c;
    public boolean d;

    public b8c(Context context) {
        super(context);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        zu2.s(textView, vxb.A6, null, 1, 16.0f);
        if (fi6.a0) {
            addView(mf0Var, x2f.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, x2f.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
            return;
        }
        addView(mf0Var, x2f.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
        addView(textView, x2f.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int M = bm.M(56.0f);
            if (fi6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, vxb.h0);
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, vxb.h0);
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
        mf0 mf0Var = this.a;
        ms4.p(mf0Var, tL_forumTopic, false, false, null);
        if (mf0Var != null && mf0Var.getImageReceiver() != null && (mf0Var.getImageReceiver().t() instanceof ls4)) {
            ((ls4) mf0Var.getImageReceiver().t()).a(vxb.v0(null, vxb.W8, false));
        }
    }

    @Override
    public final void updateColors() {
        mf0 mf0Var = this.a;
        if (mf0Var != null) {
            try {
                if (mf0Var.getImageReceiver() != null && (mf0Var.getImageReceiver().t() instanceof ls4)) {
                    ((ls4) mf0Var.getImageReceiver().t()).a(vxb.v0(null, vxb.W8, false));
                    mf0Var.invalidate();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
