package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class p61 extends FrameLayout implements qrb {
    public final zc a;
    public final hn b;
    public final hn c;

    public p61(Context context) {
        super(context);
        zc zcVar = new zc((byte) 6, context, this);
        this.a = zcVar;
        int i = xrb.Fi;
        zcVar.setBackground(prb.f(i, 24.0f));
        zcVar.setImportantForAccessibility(1);
        c3f.b(zcVar, 0.02f, 1.2f);
        if (xd6.a0) {
            TextView textView = new TextView(context);
            textView.setText(xd6.M0(2131752055, null));
            textView.setGravity(17);
            ls2.s(textView, 1, 14.0f);
            vsb.X(textView, xrb.Ji, null);
            zcVar.addView(textView, rwe.e(-2, -1, 17));
        }
        hn hnVar = new hn(true, true, true);
        this.b = hnVar;
        v43 v43Var = v43.h;
        hnVar.n(0.25f, 300L, v43Var);
        hnVar.setCallback(zcVar);
        hnVar.w(hl.M(14.0f));
        hnVar.t(xd6.M0(2131752055, null), true, true);
        hnVar.b = 5;
        hnVar.x(hl.o());
        int i2 = xrb.Ji;
        hnVar.u(xrb.w0(null, i2, false));
        hn hnVar2 = new hn(true, true, true);
        this.c = hnVar2;
        hnVar2.n(0.25f, 300L, v43Var);
        hnVar2.setCallback(zcVar);
        hnVar2.w(hl.M(14.0f));
        hnVar2.x(hl.o());
        hnVar2.u(xrb.v(xrb.w0(null, i, false), xrb.p1(0.7f, xrb.w0(null, i2, false))));
        hnVar2.t("", true, true);
        zcVar.setContentDescription(TextUtils.concat(hnVar.i, "\t", hnVar2.i));
        addView(zcVar, rwe.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = xd6.M0(2131752055, null);
        } else {
            M0 = xd6.M0(2131752007, null);
        }
        hn hnVar = this.b;
        hnVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = hl.j0(j, false, false);
        }
        hn hnVar2 = this.c;
        hnVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        zc zcVar = this.a;
        zcVar.invalidate();
        zcVar.setContentDescription(TextUtils.concat(hnVar.i, "\t", hnVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Fi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDisabled(boolean z) {
        float f;
        zc zcVar = this.a;
        zcVar.animate().cancel();
        ViewPropertyAnimator animate = zcVar.animate();
        if (z) {
            f = 0.65f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        zcVar.setClickable(!z);
    }

    @Override
    public final void updateColors() {
        try {
            hn hnVar = this.b;
            if (hnVar != null) {
                hnVar.u(xrb.w0(null, xrb.Ji, false));
            }
            hn hnVar2 = this.c;
            if (hnVar2 != null) {
                hnVar2.u(xrb.v(xrb.w0(null, xrb.Fi, false), xrb.p1(0.7f, xrb.w0(null, xrb.Ji, false))));
            }
            zc zcVar = this.a;
            if (zcVar != null) {
                zcVar.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
