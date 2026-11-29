package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class pra implements View.OnClickListener {
    public final byte a;
    public final rra b;

    public pra(rra rraVar, byte b) {
        this.a = b;
        this.b = rraVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rra rraVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.c0(!DictationAsr.y());
                rraVar.g0();
                return;
            default:
                Activity parentActivity = rraVar.getParentActivity();
                wqb resourceProvider = rraVar.getResourceProvider();
                int i = brb.N6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new mra(i, resourceProvider, parentActivity), dve.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = brb.j5;
                textView.setTextColor(brb.v0(i2, resourceProvider));
                textView.setTypeface(hm.o());
                textView.setGravity(1);
                textView.setText(nd6.M0(2131744910, null));
                u1Var.addView(textView, dve.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(brb.v0(brb.z6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(nd6.M0(2131744911, null));
                u1Var.addView(textView2, dve.t(-1, -2, 1, 32, 0, 32, 25));
                int v0 = brb.v0(i2, resourceProvider);
                u1Var.addView(n2f.a(parentActivity, resourceProvider, 2131232768, v0, nd6.M0(2131744921, null), nd6.M0(2131744920, null)), dve.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(n2f.a(parentActivity, resourceProvider, 2131232766, v0, nd6.M0(2131744917, null), nd6.M0(2131744916, null)), dve.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(n2f.a(parentActivity, resourceProvider, 2131232767, v0, nd6.M0(2131744919, null), nd6.M0(2131744918, null)), dve.t(-1, -2, 7, 32, 0, 32, 16));
                c61 c61Var = new c61(resourceProvider, parentActivity, true);
                c61Var.setRoundRadius(24);
                c61Var.i(sxa.l2(nd6.M0(2131743511, null)), false, true);
                c61Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(c61Var, dve.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, dve.e(-1, -2, 1));
                my0 i3 = um8.i(parentActivity, false, 1, resourceProvider);
                i3.O = frameLayout;
                i3.U0 = (byte) 49;
                i3.show();
                my0[] my0VarArr = {i3};
                i3.L(brb.h5);
                return;
        }
    }
}
