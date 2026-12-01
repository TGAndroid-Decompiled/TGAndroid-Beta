package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class sta implements View.OnClickListener {
    public final byte a;
    public final uta b;

    public sta(uta utaVar, byte b) {
        this.a = b;
        this.b = utaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        uta utaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.d0(!DictationAsr.y());
                utaVar.f0();
                return;
            default:
                Activity parentActivity = utaVar.getParentActivity();
                ysb resourceProvider = utaVar.getResourceProvider();
                int i = ctb.N6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new pta(i, resourceProvider, parentActivity), uxe.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = ctb.j5;
                textView.setTextColor(ctb.v0(i2, resourceProvider));
                textView.setTypeface(gl.o());
                textView.setGravity(1);
                textView.setText(ve6.M0(2131744934, null));
                u1Var.addView(textView, uxe.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(ctb.v0(ctb.z6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(ve6.M0(2131744935, null));
                u1Var.addView(textView2, uxe.t(-1, -2, 1, 32, 0, 32, 25));
                int v0 = ctb.v0(i2, resourceProvider);
                u1Var.addView(x4f.a(parentActivity, resourceProvider, 2131232770, v0, ve6.M0(2131744945, null), ve6.M0(2131744944, null)), uxe.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(x4f.a(parentActivity, resourceProvider, 2131232768, v0, ve6.M0(2131744941, null), ve6.M0(2131744940, null)), uxe.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(x4f.a(parentActivity, resourceProvider, 2131232769, v0, ve6.M0(2131744943, null), ve6.M0(2131744942, null)), uxe.t(-1, -2, 7, 32, 0, 32, 16));
                o51 o51Var = new o51(resourceProvider, parentActivity, true);
                o51Var.setRoundRadius(24);
                o51Var.i(wza.f2(ve6.M0(2131743535, null)), false, true);
                o51Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(o51Var, uxe.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, uxe.e(-1, -2, 1));
                yx0 i3 = yo8.i(parentActivity, false, 1, resourceProvider);
                i3.N = frameLayout;
                i3.S0 = (byte) 49;
                i3.show();
                yx0[] yx0VarArr = {i3};
                i3.I(ctb.h5);
                return;
        }
    }
}
