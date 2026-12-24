package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class e8b implements View.OnClickListener {
    public final byte a;
    public final g8b b;

    public e8b(g8b g8bVar, byte b) {
        this.a = b;
        this.b = g8bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        g8b g8bVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.D0(!DictationAsr.M());
                g8bVar.q0();
                return;
            default:
                Activity parentActivity = g8bVar.getParentActivity();
                h8c resourceProvider = g8bVar.getResourceProvider();
                int i = l8c.H6;
                t1 t1Var = new t1((byte) 10, parentActivity, false);
                t1Var.setOrientation(1);
                t1Var.addView(new b8b(i, resourceProvider, parentActivity), mgf.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = l8c.d5;
                textView.setTextColor(l8c.u0(i2, resourceProvider));
                textView.setTypeface(cn.o());
                textView.setGravity(1);
                textView.setText(xo6.M0(2131744736, null));
                t1Var.addView(textView, mgf.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(l8c.u0(l8c.t6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(xo6.M0(2131744737, null));
                t1Var.addView(textView2, mgf.t(-1, -2, 1, 32, 0, 32, 25));
                int u0 = l8c.u0(i2, resourceProvider);
                t1Var.addView(tnf.a(parentActivity, resourceProvider, 2131232783, u0, xo6.M0(2131744747, null), xo6.M0(2131744746, null)), mgf.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(tnf.a(parentActivity, resourceProvider, 2131232781, u0, xo6.M0(2131744743, null), xo6.M0(2131744742, null)), mgf.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(tnf.a(parentActivity, resourceProvider, 2131232782, u0, xo6.M0(2131744745, null), xo6.M0(2131744744, null)), mgf.t(-1, -2, 7, 32, 0, 32, 16));
                f81 f81Var = new f81(resourceProvider, parentActivity, true);
                f81Var.setRoundRadius(24);
                f81Var.i(meb.k2(xo6.M0(2131743334, null)), false, true);
                f81Var.setOnClickListener(new g5(r1, (byte) 3));
                t1Var.addView(f81Var, mgf.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(t1Var, mgf.e(-1, -2, 1));
                i01 j = j19.j(parentActivity, false, 1, resourceProvider);
                j.Q = frameLayout;
                j.V0 = (byte) 49;
                j.show();
                i01[] i01VarArr = {j};
                j.H(l8c.b5);
                return;
        }
    }
}
