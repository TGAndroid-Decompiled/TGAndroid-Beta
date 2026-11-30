package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class gra implements View.OnClickListener {
    public final byte a;
    public final ira b;

    public gra(ira iraVar, byte b) {
        this.a = b;
        this.b = iraVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ira iraVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.c0(!DictationAsr.y());
                iraVar.e0();
                return;
            default:
                Activity parentActivity = iraVar.getParentActivity();
                kqb resourceProvider = iraVar.getResourceProvider();
                int i = pqb.N6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new dra(i, resourceProvider, parentActivity), que.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = pqb.j5;
                textView.setTextColor(pqb.v0(i2, resourceProvider));
                textView.setTypeface(gl.o());
                textView.setGravity(1);
                textView.setText(sc6.M0(2131744934, null));
                u1Var.addView(textView, que.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(pqb.v0(pqb.z6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(sc6.M0(2131744935, null));
                u1Var.addView(textView2, que.t(-1, -2, 1, 32, 0, 32, 25));
                int v0 = pqb.v0(i2, resourceProvider);
                u1Var.addView(b2f.a(parentActivity, resourceProvider, 2131232770, v0, sc6.M0(2131744945, null), sc6.M0(2131744944, null)), que.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(b2f.a(parentActivity, resourceProvider, 2131232768, v0, sc6.M0(2131744941, null), sc6.M0(2131744940, null)), que.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(b2f.a(parentActivity, resourceProvider, 2131232769, v0, sc6.M0(2131744943, null), sc6.M0(2131744942, null)), que.t(-1, -2, 7, 32, 0, 32, 16));
                d51 d51Var = new d51(resourceProvider, parentActivity, true);
                d51Var.setRoundRadius(24);
                d51Var.i(kxa.l2(sc6.M0(2131743535, null)), false, true);
                d51Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(d51Var, que.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, que.e(-1, -2, 1));
                nx0 i3 = km8.i(parentActivity, false, 1, resourceProvider);
                i3.O = frameLayout;
                i3.U0 = (byte) 49;
                i3.show();
                nx0[] nx0VarArr = {i3};
                i3.L(pqb.h5);
                return;
        }
    }
}
