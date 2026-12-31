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
public final class lc extends ep7 implements ss7 {
    public final oc V1;
    public final gu8 W1;
    public final boolean X1;
    public final kc Y1;
    public final pgf Z1;
    public final pgf a2;
    public final FrameLayout b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final TextView e2;
    public final zv3 f2;
    public final TextView g2;
    public final FrameLayout h2;
    public final k61 i2;
    public vfd j2;
    public boolean k2;

    public lc(android.app.Activity r26, int r27, defpackage.gu8 r28, defpackage.wue r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc.<init>(android.app.Activity, int, gu8, wue):void");
    }

    public final void V0() {
        if (this.j2 != null && !this.k2) {
            String trim = this.f2.getText().toString().trim();
            if (!TextUtils.isEmpty(trim)) {
                this.k2 = true;
                String M0 = rf6.M0(2131754281, null);
                k61 k61Var = this.i2;
                k61Var.i(M0, true, true);
                k61Var.setLoading(true);
                Z0();
                String str = this.j2.id;
                x0 x0Var = new x0(this, str, (byte) 1);
                oc ocVar = this.V1;
                ocVar.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.provider = str;
                tLMethod.key = trim;
                ConnectionsManager.getInstance(ocVar.a).sendRequestTyped(tLMethod, new mc((byte) 0), new ye2(ocVar, x0Var, (byte) 1));
            }
        }
    }

    public final FrameLayout W0(Activity activity, String str, hc hcVar) {
        float f;
        int i;
        FrameLayout frameLayout = new FrameLayout(activity);
        if (hcVar != null) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231249);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.A6, this.K0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(ave.d0(ave.u0(ave.c6, this.K0), 1, -1));
            imageView.setOnClickListener(hcVar);
            u8i.a(imageView);
            if (rf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            frameLayout.addView(imageView, g2i.d(48, 48.0f, i | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setTextColor(ave.u0(ave.A6, this.K0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (hcVar != null) {
            f = 60.0f;
        } else {
            f = 22.0f;
        }
        frameLayout.addView(textView, g2i.d(-1, -2.0f, 23, f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(pm.M(56.0f));
        return frameLayout;
    }

    public final pgf X0(Activity activity, rjf rjfVar, l0 l0Var) {
        pgf pgfVar = new pgf(activity, this.a, 0, true, rjfVar, l0Var, null, this.K0);
        pgfVar.j3.r = false;
        pgfVar.z1();
        pgfVar.setNestedScrollingEnabled(false);
        pgfVar.setOverScrollMode(2);
        pgfVar.setItemAnimator(null);
        return pgfVar;
    }

    public final void Y0(boolean z) {
        float f;
        ViewPropertyAnimator animate = this.e2.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        qp8.t(animate, f, 220L);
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
        if (i == ws7.g4) {
            this.Z1.j3.O(false);
        }
    }

    @Override
    public final void dismiss() {
        ws7.f(this.a).n(this, ws7.g4);
        pm.x1(this.f2.d);
        super.dismiss();
    }

    @Override
    public final void onBackPressed() {
        kc kcVar = this.Y1;
        if (kcVar.b && !this.X1) {
            if (this.k2) {
                return;
            }
            pm.x1(this.f2.d);
            kcVar.b(0, true);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void show() {
        super.show();
        ws7.f(this.a).b(this, ws7.g4);
    }
}
