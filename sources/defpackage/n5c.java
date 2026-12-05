package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class n5c extends FrameLayout implements evb {
    public final bf0 a;
    public final TextView b;
    public TLRPC.TL_forumTopic c;
    public boolean d;

    public n5c(Context context) {
        super(context);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        tg4.x(textView, lvb.G6, null, 1, 16.0f);
        if (ag6.a0) {
            addView(bf0Var, j0f.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, j0f.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
            return;
        }
        addView(bf0Var, j0f.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
        addView(textView, j0f.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int M = pl.M(56.0f);
            if (ag6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, lvb.j0);
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, lvb.j0);
            }
        }
    }

    public TLRPC.TL_forumTopic getTopic() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
    }

    public void setTopic(TLRPC.TL_forumTopic tL_forumTopic) {
        this.c = tL_forumTopic;
        boolean isEmpty = TextUtils.isEmpty(tL_forumTopic.searchQuery);
        String str = tL_forumTopic.title;
        TextView textView = this.b;
        if (isEmpty) {
            textView.setText(pl.C2(str));
        } else {
            textView.setText(pl.w1(pl.C2(str), tL_forumTopic.searchQuery, null));
        }
        bf0 bf0Var = this.a;
        tr4.q(bf0Var, tL_forumTopic, false, false, null);
        if (bf0Var != null && bf0Var.getImageReceiver() != null && (bf0Var.getImageReceiver().t() instanceof sr4)) {
            ((sr4) bf0Var.getImageReceiver().t()).a(lvb.w0(null, lvb.c9, false));
        }
    }

    @Override
    public final void updateColors() {
        bf0 bf0Var = this.a;
        if (bf0Var != null) {
            try {
                if (bf0Var.getImageReceiver() != null && (bf0Var.getImageReceiver().t() instanceof sr4)) {
                    ((sr4) bf0Var.getImageReceiver().t()).a(lvb.w0(null, lvb.c9, false));
                    bf0Var.invalidate();
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
