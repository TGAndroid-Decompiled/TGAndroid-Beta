package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.Components.RadioButton;
public final class su0 extends FrameLayout {
    public final String a;
    public final RadioButton b;
    public final boolean c;

    public su0(tu0 tu0Var, boolean z, Context context) {
        super(context);
        this.a = tu0Var.a;
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(pm.M(20.0f));
        bwe.O(radioButton, ave.x5, ave.y5, null);
        addView(radioButton, g2i.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = nci.b(context, 16.0f, ave.A6, true, null);
        b.setText(tu0Var.c);
        addView(b, g2i.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = nci.b(context, 14.0f, ave.s6, false, null);
        b2.setText(rf6.a0(null, null, 2131752936, rf6.a0(null, null, 2131742092, rf6.T(tu0Var.d / 1000), rf6.D0().o0().format(new Date(tu0Var.d / 1000)))));
        addView(b2, g2i.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(pm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ave.h0);
        }
    }
}
