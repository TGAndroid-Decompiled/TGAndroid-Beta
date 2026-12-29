package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class h81 extends FrameLayout implements rle {
    public final ie a;
    public final uo b;
    public final uo c;

    public h81(Context context) {
        super(context);
        ie ieVar = new ie((byte) 7, context, this);
        this.a = ieVar;
        int i = yle.xi;
        ieVar.setBackground(qle.f(i, 24.0f));
        ieVar.setImportantForAccessibility(1);
        u0i.b(ieVar, 0.02f, 1.2f);
        if (fj6.a0) {
            TextView textView = new TextView(context);
            textView.setText(fj6.M0(2131752021, null));
            textView.setGravity(17);
            eu2.t(textView, 1, 14.0f);
            ane.X(textView, yle.Bi, null);
            ieVar.addView(textView, euh.e(-2, -1, 17));
        }
        uo uoVar = new uo(true, true, true);
        this.b = uoVar;
        i63 i63Var = i63.h;
        uoVar.n(0.25f, 300L, i63Var);
        uoVar.setCallback(ieVar);
        uoVar.w(nm.M(14.0f));
        uoVar.t(fj6.M0(2131752021, null), true, true);
        uoVar.b = 5;
        uoVar.x(nm.o());
        int i2 = yle.Bi;
        uoVar.u(yle.v0(null, i2, false));
        uo uoVar2 = new uo(true, true, true);
        this.c = uoVar2;
        uoVar2.n(0.25f, 300L, i63Var);
        uoVar2.setCallback(ieVar);
        uoVar2.w(nm.M(14.0f));
        uoVar2.x(nm.o());
        uoVar2.u(yle.s(yle.v0(null, i, false), yle.q1(0.7f, yle.v0(null, i2, false))));
        uoVar2.t("", true, true);
        ieVar.setContentDescription(TextUtils.concat(uoVar.i, "\t", uoVar2.i));
        addView(ieVar, euh.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = fj6.M0(2131752021, null);
        } else {
            M0 = fj6.M0(2131751973, null);
        }
        uo uoVar = this.b;
        uoVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = nm.j0(j, false, false);
        }
        uo uoVar2 = this.c;
        uoVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        ie ieVar = this.a;
        ieVar.invalidate();
        ieVar.setContentDescription(TextUtils.concat(uoVar.i, "\t", uoVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.xi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDisabled(boolean z) {
        float f;
        ie ieVar = this.a;
        ieVar.animate().cancel();
        ViewPropertyAnimator animate = ieVar.animate();
        if (z) {
            f = 0.65f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        ieVar.setClickable(!z);
    }

    @Override
    public final void updateColors() {
        try {
            uo uoVar = this.b;
            if (uoVar != null) {
                uoVar.u(yle.v0(null, yle.Bi, false));
            }
            uo uoVar2 = this.c;
            if (uoVar2 != null) {
                uoVar2.u(yle.s(yle.v0(null, yle.xi, false), yle.q1(0.7f, yle.v0(null, yle.Bi, false))));
            }
            ie ieVar = this.a;
            if (ieVar != null) {
                ieVar.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
