package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.Components.RadioButton;
public final class dw0 extends FrameLayout {
    public final String a;
    public final RadioButton b;
    public final boolean c;

    public dw0(ew0 ew0Var, boolean z, Context context) {
        super(context);
        this.a = ew0Var.a;
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(an.M(20.0f));
        qsd.O(radioButton, ord.x5, ord.y5, null);
        addView(radioButton, tzg.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = c9h.b(context, 16.0f, ord.A6, true, null);
        b.setText(ew0Var.c);
        addView(b, tzg.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = c9h.b(context, 14.0f, ord.s6, false, null);
        b2.setText(qo6.a0(null, null, 2131752936, qo6.a0(null, null, 2131742129, qo6.T(ew0Var.d / 1000), qo6.D0().o0().format(new Date(ew0Var.d / 1000)))));
        addView(b2, tzg.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(an.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ord.h0);
        }
    }
}
