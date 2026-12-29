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
public final class kc extends kt7 implements ax7 {
    public final nc V1;
    public final hz8 W1;
    public final boolean X1;
    public final jc Y1;
    public final l8f Z1;
    public final l8f a2;
    public final FrameLayout b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final TextView e2;
    public final qx3 f2;
    public final TextView g2;
    public final FrameLayout h2;
    public final w61 i2;
    public t7d j2;
    public boolean k2;

    public kc(android.app.Activity r26, int r27, defpackage.hz8 r28, defpackage.ule r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc.<init>(android.app.Activity, int, hz8, ule):void");
    }

    public final void V0() {
        if (this.j2 != null && !this.k2) {
            String trim = this.f2.getText().toString().trim();
            if (!TextUtils.isEmpty(trim)) {
                this.k2 = true;
                String M0 = fj6.M0(2131754281, null);
                w61 w61Var = this.i2;
                w61Var.i(M0, true, true);
                w61Var.setLoading(true);
                Z0();
                String str = this.j2.id;
                x0 x0Var = new x0(this, str, (byte) 1);
                nc ncVar = this.V1;
                ncVar.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.provider = str;
                tLMethod.key = trim;
                ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(tLMethod, new lc((byte) 0), new kg2(ncVar, x0Var, (byte) 1));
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
            imageView.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.A6, this.K0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(yle.d0(yle.u0(yle.c6, this.K0), 1, -1));
            imageView.setOnClickListener(gcVar);
            u0i.a(imageView);
            if (fj6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            frameLayout.addView(imageView, euh.d(48, 48.0f, i | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setTextColor(yle.u0(yle.A6, this.K0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (gcVar != null) {
            f = 60.0f;
        } else {
            f = 22.0f;
        }
        frameLayout.addView(textView, euh.d(-1, -2.0f, 23, f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(nm.M(56.0f));
        return frameLayout;
    }

    public final l8f X0(Activity activity, nbf nbfVar, l0 l0Var) {
        l8f l8fVar = new l8f(activity, this.a, 0, true, nbfVar, l0Var, null, this.K0);
        l8fVar.j3.r = false;
        l8fVar.z1();
        l8fVar.setNestedScrollingEnabled(false);
        l8fVar.setOverScrollMode(2);
        l8fVar.setItemAnimator(null);
        return l8fVar;
    }

    public final void Y0(boolean z) {
        float f;
        ViewPropertyAnimator animate = this.e2.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        nu8.t(animate, f, 220L);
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
        if (i == ex7.g4) {
            this.Z1.j3.O(false);
        }
    }

    @Override
    public final void dismiss() {
        ex7.f(this.a).n(this, ex7.g4);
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
        ex7.f(this.a).b(this, ex7.g4);
    }
}
