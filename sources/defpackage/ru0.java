package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.Components.RadioButton;
public final class ru0 extends FrameLayout {
    public final String a;
    public final RadioButton b;
    public final boolean c;

    public ru0(su0 su0Var, boolean z, Context context) {
        super(context);
        this.a = su0Var.a;
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(bm.M(20.0f));
        r1c.O(radioButton, p0c.x5, p0c.y5, null);
        addView(radioButton, o6f.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = tef.b(context, 16.0f, p0c.A6, true, null);
        b.setText(su0Var.c);
        addView(b, o6f.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = tef.b(context, 14.0f, p0c.s6, false, null);
        b2.setText(wi6.a0(null, null, 2131752968, wi6.a0(null, null, 2131742157, wi6.T(su0Var.d / 1000), wi6.D0().o0().format(new Date(su0Var.d / 1000)))));
        addView(b2, o6f.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(bm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, p0c.h0);
        }
    }
}
