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
public final class kc extends pn7 implements kp7 {
    public final nc W1;
    public final tr8 X1;
    public final boolean Y1;
    public final jc Z1;
    public final scc a2;
    public final scc b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final FrameLayout e2;
    public final TextView f2;
    public final iv3 g2;
    public final TextView h2;
    public final FrameLayout i2;
    public final c61 j2;
    public TL_agent.agentProvider k2;
    public boolean l2;

    public kc(android.app.Activity r25, int r26, defpackage.tr8 r27, defpackage.wqb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc.<init>(android.app.Activity, int, tr8, wqb):void");
    }

    public final void a1() {
        if (this.k2 != null && !this.l2) {
            String trim = this.g2.getText().toString().trim();
            if (!TextUtils.isEmpty(trim)) {
                this.l2 = true;
                String M0 = nd6.M0(2131754289, null);
                c61 c61Var = this.j2;
                c61Var.i(M0, true, true);
                c61Var.setLoading(true);
                e1();
                String str = this.k2.id;
                y0 y0Var = new y0(this, str, (byte) 1);
                nc ncVar = this.W1;
                ncVar.getClass();
                TL_agent.connect connectVar = new TL_agent.connect();
                connectVar.provider = str;
                connectVar.key = trim;
                ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(connectVar, new lc((byte) 0), new wf2(ncVar, y0Var, (byte) 1));
            }
        }
    }

    public final FrameLayout b1(Activity activity, String str, fc fcVar) {
        float f;
        int i;
        FrameLayout frameLayout = new FrameLayout(activity);
        if (fcVar != null) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231244);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.G6, this.J0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(brb.f0(brb.v0(brb.i6, this.J0), 1, -1));
            imageView.setOnClickListener(fcVar);
            s1f.a(imageView);
            if (nd6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            frameLayout.addView(imageView, dve.d(48, 48.0f, i | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setTextColor(brb.v0(brb.G6, this.J0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (fcVar != null) {
            f = 60.0f;
        } else {
            f = 22.0f;
        }
        frameLayout.addView(textView, dve.d(-1, -2.0f, 23, f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(hm.L(56.0f));
        return frameLayout;
    }

    public final scc c1(Activity activity, kfc kfcVar, m0 m0Var) {
        scc sccVar = new scc(activity, this.a, 0, true, kfcVar, m0Var, null, this.J0);
        sccVar.g3.r = false;
        sccVar.t1();
        sccVar.setNestedScrollingEnabled(false);
        sccVar.setOverScrollMode(2);
        sccVar.setItemAnimator(null);
        return sccVar;
    }

    public final void d1(boolean z) {
        float f;
        ViewPropertyAnimator animate = this.f2.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        um8.s(animate, f, 220L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.b4) {
            this.a2.g3.O(false);
        }
    }

    @Override
    public final void dismiss() {
        op7.f(this.a).n(this, op7.b4);
        hm.t1(this.g2.d);
        super.dismiss();
    }

    public final void e1() {
        boolean z;
        if (!this.l2 && !TextUtils.isEmpty(this.g2.getText().toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        this.j2.setEnabled(z);
    }

    @Override
    public final void onBackPressed() {
        jc jcVar = this.Z1;
        if (jcVar.b && !this.Y1) {
            if (this.l2) {
                return;
            }
            hm.t1(this.g2.d);
            jcVar.b(0, true);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void show() {
        super.show();
        op7.f(this.a).b(this, op7.b4);
    }
}
