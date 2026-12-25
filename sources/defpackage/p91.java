package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class p91 extends FrameLayout implements w6c {
    public final me a;
    public final jp b;
    public final jp c;

    public p91(Context context) {
        super(context);
        me meVar = new me((byte) 6, context, this);
        this.a = meVar;
        int i = d7c.xi;
        meVar.setBackground(v6c.f(i, 24.0f));
        meVar.setImportantForAccessibility(1);
        slf.b(meVar, 0.02f, 1.2f);
        if (uo6.a0) {
            TextView textView = new TextView(context);
            textView.setText(uo6.M0(2131752021, null));
            textView.setGravity(17);
            yw2.t(textView, 1, 14.0f);
            f8c.X(textView, d7c.Bi, null);
            meVar.addView(textView, eff.e(-2, -1, 17));
        }
        jp jpVar = new jp(true, true, true);
        this.b = jpVar;
        k93 k93Var = k93.h;
        jpVar.n(0.25f, 300L, k93Var);
        jpVar.setCallback(meVar);
        jpVar.w(cn.M(14.0f));
        jpVar.t(uo6.M0(2131752021, null), true, true);
        jpVar.b = 5;
        jpVar.x(cn.o());
        int i2 = d7c.Bi;
        jpVar.u(d7c.v0(null, i2, false));
        jp jpVar2 = new jp(true, true, true);
        this.c = jpVar2;
        jpVar2.n(0.25f, 300L, k93Var);
        jpVar2.setCallback(meVar);
        jpVar2.w(cn.M(14.0f));
        jpVar2.x(cn.o());
        jpVar2.u(d7c.s(d7c.v0(null, i, false), d7c.q1(0.7f, d7c.v0(null, i2, false))));
        jpVar2.t("", true, true);
        meVar.setContentDescription(TextUtils.concat(jpVar.i, "\t", jpVar2.i));
        addView(meVar, eff.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = uo6.M0(2131752021, null);
        } else {
            M0 = uo6.M0(2131751973, null);
        }
        jp jpVar = this.b;
        jpVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = cn.j0(j, false, false);
        }
        jp jpVar2 = this.c;
        jpVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        me meVar = this.a;
        meVar.invalidate();
        meVar.setContentDescription(TextUtils.concat(jpVar.i, "\t", jpVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.xi));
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
            jp jpVar = this.b;
            if (jpVar != null) {
                jpVar.u(d7c.v0(null, d7c.Bi, false));
            }
            jp jpVar2 = this.c;
            if (jpVar2 != null) {
                jpVar2.u(d7c.s(d7c.v0(null, d7c.xi, false), d7c.q1(0.7f, d7c.v0(null, d7c.Bi, false))));
            }
            me meVar = this.a;
            if (meVar != null) {
                meVar.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
