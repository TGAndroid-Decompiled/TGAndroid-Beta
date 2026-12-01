package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class pta implements View.OnClickListener {
    public final byte a;
    public final rta b;

    public pta(rta rtaVar, byte b) {
        this.a = b;
        this.b = rtaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rta rtaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.d0(!DictationAsr.y());
                rtaVar.f0();
                return;
            default:
                Activity parentActivity = rtaVar.getParentActivity();
                vsb resourceProvider = rtaVar.getResourceProvider();
                int i = zsb.N6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new mta(i, resourceProvider, parentActivity), rxe.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = zsb.j5;
                textView.setTextColor(zsb.v0(i2, resourceProvider));
                textView.setTypeface(gl.o());
                textView.setGravity(1);
                textView.setText(ue6.M0(2131744934, null));
                u1Var.addView(textView, rxe.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(zsb.v0(zsb.z6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(ue6.M0(2131744935, null));
                u1Var.addView(textView2, rxe.t(-1, -2, 1, 32, 0, 32, 25));
                int v0 = zsb.v0(i2, resourceProvider);
                u1Var.addView(u4f.a(parentActivity, resourceProvider, 2131232770, v0, ue6.M0(2131744945, null), ue6.M0(2131744944, null)), rxe.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(u4f.a(parentActivity, resourceProvider, 2131232768, v0, ue6.M0(2131744941, null), ue6.M0(2131744940, null)), rxe.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(u4f.a(parentActivity, resourceProvider, 2131232769, v0, ue6.M0(2131744943, null), ue6.M0(2131744942, null)), rxe.t(-1, -2, 7, 32, 0, 32, 16));
                o51 o51Var = new o51(resourceProvider, parentActivity, true);
                o51Var.setRoundRadius(24);
                o51Var.i(tza.f2(ue6.M0(2131743535, null)), false, true);
                o51Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(o51Var, rxe.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, rxe.e(-1, -2, 1));
                yx0 i3 = vo8.i(parentActivity, false, 1, resourceProvider);
                i3.N = frameLayout;
                i3.S0 = (byte) 49;
                i3.show();
                yx0[] yx0VarArr = {i3};
                i3.I(zsb.h5);
                return;
        }
    }
}
