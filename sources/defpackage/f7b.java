package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class f7b implements View.OnClickListener {
    public final byte a;
    public final h7b b;

    public f7b(h7b h7bVar, byte b) {
        this.a = b;
        this.b = h7bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h7b h7bVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.D0(!DictationAsr.M());
                h7bVar.q0();
                return;
            default:
                Activity parentActivity = h7bVar.getParentActivity();
                z6c resourceProvider = h7bVar.getResourceProvider();
                int i = d7c.H6;
                t1 t1Var = new t1((byte) 10, parentActivity, false);
                t1Var.setOrientation(1);
                t1Var.addView(new c7b(i, resourceProvider, parentActivity), eff.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = d7c.d5;
                textView.setTextColor(d7c.u0(i2, resourceProvider));
                textView.setTypeface(cn.o());
                textView.setGravity(1);
                textView.setText(uo6.M0(2131744739, null));
                t1Var.addView(textView, eff.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(d7c.u0(d7c.t6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(uo6.M0(2131744740, null));
                t1Var.addView(textView2, eff.t(-1, -2, 1, 32, 0, 32, 25));
                int u0 = d7c.u0(i2, resourceProvider);
                t1Var.addView(mmf.a(parentActivity, resourceProvider, 2131232783, u0, uo6.M0(2131744750, null), uo6.M0(2131744749, null)), eff.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(mmf.a(parentActivity, resourceProvider, 2131232781, u0, uo6.M0(2131744746, null), uo6.M0(2131744745, null)), eff.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(mmf.a(parentActivity, resourceProvider, 2131232782, u0, uo6.M0(2131744748, null), uo6.M0(2131744747, null)), eff.t(-1, -2, 7, 32, 0, 32, 16));
                d81 d81Var = new d81(resourceProvider, parentActivity, true);
                d81Var.setRoundRadius(24);
                d81Var.i(ndb.k2(uo6.M0(2131743337, null)), false, true);
                d81Var.setOnClickListener(new g5(r1, (byte) 3));
                t1Var.addView(d81Var, eff.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(t1Var, eff.e(-1, -2, 1));
                h01 j = k09.j(parentActivity, false, 1, resourceProvider);
                j.Q = frameLayout;
                j.V0 = (byte) 49;
                j.show();
                h01[] h01VarArr = {j};
                j.H(d7c.b5);
                return;
        }
    }
}
