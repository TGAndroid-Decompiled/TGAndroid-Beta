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
                DictationAsr.i0(!DictationAsr.y());
                ouaVar.h0();
                return;
            default:
                Activity parentActivity = ouaVar.getParentActivity();
                stb resourceProvider = ouaVar.getResourceProvider();
                int i = xtb.N6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new jua(i, resourceProvider, parentActivity), tye.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = xtb.j5;
                textView.setTextColor(xtb.v0(i2, resourceProvider));
                textView.setTypeface(ol.o());
                textView.setGravity(1);
                textView.setText(pf6.M0(2131744929, null));
                u1Var.addView(textView, tye.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(xtb.v0(xtb.z6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(pf6.M0(2131744930, null));
                u1Var.addView(textView2, tye.t(-1, -2, 1, 32, 0, 32, 25));
                int v0 = xtb.v0(i2, resourceProvider);
                u1Var.addView(x5f.a(parentActivity, resourceProvider, 2131232771, v0, pf6.M0(2131744940, null), pf6.M0(2131744939, null)), tye.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(x5f.a(parentActivity, resourceProvider, 2131232769, v0, pf6.M0(2131744936, null), pf6.M0(2131744935, null)), tye.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(x5f.a(parentActivity, resourceProvider, 2131232770, v0, pf6.M0(2131744938, null), pf6.M0(2131744937, null)), tye.t(-1, -2, 7, 32, 0, 32, 16));
                a61 a61Var = new a61(resourceProvider, parentActivity, true);
                a61Var.setRoundRadius(24);
                a61Var.i(q0b.f2(pf6.M0(2131743529, null)), false, true);
                a61Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(a61Var, tye.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, tye.e(-1, -2, 1));
                ky0 i3 = op8.i(parentActivity, false, 1, resourceProvider);
                i3.N = frameLayout;
                i3.S0 = (byte) 49;
                i3.show();
                ky0[] ky0VarArr = {i3};
                i3.I(xtb.h5);
                return;
        }
    }
}
