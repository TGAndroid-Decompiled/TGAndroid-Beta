package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.Components.RadioButton;
public final class lu0 extends FrameLayout {
    public final String a;
    public final RadioButton b;
    public final boolean c;

    public lu0(mu0 mu0Var, boolean z, Context context) {
        super(context);
        this.a = mu0Var.a;
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(pl.M(20.0f));
        uub.O(radioButton, wtb.D5, wtb.E5, null);
        addView(radioButton, sye.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = t6f.b(context, 16.0f, wtb.G6, true, null);
        b.setText(mu0Var.c);
        addView(b, sye.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = t6f.b(context, 14.0f, wtb.y6, false, null);
        b2.setText(qf6.a0(null, null, 2131752966, qf6.a0(null, null, 2131742324, qf6.T(mu0Var.d / 1000), qf6.D0().o0().format(new Date(mu0Var.d / 1000)))));
        addView(b2, sye.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(pl.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, wtb.j0);
        }
    }
}
