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
public final class kc extends fs7 implements uv7 {
    public final nc V1;
    public final px8 W1;
    public final boolean X1;
    public final jc Y1;
    public final t4f Z1;
    public final t4f a2;
    public final FrameLayout b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final TextView e2;
    public final px3 f2;
    public final TextView g2;
    public final FrameLayout h2;
    public final v61 i2;
    public z4d j2;
    public boolean k2;

    public kc(android.app.Activity r26, int r27, defpackage.px8 r28, defpackage.wie r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc.<init>(android.app.Activity, int, px8, wie):void");
    }

    public final void V0() {
        if (this.j2 != null && !this.k2) {
            String trim = this.f2.getText().toString().trim();
            if (!TextUtils.isEmpty(trim)) {
                this.k2 = true;
                String M0 = ki6.M0(2131754281, null);
                v61 v61Var = this.i2;
                v61Var.i(M0, true, true);
                v61Var.setLoading(true);
                Z0();
                String str = this.j2.id;
                x0 x0Var = new x0(this, str, (byte) 1);
                nc ncVar = this.V1;
                ncVar.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.provider = str;
                tLMethod.key = trim;
                ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(tLMethod, new lc((byte) 0), new jg2(ncVar, x0Var, (byte) 1));
            }
        }
    }

    public final FrameLayout W0(Activity activity, String str, gc gcVar) {
        float f;
        int i;
        FrameLayout frameLayout = new FrameLayout(activity);
        if (gcVar != null) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231249);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.A6, this.K0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(aje.d0(aje.u0(aje.c6, this.K0), 1, -1));
            imageView.setOnClickListener(gcVar);
            cxh.a(imageView);
            if (ki6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            frameLayout.addView(imageView, nqh.d(48, 48.0f, i | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setTextColor(aje.u0(aje.A6, this.K0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (gcVar != null) {
            f = 60.0f;
        } else {
            f = 22.0f;
        }
        frameLayout.addView(textView, nqh.d(-1, -2.0f, 23, f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(nm.M(56.0f));
        return frameLayout;
    }

    public final t4f X0(Activity activity, w7f w7fVar, l0 l0Var) {
        t4f t4fVar = new t4f(activity, this.a, 0, true, w7fVar, l0Var, null, this.K0);
        t4fVar.j3.r = false;
        t4fVar.z1();
        t4fVar.setNestedScrollingEnabled(false);
        t4fVar.setOverScrollMode(2);
        t4fVar.setItemAnimator(null);
        return t4fVar;
    }

    public final void Y0(boolean z) {
        float f;
        ViewPropertyAnimator animate = this.e2.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        vs8.t(animate, f, 220L);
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
        if (i == yv7.g4) {
            this.Z1.j3.O(false);
        }
    }

    @Override
    public final void dismiss() {
        yv7.f(this.a).n(this, yv7.g4);
        nm.x1(this.f2.d);
        super.dismiss();
    }

    @Override
    public final void onBackPressed() {
        jc jcVar = this.Y1;
        if (jcVar.b && !this.X1) {
            if (this.k2) {
                return;
            }
            nm.x1(this.f2.d);
            jcVar.b(0, true);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void show() {
        super.show();
        yv7.f(this.a).b(this, yv7.g4);
    }
}
