package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.Components.RadioButton;
public final class ku0 extends FrameLayout {
    public final String a;
    public final RadioButton b;
    public final boolean c;

    public ku0(lu0 lu0Var, boolean z, Context context) {
        super(context);
        this.a = lu0Var.a;
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(ol.M(20.0f));
        vub.O(radioButton, xtb.D5, xtb.E5, null);
        addView(radioButton, tye.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = u6f.b(context, 16.0f, xtb.G6, true, null);
        b.setText(lu0Var.c);
        addView(b, tye.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = u6f.b(context, 14.0f, xtb.y6, false, null);
        b2.setText(pf6.a0(null, null, 2131752966, pf6.a0(null, null, 2131742327, pf6.T(lu0Var.d / 1000), pf6.D0().o0().format(new Date(lu0Var.d / 1000)))));
        addView(b2, tye.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(ol.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, xtb.j0);
        }
    }
}
