package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class k0b implements View.OnClickListener {
    public final byte a;
    public final m0b b;

    public k0b(m0b m0bVar, byte b) {
        this.a = b;
        this.b = m0bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.D0(!DictationAsr.M());
                m0bVar.j0();
                return;
            default:
                Activity parentActivity = m0bVar.getParentActivity();
                k0c resourceProvider = m0bVar.getResourceProvider();
                int i = p0c.H6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new h0b(i, resourceProvider, parentActivity), o6f.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = p0c.d5;
                textView.setTextColor(p0c.u0(i2, resourceProvider));
                textView.setTypeface(bm.o());
                textView.setGravity(1);
                textView.setText(wi6.M0(2131744767, null));
                u1Var.addView(textView, o6f.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(p0c.u0(p0c.t6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(wi6.M0(2131744768, null));
                u1Var.addView(textView2, o6f.t(-1, -2, 1, 32, 0, 32, 25));
                int u0 = p0c.u0(i2, resourceProvider);
                u1Var.addView(wdf.a(parentActivity, resourceProvider, 2131232782, u0, wi6.M0(2131744778, null), wi6.M0(2131744777, null)), o6f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(wdf.a(parentActivity, resourceProvider, 2131232780, u0, wi6.M0(2131744774, null), wi6.M0(2131744773, null)), o6f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(wdf.a(parentActivity, resourceProvider, 2131232781, u0, wi6.M0(2131744776, null), wi6.M0(2131744775, null)), o6f.t(-1, -2, 7, 32, 0, 32, 16));
                l61 l61Var = new l61(resourceProvider, parentActivity, true);
                l61Var.setRoundRadius(24);
                l61Var.i(o6b.k2(wi6.M0(2131743365, null)), false, true);
                l61Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(l61Var, o6f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, o6f.e(-1, -2, 1));
                ry0 j = vu8.j(parentActivity, false, 1, resourceProvider);
                j.N = frameLayout;
                j.S0 = (byte) 49;
                j.show();
                ry0[] ry0VarArr = {j};
                j.H(p0c.b5);
                return;
        }
    }
}
