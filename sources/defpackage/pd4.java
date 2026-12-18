package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class pd4 extends k01 {
    public final byte R1 = 0;
    public Object S1;
    public Object T1;

    public pd4(Context context) {
        super(context, null, false, false, null);
        this.t1 = 0.1f;
        D();
        bn9 bn9Var = this.m1;
        int i = this.v0;
        bn9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        lgb lgbVar = new lgb(context, 70, 0);
        frameLayout.addView(lgbVar, zdf.c(-1.0f, -1));
        m15 m15Var = new m15(context, 1, 2);
        b15 b15Var = m15Var.b;
        b15Var.z = j6c.Ok;
        b15Var.A = j6c.Pk;
        b15Var.b();
        m15Var.setStarParticlesView(lgbVar);
        frameLayout.addView(m15Var, zdf.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        m15Var.setPaused(false);
        linearLayout.addView(frameLayout, zdf.c(150.0f, -1));
        TextView textView = new TextView(context);
        xv2.t(textView, 1, 20.0f);
        int i2 = j6c.d5;
        m7c.X(textView, i2, this.K0);
        le9.q(textView, 17, null, 2131750819);
        TextView m = wz8.m(linearLayout, textView, zdf.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        m7c.X(m, i2, this.K0);
        le9.q(m, 17, null, 2131750818);
        linearLayout.addView(m, zdf.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        f71 f71Var = new f71(this.K0, context, true);
        f71Var.i(on6.M0(2131750828, null), false, true);
        f71Var.setOnClickListener(new kk3(this, (byte) 10));
        frameLayout2.addView(f71Var, zdf.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.v0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        m7c.h(j6c.b5, null, frameLayout2);
        this.b.addView(frameLayout2, zdf.e(-1, -2, 87));
        ((md4) this.S1).O(false);
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        switch (this.R1) {
            case 0:
                md4 md4Var = new md4(bn9Var, getContext(), this.a, 0, true, new ob2(this, (byte) 28), this.K0, (byte) 0);
                this.S1 = md4Var;
                return md4Var;
            default:
                ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, false, new bhb(this, (byte) 13), this.K0);
                this.T1 = kscVar;
                kscVar.r = false;
                return kscVar;
        }
    }

    @Override
    public final CharSequence E0() {
        switch (this.R1) {
            case 0:
                return on6.M0(2131750819, null);
            default:
                return on6.M0(2131750466, null);
        }
    }

    public pd4(f6c f6cVar, Context context, boolean z) {
        super(f6cVar, context, z);
    }
}
