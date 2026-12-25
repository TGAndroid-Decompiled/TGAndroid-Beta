package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.Components.RadioButton;
public final class hw0 extends FrameLayout {
    public final String a;
    public final RadioButton b;
    public final boolean c;

    public hw0(iw0 iw0Var, boolean z, Context context) {
        super(context);
        this.a = iw0Var.a;
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(cn.M(20.0f));
        f8c.O(radioButton, d7c.x5, d7c.y5, null);
        addView(radioButton, eff.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = eof.b(context, 16.0f, d7c.A6, true, null);
        b.setText(iw0Var.c);
        addView(b, eff.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = eof.b(context, 14.0f, d7c.s6, false, null);
        b2.setText(uo6.a0(null, null, 2131752936, uo6.a0(null, null, 2131742129, uo6.T(iw0Var.d / 1000), uo6.D0().o0().format(new Date(iw0Var.d / 1000)))));
        addView(b2, eff.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(cn.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, d7c.h0);
        }
    }
}
