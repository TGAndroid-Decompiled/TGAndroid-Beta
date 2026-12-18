package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class r81 extends FrameLayout implements c6c {
    public final ld a;
    public final jo b;
    public final jo c;

    public r81(Context context) {
        super(context);
        ld ldVar = new ld((byte) 6, context, this);
        this.a = ldVar;
        int i = j6c.xi;
        ldVar.setBackground(b6c.f(i, 24.0f));
        ldVar.setImportantForAccessibility(1);
        nkf.b(ldVar, 0.02f, 1.2f);
        if (on6.a0) {
            TextView textView = new TextView(context);
            textView.setText(on6.M0(2131752057, null));
            textView.setGravity(17);
            xv2.t(textView, 1, 14.0f);
            m7c.X(textView, j6c.Bi, null);
            ldVar.addView(textView, zdf.e(-2, -1, 17));
        }
        jo joVar = new jo(true, true, true);
        this.b = joVar;
        i83 i83Var = i83.h;
        joVar.n(0.25f, 300L, i83Var);
        joVar.setCallback(ldVar);
        joVar.w(cm.M(14.0f));
        joVar.t(on6.M0(2131752057, null), true, true);
        joVar.b = 5;
        joVar.x(cm.o());
        int i2 = j6c.Bi;
        joVar.u(j6c.v0(null, i2, false));
        jo joVar2 = new jo(true, true, true);
        this.c = joVar2;
        joVar2.n(0.25f, 300L, i83Var);
        joVar2.setCallback(ldVar);
        joVar2.w(cm.M(14.0f));
        joVar2.x(cm.o());
        joVar2.u(j6c.s(j6c.v0(null, i, false), j6c.p1(0.7f, j6c.v0(null, i2, false))));
        joVar2.t("", true, true);
        ldVar.setContentDescription(TextUtils.concat(joVar.i, "\t", joVar2.i));
        addView(ldVar, zdf.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = on6.M0(2131752057, null);
        } else {
            M0 = on6.M0(2131752009, null);
        }
        jo joVar = this.b;
        joVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = cm.j0(j, false, false);
        }
        jo joVar2 = this.c;
        joVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        ld ldVar = this.a;
        ldVar.invalidate();
        ldVar.setContentDescription(TextUtils.concat(joVar.i, "\t", joVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.xi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDisabled(boolean z) {
        float f;
        ld ldVar = this.a;
        ldVar.animate().cancel();
        ViewPropertyAnimator animate = ldVar.animate();
        if (z) {
            f = 0.65f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        ldVar.setClickable(!z);
    }

    @Override
    public final void updateColors() {
        try {
            jo joVar = this.b;
            if (joVar != null) {
                joVar.u(j6c.v0(null, j6c.Bi, false));
            }
            jo joVar2 = this.c;
            if (joVar2 != null) {
                joVar2.u(j6c.s(j6c.v0(null, j6c.xi, false), j6c.p1(0.7f, j6c.v0(null, j6c.Bi, false))));
            }
            ld ldVar = this.a;
            if (ldVar != null) {
                ldVar.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
