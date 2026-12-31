package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class b5f extends FrameLayout implements tue {
    public final wf0 a;
    public final TextView b;
    public fyb c;
    public boolean d;

    public b5f(Context context) {
        super(context);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        of4.x(textView, ave.A6, null, 1, 16.0f);
        if (rf6.a0) {
            addView(wf0Var, g2i.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, g2i.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
            return;
        }
        addView(wf0Var, g2i.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
        addView(textView, g2i.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int M = pm.M(56.0f);
            if (rf6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, ave.h0);
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ave.h0);
            }
        }
    }

    public fyb getTopic() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
    }

    public void setTopic(fyb fybVar) {
        this.c = fybVar;
        boolean isEmpty = TextUtils.isEmpty(fybVar.searchQuery);
        String str = fybVar.title;
        TextView textView = this.b;
        if (isEmpty) {
            textView.setText(pm.E2(str));
        } else {
            textView.setText(pm.y1(pm.E2(str), fybVar.searchQuery, null));
        }
        wf0 wf0Var = this.a;
        xq4.p(wf0Var, fybVar, false, false, null);
        if (wf0Var != null && wf0Var.getImageReceiver() != null && (wf0Var.getImageReceiver().s() instanceof wq4)) {
            ((wq4) wf0Var.getImageReceiver().s()).a(ave.v0(null, ave.W8, false));
        }
    }

    @Override
    public final void updateColors() {
        wf0 wf0Var = this.a;
        if (wf0Var != null) {
            try {
                if (wf0Var.getImageReceiver() != null && (wf0Var.getImageReceiver().s() instanceof wq4)) {
                    ((wq4) wf0Var.getImageReceiver().s()).a(ave.v0(null, ave.W8, false));
                    wf0Var.invalidate();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
