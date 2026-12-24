package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.Components.RadioButton;
public final class iw0 extends FrameLayout {
    public final String a;
    public final RadioButton b;
    public final boolean c;

    public iw0(jw0 jw0Var, boolean z, Context context) {
        super(context);
        this.a = jw0Var.a;
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(cn.M(20.0f));
        n9c.O(radioButton, l8c.x5, l8c.y5, null);
        addView(radioButton, mgf.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = lpf.b(context, 16.0f, l8c.A6, true, null);
        b.setText(jw0Var.c);
        addView(b, mgf.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = lpf.b(context, 14.0f, l8c.s6, false, null);
        b2.setText(xo6.a0(null, null, 2131752936, xo6.a0(null, null, 2131742126, xo6.T(jw0Var.d / 1000), xo6.D0().o0().format(new Date(jw0Var.d / 1000)))));
        addView(b2, mgf.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(cn.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, l8c.h0);
        }
    }
}
