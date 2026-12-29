package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.Components.RadioButton;
public final class dv0 extends FrameLayout {
    public final String a;
    public final RadioButton b;
    public final boolean c;

    public dv0(ev0 ev0Var, boolean z, Context context) {
        super(context);
        this.a = ev0Var.a;
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(nm.M(20.0f));
        ane.O(radioButton, yle.x5, yle.y5, null);
        addView(radioButton, euh.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = s3i.b(context, 16.0f, yle.A6, true, null);
        b.setText(ev0Var.c);
        addView(b, euh.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = s3i.b(context, 14.0f, yle.s6, false, null);
        b2.setText(fj6.a0(null, null, 2131752936, fj6.a0(null, null, 2131742094, fj6.T(ev0Var.d / 1000), fj6.D0().o0().format(new Date(ev0Var.d / 1000)))));
        addView(b2, euh.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(nm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, yle.h0);
        }
    }
}
