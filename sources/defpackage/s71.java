package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class s71 extends FrameLayout implements kvb {
    public final ld a;
    public final zn b;
    public final zn c;

    public s71(Context context) {
        super(context);
        ld ldVar = new ld((byte) 6, context, this);
        this.a = ldVar;
        int i = svb.Di;
        ldVar.setBackground(jvb.f(i, 24.0f));
        ldVar.setImportantForAccessibility(1);
        b7f.b(ldVar, 0.02f, 1.2f);
        if (fg6.a0) {
            TextView textView = new TextView(context);
            textView.setText(fg6.M0(2131752056, null));
            textView.setGravity(17);
            gu2.s(textView, 1, 14.0f);
            qwb.X(textView, svb.Hi, null);
            ldVar.addView(textView, n0f.e(-2, -1, 17));
        }
        zn znVar = new zn(true, true, true);
        this.b = znVar;
        n63 n63Var = n63.h;
        znVar.n(0.25f, 300L, n63Var);
        znVar.setCallback(ldVar);
        znVar.w(ul.M(14.0f));
        znVar.t(fg6.M0(2131752056, null), true, true);
        znVar.b = 5;
        znVar.x(ul.o());
        int i2 = svb.Hi;
        znVar.u(svb.x0(null, i2, false));
        zn znVar2 = new zn(true, true, true);
        this.c = znVar2;
        znVar2.n(0.25f, 300L, n63Var);
        znVar2.setCallback(ldVar);
        znVar2.w(ul.M(14.0f));
        znVar2.x(ul.o());
        znVar2.u(svb.v(svb.x0(null, i, false), svb.r1(0.7f, svb.x0(null, i2, false))));
        znVar2.t("", true, true);
        ldVar.setContentDescription(TextUtils.concat(znVar.i, "\t", znVar2.i));
        addView(ldVar, n0f.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = fg6.M0(2131752056, null);
        } else {
            M0 = fg6.M0(2131752008, null);
        }
        zn znVar = this.b;
        znVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = ul.j0(j, false, false);
        }
        zn znVar2 = this.c;
        znVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        ld ldVar = this.a;
        ldVar.invalidate();
        ldVar.setContentDescription(TextUtils.concat(znVar.i, "\t", znVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Di));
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
            zn znVar = this.b;
            if (znVar != null) {
                znVar.u(svb.x0(null, svb.Hi, false));
            }
            zn znVar2 = this.c;
            if (znVar2 != null) {
                znVar2.u(svb.v(svb.x0(null, svb.Di, false), svb.r1(0.7f, svb.x0(null, svb.Hi, false))));
            }
            ld ldVar = this.a;
            if (ldVar != null) {
                ldVar.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
