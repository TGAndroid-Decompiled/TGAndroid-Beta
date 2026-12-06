package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class hwa implements View.OnClickListener {
    public final byte a;
    public final jwa b;

    public hwa(jwa jwaVar, byte b) {
        this.a = b;
        this.b = jwaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.n0(!DictationAsr.A());
                jwaVar.i0();
                return;
            default:
                Activity parentActivity = jwaVar.getParentActivity();
                nvb resourceProvider = jwaVar.getResourceProvider();
                int i = svb.N6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new ewa(i, resourceProvider, parentActivity), n0f.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = svb.j5;
                textView.setTextColor(svb.w0(i2, resourceProvider));
                textView.setTypeface(ul.o());
                textView.setGravity(1);
                textView.setText(fg6.M0(2131744885, null));
                u1Var.addView(textView, n0f.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(svb.w0(svb.z6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(fg6.M0(2131744886, null));
                u1Var.addView(textView2, n0f.t(-1, -2, 1, 32, 0, 32, 25));
                int w0 = svb.w0(i2, resourceProvider);
                u1Var.addView(v7f.a(parentActivity, resourceProvider, 2131232775, w0, fg6.M0(2131744896, null), fg6.M0(2131744895, null)), n0f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(v7f.a(parentActivity, resourceProvider, 2131232773, w0, fg6.M0(2131744892, null), fg6.M0(2131744891, null)), n0f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(v7f.a(parentActivity, resourceProvider, 2131232774, w0, fg6.M0(2131744894, null), fg6.M0(2131744893, null)), n0f.t(-1, -2, 7, 32, 0, 32, 16));
                g61 g61Var = new g61(resourceProvider, parentActivity, true);
                g61Var.setRoundRadius(24);
                g61Var.i(m2b.f2(fg6.M0(2131743485, null)), false, true);
                g61Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(g61Var, n0f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, n0f.e(-1, -2, 1));
                qy0 i3 = er8.i(parentActivity, false, 1, resourceProvider);
                i3.N = frameLayout;
                i3.S0 = (byte) 49;
                i3.show();
                qy0[] qy0VarArr = {i3};
                i3.H(svb.h5);
                return;
        }
    }
}
