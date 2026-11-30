package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class osa implements View.OnClickListener {
    public final byte a;
    public final qsa b;

    public osa(qsa qsaVar, byte b) {
        this.a = b;
        this.b = qsaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qsa qsaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.d0(!DictationAsr.y());
                qsaVar.f0();
                return;
            default:
                Activity parentActivity = qsaVar.getParentActivity();
                trb resourceProvider = qsaVar.getResourceProvider();
                int i = xrb.N6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new lsa(i, resourceProvider, parentActivity), rwe.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = xrb.j5;
                textView.setTextColor(xrb.v0(i2, resourceProvider));
                textView.setTypeface(hl.o());
                textView.setGravity(1);
                textView.setText(xd6.M0(2131744934, null));
                u1Var.addView(textView, rwe.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(xrb.v0(xrb.z6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(xd6.M0(2131744935, null));
                u1Var.addView(textView2, rwe.t(-1, -2, 1, 32, 0, 32, 25));
                int v0 = xrb.v0(i2, resourceProvider);
                u1Var.addView(u3f.a(parentActivity, resourceProvider, 2131232770, v0, xd6.M0(2131744945, null), xd6.M0(2131744944, null)), rwe.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(u3f.a(parentActivity, resourceProvider, 2131232768, v0, xd6.M0(2131744941, null), xd6.M0(2131744940, null)), rwe.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(u3f.a(parentActivity, resourceProvider, 2131232769, v0, xd6.M0(2131744943, null), xd6.M0(2131744942, null)), rwe.t(-1, -2, 7, 32, 0, 32, 16));
                d51 d51Var = new d51(resourceProvider, parentActivity, true);
                d51Var.setRoundRadius(24);
                d51Var.i(sya.l2(xd6.M0(2131743535, null)), false, true);
                d51Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(d51Var, rwe.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, rwe.e(-1, -2, 1));
                nx0 i3 = tn8.i(parentActivity, false, 1, resourceProvider);
                i3.O = frameLayout;
                i3.U0 = (byte) 49;
                i3.show();
                nx0[] nx0VarArr = {i3};
                i3.L(xrb.h5);
                return;
        }
    }
}
