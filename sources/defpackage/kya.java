package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class kya implements View.OnClickListener {
    public final byte a;
    public final mya b;

    public kya(mya myaVar, byte b) {
        this.a = b;
        this.b = myaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        mya myaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.s0(!DictationAsr.C());
                myaVar.k0();
                return;
            default:
                Activity parentActivity = myaVar.getParentActivity();
                ayb resourceProvider = myaVar.getResourceProvider();
                int i = eyb.H6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new hya(i, resourceProvider, parentActivity), j3f.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = eyb.d5;
                textView.setTextColor(eyb.u0(i2, resourceProvider));
                textView.setTypeface(bm.o());
                textView.setGravity(1);
                textView.setText(ii6.M0(2131744846, null));
                u1Var.addView(textView, j3f.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(eyb.u0(eyb.t6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(ii6.M0(2131744847, null));
                u1Var.addView(textView2, j3f.t(-1, -2, 1, 32, 0, 32, 25));
                int u0 = eyb.u0(i2, resourceProvider);
                u1Var.addView(oaf.a(parentActivity, resourceProvider, 2131232778, u0, ii6.M0(2131744857, null), ii6.M0(2131744856, null)), j3f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(oaf.a(parentActivity, resourceProvider, 2131232776, u0, ii6.M0(2131744853, null), ii6.M0(2131744852, null)), j3f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(oaf.a(parentActivity, resourceProvider, 2131232777, u0, ii6.M0(2131744855, null), ii6.M0(2131744854, null)), j3f.t(-1, -2, 7, 32, 0, 32, 16));
                o61 o61Var = new o61(resourceProvider, parentActivity, true);
                o61Var.setRoundRadius(24);
                o61Var.i(t4b.g2(ii6.M0(2131743446, null)), false, true);
                o61Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(o61Var, j3f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, j3f.e(-1, -2, 1));
                vy0 i3 = dt8.i(parentActivity, false, 1, resourceProvider);
                i3.N = frameLayout;
                i3.S0 = (byte) 49;
                i3.show();
                vy0[] vy0VarArr = {i3};
                i3.I(eyb.b5);
                return;
        }
    }
}
