package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class b3c extends FrameLayout implements ssb {
    public final ne0 a;
    public final TextView b;
    public TLRPC.TL_forumTopic c;
    public boolean d;

    public b3c(Context context) {
        super(context);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        nf4.x(textView, zsb.G6, null, 1, 16.0f);
        if (ue6.a0) {
            addView(ne0Var, rxe.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, rxe.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
            return;
        }
        addView(ne0Var, rxe.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
        addView(textView, rxe.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int M = gl.M(56.0f);
            if (ue6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, zsb.j0);
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, zsb.j0);
            }
        }
    }

    public TLRPC.TL_forumTopic getTopic() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }

    public void setTopic(TLRPC.TL_forumTopic tL_forumTopic) {
        this.c = tL_forumTopic;
        boolean isEmpty = TextUtils.isEmpty(tL_forumTopic.searchQuery);
        String str = tL_forumTopic.title;
        TextView textView = this.b;
        if (isEmpty) {
            textView.setText(gl.B2(str));
        } else {
            textView.setText(gl.v1(gl.B2(str), tL_forumTopic.searchQuery, null));
        }
        ne0 ne0Var = this.a;
        qq4.q(ne0Var, tL_forumTopic, false, false, null);
        if (ne0Var != null && ne0Var.getImageReceiver() != null && (ne0Var.getImageReceiver().t() instanceof pq4)) {
            ((pq4) ne0Var.getImageReceiver().t()).a(zsb.w0(null, zsb.c9, false));
        }
    }

    @Override
    public final void updateColors() {
        ne0 ne0Var = this.a;
        if (ne0Var != null) {
            try {
                if (ne0Var.getImageReceiver() != null && (ne0Var.getImageReceiver().t() instanceof pq4)) {
                    ((pq4) ne0Var.getImageReceiver().t()).a(zsb.w0(null, zsb.c9, false));
                    ne0Var.invalidate();
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
