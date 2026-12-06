package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class u5c extends FrameLayout implements kvb {
    public final gf0 a;
    public final TextView b;
    public TLRPC.TL_forumTopic c;
    public boolean d;

    public u5c(Context context) {
        super(context);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        xg4.w(textView, svb.G6, null, 1, 16.0f);
        if (fg6.a0) {
            addView(gf0Var, n0f.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, n0f.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
            return;
        }
        addView(gf0Var, n0f.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
        addView(textView, n0f.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int M = ul.M(56.0f);
            if (fg6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, svb.j0);
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, svb.j0);
            }
        }
    }

    public TLRPC.TL_forumTopic getTopic() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
    }

    public void setTopic(TLRPC.TL_forumTopic tL_forumTopic) {
        this.c = tL_forumTopic;
        boolean isEmpty = TextUtils.isEmpty(tL_forumTopic.searchQuery);
        String str = tL_forumTopic.title;
        TextView textView = this.b;
        if (isEmpty) {
            textView.setText(ul.C2(str));
        } else {
            textView.setText(ul.w1(ul.C2(str), tL_forumTopic.searchQuery, null));
        }
        gf0 gf0Var = this.a;
        vr4.q(gf0Var, tL_forumTopic, false, false, null);
        if (gf0Var != null && gf0Var.getImageReceiver() != null && (gf0Var.getImageReceiver().t() instanceof ur4)) {
            ((ur4) gf0Var.getImageReceiver().t()).a(svb.x0(null, svb.c9, false));
        }
    }

    @Override
    public final void updateColors() {
        gf0 gf0Var = this.a;
        if (gf0Var != null) {
            try {
                if (gf0Var.getImageReceiver() != null && (gf0Var.getImageReceiver().t() instanceof ur4)) {
                    ((ur4) gf0Var.getImageReceiver().t()).a(svb.x0(null, svb.c9, false));
                    gf0Var.invalidate();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
