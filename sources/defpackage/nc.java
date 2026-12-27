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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_agent;
public final class nc extends lz7 implements a38 {
    public final qc V1;
    public final d69 W1;
    public final boolean X1;
    public final mc Y1;
    public final cee Z1;
    public final cee a2;
    public final FrameLayout b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final TextView e2;
    public final q04 f2;
    public final TextView g2;
    public final FrameLayout h2;
    public final z71 i2;
    public TL_agent.agentProvider j2;
    public boolean k2;

    public nc(android.app.Activity r25, int r26, defpackage.d69 r27, defpackage.krd r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc.<init>(android.app.Activity, int, d69, krd):void");
    }

    public final void V0() {
        if (this.j2 != null && !this.k2) {
            String trim = this.f2.getText().toString().trim();
            if (!TextUtils.isEmpty(trim)) {
                this.k2 = true;
                String M0 = qo6.M0(2131754281, null);
                z71 z71Var = this.i2;
                z71Var.i(M0, true, true);
                z71Var.setLoading(true);
                Z0();
                String str = this.j2.id;
                x0 x0Var = new x0(this, str, (byte) 1);
                qc qcVar = this.V1;
                qcVar.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.provider = str;
                tLMethod.key = trim;
                ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(tLMethod, new oc((byte) 0), new vi2(qcVar, x0Var, (byte) 1));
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
            imageView.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.A6, this.K0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(ord.d0(ord.u0(ord.c6, this.K0), 1, -1));
            imageView.setOnClickListener(icVar);
            m6h.a(imageView);
            if (qo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            frameLayout.addView(imageView, tzg.d(48, 48.0f, i | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setTextColor(ord.u0(ord.A6, this.K0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (icVar != null) {
            f = 60.0f;
        } else {
            f = 22.0f;
        }
        frameLayout.addView(textView, tzg.d(-1, -2.0f, 23, f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(an.M(56.0f));
        return frameLayout;
    }

    public final cee X0(Activity activity, jhe jheVar, l0 l0Var) {
        cee ceeVar = new cee(activity, this.a, 0, true, jheVar, l0Var, null, this.K0);
        ceeVar.j3.r = false;
        ceeVar.z1();
        ceeVar.setNestedScrollingEnabled(false);
        ceeVar.setOverScrollMode(2);
        ceeVar.setItemAnimator(null);
        return ceeVar;
    }

    public final void Y0(boolean z) {
        float f;
        ViewPropertyAnimator animate = this.e2.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        g19.t(animate, f, 220L);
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
        if (i == e38.g4) {
            this.Z1.j3.O(false);
        }
    }

    @Override
    public final void dismiss() {
        e38.f(this.a).n(this, e38.g4);
        an.x1(this.f2.d);
        super.dismiss();
    }

    @Override
    public final void onBackPressed() {
        mc mcVar = this.Y1;
        if (mcVar.b && !this.X1) {
            if (this.k2) {
                return;
            }
            an.x1(this.f2.d);
            mcVar.b(0, true);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void show() {
        super.show();
        e38.f(this.a).b(this, e38.g4);
    }
}
