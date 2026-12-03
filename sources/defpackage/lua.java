package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class lua implements View.OnClickListener {
    public final byte a;
    public final nua b;

    public lua(nua nuaVar, byte b) {
        this.a = b;
        this.b = nuaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nua nuaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.i0(!DictationAsr.y());
                nuaVar.h0();
                return;
            default:
                Activity parentActivity = nuaVar.getParentActivity();
                rtb resourceProvider = nuaVar.getResourceProvider();
                int i = wtb.N6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new iua(i, resourceProvider, parentActivity), sye.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = wtb.j5;
                textView.setTextColor(wtb.v0(i2, resourceProvider));
                textView.setTypeface(ol.o());
                textView.setGravity(1);
                textView.setText(of6.M0(2131744929, null));
                u1Var.addView(textView, sye.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(wtb.v0(wtb.z6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(of6.M0(2131744930, null));
                u1Var.addView(textView2, sye.t(-1, -2, 1, 32, 0, 32, 25));
                int v0 = wtb.v0(i2, resourceProvider);
                u1Var.addView(w5f.a(parentActivity, resourceProvider, 2131232771, v0, of6.M0(2131744940, null), of6.M0(2131744939, null)), sye.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(w5f.a(parentActivity, resourceProvider, 2131232769, v0, of6.M0(2131744936, null), of6.M0(2131744935, null)), sye.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(w5f.a(parentActivity, resourceProvider, 2131232770, v0, of6.M0(2131744938, null), of6.M0(2131744937, null)), sye.t(-1, -2, 7, 32, 0, 32, 16));
                a61 a61Var = new a61(resourceProvider, parentActivity, true);
                a61Var.setRoundRadius(24);
                a61Var.i(p0b.f2(of6.M0(2131743529, null)), false, true);
                a61Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(a61Var, sye.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, sye.e(-1, -2, 1));
                ky0 i3 = np8.i(parentActivity, false, 1, resourceProvider);
                i3.N = frameLayout;
                i3.S0 = (byte) 49;
                i3.show();
                ky0[] ky0VarArr = {i3};
                i3.I(wtb.h5);
                return;
        }
    }
}
