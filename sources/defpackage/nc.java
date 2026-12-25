package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tlgen.TLMethod_agent_connect;
public final class nc extends az7 implements r28 {
    public final qc V1;
    public final j59 W1;
    public final boolean X1;
    public final mc Y1;
    public final ptc Z1;
    public final ptc a2;
    public final FrameLayout b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final TextView e2;
    public final t04 f2;
    public final TextView g2;
    public final FrameLayout h2;
    public final d81 i2;
    public TL_agent.agentProvider j2;
    public boolean k2;

    public nc(android.app.Activity r25, int r26, defpackage.j59 r27, defpackage.z6c r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc.<init>(android.app.Activity, int, j59, z6c):void");
    }

    public final void V0() {
        if (this.j2 != null && !this.k2) {
            String trim = this.f2.getText().toString().trim();
            if (!TextUtils.isEmpty(trim)) {
                this.k2 = true;
                String M0 = uo6.M0(2131754281, null);
                d81 d81Var = this.i2;
                d81Var.i(M0, true, true);
                d81Var.setLoading(true);
                Z0();
                String str = this.j2.id;
                x0 x0Var = new x0(this, str, (byte) 1);
                qc qcVar = this.V1;
                qcVar.getClass();
                TLMethod_agent_connect tLMethod_agent_connect = new TLMethod_agent_connect();
                tLMethod_agent_connect.provider = str;
                tLMethod_agent_connect.key = trim;
                ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(tLMethod_agent_connect, new oc((byte) 0), new cj2(qcVar, x0Var, (byte) 1));
            }
        }
    }

    public final FrameLayout W0(Activity activity, String str, ic icVar) {
        float f;
        int i;
        FrameLayout frameLayout = new FrameLayout(activity);
        if (icVar != null) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231249);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.A6, this.K0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(d7c.d0(d7c.u0(d7c.c6, this.K0), 1, -1));
            imageView.setOnClickListener(icVar);
            slf.a(imageView);
            if (uo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            frameLayout.addView(imageView, eff.d(48, 48.0f, i | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setTextColor(d7c.u0(d7c.A6, this.K0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (icVar != null) {
            f = 60.0f;
        } else {
            f = 22.0f;
        }
        frameLayout.addView(textView, eff.d(-1, -2.0f, 23, f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(cn.M(56.0f));
        return frameLayout;
    }

    public final ptc X0(Activity activity, vwc vwcVar, l0 l0Var) {
        ptc ptcVar = new ptc(activity, this.a, 0, true, vwcVar, l0Var, null, this.K0);
        ptcVar.j3.r = false;
        ptcVar.z1();
        ptcVar.setNestedScrollingEnabled(false);
        ptcVar.setOverScrollMode(2);
        ptcVar.setItemAnimator(null);
        return ptcVar;
    }

    public final void Y0(boolean z) {
        float f;
        ViewPropertyAnimator animate = this.e2.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        k09.t(animate, f, 220L);
    }

    public final void Z0() {
        boolean z;
        if (!this.k2 && !TextUtils.isEmpty(this.f2.getText().toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        this.i2.setEnabled(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.g4) {
            this.Z1.j3.O(false);
        }
    }

    @Override
    public final void dismiss() {
        v28.f(this.a).n(this, v28.g4);
        cn.x1(this.f2.d);
        super.dismiss();
    }

    @Override
    public final void onBackPressed() {
        mc mcVar = this.Y1;
        if (mcVar.b && !this.X1) {
            if (this.k2) {
                return;
            }
            cn.x1(this.f2.d);
            mcVar.b(0, true);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void show() {
        super.show();
        v28.f(this.a).b(this, v28.g4);
    }
}
