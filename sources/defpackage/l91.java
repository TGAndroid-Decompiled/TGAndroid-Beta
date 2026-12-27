package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class l91 extends FrameLayout implements hrd {
    public final me a;
    public final hp b;
    public final hp c;

    public l91(Context context) {
        super(context);
        me meVar = new me((byte) 6, context, this);
        this.a = meVar;
        int i = ord.xi;
        meVar.setBackground(grd.f(i, 24.0f));
        meVar.setImportantForAccessibility(1);
        m6h.b(meVar, 0.02f, 1.2f);
        if (qo6.a0) {
            TextView textView = new TextView(context);
            textView.setText(qo6.M0(2131752021, null));
            textView.setGravity(17);
            sw2.t(textView, 1, 14.0f);
            qsd.X(textView, ord.Bi, null);
            meVar.addView(textView, tzg.e(-2, -1, 17));
        }
        hp hpVar = new hp(true, true, true);
        this.b = hpVar;
        d93 d93Var = d93.h;
        hpVar.n(0.25f, 300L, d93Var);
        hpVar.setCallback(meVar);
        hpVar.w(an.M(14.0f));
        hpVar.t(qo6.M0(2131752021, null), true, true);
        hpVar.b = 5;
        hpVar.x(an.o());
        int i2 = ord.Bi;
        hpVar.u(ord.v0(null, i2, false));
        hp hpVar2 = new hp(true, true, true);
        this.c = hpVar2;
        hpVar2.n(0.25f, 300L, d93Var);
        hpVar2.setCallback(meVar);
        hpVar2.w(an.M(14.0f));
        hpVar2.x(an.o());
        hpVar2.u(ord.s(ord.v0(null, i, false), ord.q1(0.7f, ord.v0(null, i2, false))));
        hpVar2.t("", true, true);
        meVar.setContentDescription(TextUtils.concat(hpVar.i, "\t", hpVar2.i));
        addView(meVar, tzg.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = qo6.M0(2131752021, null);
        } else {
            M0 = qo6.M0(2131751973, null);
        }
        hp hpVar = this.b;
        hpVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = an.j0(j, false, false);
        }
        hp hpVar2 = this.c;
        hpVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        me meVar = this.a;
        meVar.invalidate();
        meVar.setContentDescription(TextUtils.concat(hpVar.i, "\t", hpVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.xi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDisabled(boolean z) {
        float f;
        me meVar = this.a;
        meVar.animate().cancel();
        ViewPropertyAnimator animate = meVar.animate();
        if (z) {
            f = 0.65f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        meVar.setClickable(!z);
    }

    @Override
    public final void updateColors() {
        try {
            hp hpVar = this.b;
            if (hpVar != null) {
                hpVar.u(ord.v0(null, ord.Bi, false));
            }
            hp hpVar2 = this.c;
            if (hpVar2 != null) {
                hpVar2.u(ord.s(ord.v0(null, ord.xi, false), ord.q1(0.7f, ord.v0(null, ord.Bi, false))));
            }
            me meVar = this.a;
            if (meVar != null) {
                meVar.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
