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
public final class rd8 extends FrameLayout {
    public final ne0 a;
    public final TextView b;
    public final TextView c;
    public final View d;
    public final td8 e;

    public rd8(td8 td8Var, Context context) {
        super(context);
        this.e = td8Var;
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        addView(ne0Var, rxe.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(2131230870);
        addView(linearLayout, rxe.e(-1, 60, 83));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(80);
        TextView m = vo8.m(linearLayout, textView, rxe.m(1.0f, 0, -1, 8, 0, 5), context);
        this.c = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setMaxLines(1);
        m.setGravity(80);
        linearLayout.addView(m, rxe.k(4.0f, 0.0f, 7.0f, 5.0f, -2, -1));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(zsb.L0(false));
        addView(view, rxe.c(-1.0f, -1));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint = this.e.e;
        ne0 ne0Var = this.a;
        if (ne0Var.getImageReceiver().E() && ne0Var.getImageReceiver().i1 == 1.0f) {
            return;
        }
        paint.setColor(zsb.w0(null, zsb.X9, false));
        canvas.drawRect(0.0f, 0.0f, ne0Var.getMeasuredWidth(), ne0Var.getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }
}
