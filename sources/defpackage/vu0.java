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
        lxb.O(radioButton, nwb.D5, nwb.E5, null);
        addView(radioButton, k1f.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = n9f.b(context, 16.0f, nwb.G6, true, null);
        b.setText(wu0Var.c);
        addView(b, k1f.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = n9f.b(context, 14.0f, nwb.y6, false, null);
        b2.setText(kh6.a0(null, null, 2131752967, kh6.a0(null, null, 2131742274, kh6.T(wu0Var.d / 1000), kh6.D0().o0().format(new Date(wu0Var.d / 1000)))));
        addView(b2, k1f.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(bm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, nwb.j0);
        }
    }
}
