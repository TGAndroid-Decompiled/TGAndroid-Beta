package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.Components.RadioButton;
public final class vu0 extends FrameLayout {
    public final String a;
    public final RadioButton b;
    public final boolean c;

    public vu0(wu0 wu0Var, boolean z, Context context) {
        super(context);
        this.a = wu0Var.a;
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(bm.M(20.0f));
        ezb.O(radioButton, cyb.x5, cyb.y5, null);
        addView(radioButton, h3f.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = kbf.b(context, 16.0f, cyb.A6, true, null);
        b.setText(wu0Var.c);
        addView(b, h3f.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = kbf.b(context, 14.0f, cyb.s6, false, null);
        b2.setText(hi6.a0(null, null, 2131752968, hi6.a0(null, null, 2131742240, hi6.T(wu0Var.d / 1000), hi6.D0().o0().format(new Date(wu0Var.d / 1000)))));
        addView(b2, h3f.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(bm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, cyb.h0);
        }
    }
}
