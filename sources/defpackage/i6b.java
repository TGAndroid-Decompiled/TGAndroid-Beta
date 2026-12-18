package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class i6b implements View.OnClickListener {
    public final byte a;
    public final k6b b;

    public i6b(k6b k6bVar, byte b) {
        this.a = b;
        this.b = k6bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        k6b k6bVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.s0(!DictationAsr.C());
                k6bVar.q0();
                return;
            default:
                Activity parentActivity = k6bVar.getParentActivity();
                f6c resourceProvider = k6bVar.getResourceProvider();
                int i = j6c.H6;
                t1 t1Var = new t1((byte) 10, parentActivity, false);
                t1Var.setOrientation(1);
                t1Var.addView(new f6b(i, resourceProvider, parentActivity), zdf.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = j6c.d5;
                textView.setTextColor(j6c.u0(i2, resourceProvider));
                textView.setTypeface(cm.o());
                textView.setGravity(1);
                textView.setText(on6.M0(2131744810, null));
                t1Var.addView(textView, zdf.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(j6c.u0(j6c.t6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(on6.M0(2131744811, null));
                t1Var.addView(textView2, zdf.t(-1, -2, 1, 32, 0, 32, 25));
                int u0 = j6c.u0(i2, resourceProvider);
                t1Var.addView(glf.a(parentActivity, resourceProvider, 2131232782, u0, on6.M0(2131744821, null), on6.M0(2131744820, null)), zdf.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(glf.a(parentActivity, resourceProvider, 2131232780, u0, on6.M0(2131744817, null), on6.M0(2131744816, null)), zdf.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(glf.a(parentActivity, resourceProvider, 2131232781, u0, on6.M0(2131744819, null), on6.M0(2131744818, null)), zdf.t(-1, -2, 7, 32, 0, 32, 16));
                f71 f71Var = new f71(resourceProvider, parentActivity, true);
                f71Var.setRoundRadius(24);
                f71Var.i(pcb.h2(on6.M0(2131743410, null)), false, true);
                f71Var.setOnClickListener(new g5(r1, (byte) 3));
                t1Var.addView(f71Var, zdf.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(t1Var, zdf.e(-1, -2, 1));
                jz0 i3 = wz8.i(parentActivity, false, 1, resourceProvider);
                i3.Q = frameLayout;
                i3.V0 = (byte) 49;
                i3.show();
                jz0[] jz0VarArr = {i3};
                i3.G(j6c.b5);
                return;
        }
    }
}
