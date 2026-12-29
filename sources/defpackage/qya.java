package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class qya implements View.OnClickListener {
    public final byte a;
    public final sya b;

    public qya(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.D0(!DictationAsr.M());
                syaVar.r0();
                return;
            default:
                Activity parentActivity = syaVar.getParentActivity();
                ule resourceProvider = syaVar.getResourceProvider();
                int i = yle.H6;
                t1 t1Var = new t1((byte) 13, parentActivity, false);
                t1Var.setOrientation(1);
                t1Var.addView(new nya(i, resourceProvider, parentActivity), euh.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = yle.d5;
                textView.setTextColor(yle.u0(i2, resourceProvider));
                textView.setTypeface(nm.o());
                textView.setGravity(1);
                textView.setText(fj6.M0(2131744706, null));
                t1Var.addView(textView, euh.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(yle.u0(yle.t6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(fj6.M0(2131744707, null));
                t1Var.addView(textView2, euh.t(-1, -2, 1, 32, 0, 32, 25));
                int u0 = yle.u0(i2, resourceProvider);
                t1Var.addView(m1i.a(parentActivity, resourceProvider, 2131232783, u0, fj6.M0(2131744717, null), fj6.M0(2131744716, null)), euh.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(m1i.a(parentActivity, resourceProvider, 2131232781, u0, fj6.M0(2131744713, null), fj6.M0(2131744712, null)), euh.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(m1i.a(parentActivity, resourceProvider, 2131232782, u0, fj6.M0(2131744715, null), fj6.M0(2131744714, null)), euh.t(-1, -2, 7, 32, 0, 32, 16));
                w61 w61Var = new w61(resourceProvider, parentActivity, true);
                w61Var.setRoundRadius(24);
                w61Var.i(v4b.k2(fj6.M0(2131743303, null)), false, true);
                w61Var.setOnClickListener(new g5(r1, (byte) 3));
                t1Var.addView(w61Var, euh.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(t1Var, euh.e(-1, -2, 1));
                dz0 j = nu8.j(parentActivity, false, 1, resourceProvider);
                j.Q = frameLayout;
                j.V0 = (byte) 49;
                j.show();
                dz0[] dz0VarArr = {j};
                j.F(yle.b5);
                return;
        }
    }
}
