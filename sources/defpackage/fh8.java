package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class fh8 extends FrameLayout {
    public final lf0 a;
    public final TextView b;
    public final TextView c;
    public final View d;
    public final hh8 e;

    public fh8(hh8 hh8Var, Context context) {
        super(context);
        this.e = hh8Var;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        addView(lf0Var, k1f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(2131230870);
        addView(linearLayout, k1f.e(-1, 60, 83));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(80);
        TextView m = js8.m(linearLayout, textView, k1f.m(1.0f, 0, -1, 8, 0, 5), context);
        this.c = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setMaxLines(1);
        m.setGravity(80);
        linearLayout.addView(m, k1f.k(4.0f, 0.0f, 7.0f, 5.0f, -2, -1));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(nwb.M0(false));
        addView(view, k1f.c(-1.0f, -1));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint = this.e.e;
        lf0 lf0Var = this.a;
        if (lf0Var.getImageReceiver().E() && lf0Var.getImageReceiver().i1 == 1.0f) {
            return;
        }
        paint.setColor(nwb.x0(null, nwb.X9, false));
        canvas.drawRect(0.0f, 0.0f, lf0Var.getMeasuredWidth(), lf0Var.getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }
}
