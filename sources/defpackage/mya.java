package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class mya implements View.OnClickListener {
    public final byte a;
    public final oya b;

    public mya(oya oyaVar, byte b) {
        this.a = b;
        this.b = oyaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        oya oyaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.s0(!DictationAsr.C());
                oyaVar.k0();
                return;
            default:
                Activity parentActivity = oyaVar.getParentActivity();
                cyb resourceProvider = oyaVar.getResourceProvider();
                int i = gyb.H6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new jya(i, resourceProvider, parentActivity), l3f.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = gyb.d5;
                textView.setTextColor(gyb.u0(i2, resourceProvider));
                textView.setTypeface(bm.o());
                textView.setGravity(1);
                textView.setText(ki6.M0(2131744846, null));
                u1Var.addView(textView, l3f.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(gyb.u0(gyb.t6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(ki6.M0(2131744847, null));
                u1Var.addView(textView2, l3f.t(-1, -2, 1, 32, 0, 32, 25));
                int u0 = gyb.u0(i2, resourceProvider);
                u1Var.addView(qaf.a(parentActivity, resourceProvider, 2131232778, u0, ki6.M0(2131744857, null), ki6.M0(2131744856, null)), l3f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(qaf.a(parentActivity, resourceProvider, 2131232776, u0, ki6.M0(2131744853, null), ki6.M0(2131744852, null)), l3f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(qaf.a(parentActivity, resourceProvider, 2131232777, u0, ki6.M0(2131744855, null), ki6.M0(2131744854, null)), l3f.t(-1, -2, 7, 32, 0, 32, 16));
                o61 o61Var = new o61(resourceProvider, parentActivity, true);
                o61Var.setRoundRadius(24);
                o61Var.i(v4b.g2(ki6.M0(2131743446, null)), false, true);
                o61Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(o61Var, l3f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, l3f.e(-1, -2, 1));
                vy0 i3 = ft8.i(parentActivity, false, 1, resourceProvider);
                i3.N = frameLayout;
                i3.S0 = (byte) 49;
                i3.show();
                vy0[] vy0VarArr = {i3};
                i3.I(gyb.b5);
                return;
        }
    }
}
