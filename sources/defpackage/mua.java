package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class mua implements View.OnClickListener {
    public final byte a;
    public final oua b;

    public mua(oua ouaVar, byte b) {
        this.a = b;
        this.b = ouaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        oua ouaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.j0(!DictationAsr.y());
                ouaVar.i0();
                return;
            default:
                Activity parentActivity = ouaVar.getParentActivity();
                stb resourceProvider = ouaVar.getResourceProvider();
                int i = wtb.N6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new jua(i, resourceProvider, parentActivity), sye.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = wtb.j5;
                textView.setTextColor(wtb.v0(i2, resourceProvider));
                textView.setTypeface(pl.o());
                textView.setGravity(1);
                textView.setText(qf6.M0(2131744927, null));
                u1Var.addView(textView, sye.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(wtb.v0(wtb.z6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(qf6.M0(2131744928, null));
                u1Var.addView(textView2, sye.t(-1, -2, 1, 32, 0, 32, 25));
                int v0 = wtb.v0(i2, resourceProvider);
                u1Var.addView(w5f.a(parentActivity, resourceProvider, 2131232771, v0, qf6.M0(2131744938, null), qf6.M0(2131744937, null)), sye.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(w5f.a(parentActivity, resourceProvider, 2131232769, v0, qf6.M0(2131744934, null), qf6.M0(2131744933, null)), sye.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(w5f.a(parentActivity, resourceProvider, 2131232770, v0, qf6.M0(2131744936, null), qf6.M0(2131744935, null)), sye.t(-1, -2, 7, 32, 0, 32, 16));
                b61 b61Var = new b61(resourceProvider, parentActivity, true);
                b61Var.setRoundRadius(24);
                b61Var.i(q0b.f2(qf6.M0(2131743527, null)), false, true);
                b61Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(b61Var, sye.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, sye.e(-1, -2, 1));
                ly0 i3 = op8.i(parentActivity, false, 1, resourceProvider);
                i3.N = frameLayout;
                i3.S0 = (byte) 49;
                i3.show();
                ly0[] ly0VarArr = {i3};
                i3.I(wtb.h5);
                return;
        }
    }
}
