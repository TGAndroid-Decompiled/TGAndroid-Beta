package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class v71 extends FrameLayout implements tue {
    public final ke a;
    public final wo b;
    public final wo c;

    public v71(Context context) {
        super(context);
        ke keVar = new ke((byte) 7, context, this);
        this.a = keVar;
        int i = ave.xi;
        keVar.setBackground(sue.f(i, 24.0f));
        keVar.setImportantForAccessibility(1);
        u8i.b(keVar, 0.02f, 1.2f);
        if (rf6.a0) {
            TextView textView = new TextView(context);
            textView.setText(rf6.M0(2131752021, null));
            textView.setGravity(17);
            os2.t(textView, 1, 14.0f);
            bwe.X(textView, ave.Bi, null);
            keVar.addView(textView, g2i.e(-2, -1, 17));
        }
        wo woVar = new wo(true, true, true);
        this.b = woVar;
        t43 t43Var = t43.h;
        woVar.n(0.25f, 300L, t43Var);
        woVar.setCallback(keVar);
        woVar.w(pm.M(14.0f));
        woVar.t(rf6.M0(2131752021, null), true, true);
        woVar.b = 5;
        woVar.x(pm.o());
        int i2 = ave.Bi;
        woVar.u(ave.v0(null, i2, false));
        wo woVar2 = new wo(true, true, true);
        this.c = woVar2;
        woVar2.n(0.25f, 300L, t43Var);
        woVar2.setCallback(keVar);
        woVar2.w(pm.M(14.0f));
        woVar2.x(pm.o());
        woVar2.u(ave.s(ave.v0(null, i, false), ave.q1(0.7f, ave.v0(null, i2, false))));
        woVar2.t("", true, true);
        keVar.setContentDescription(TextUtils.concat(woVar.i, "\t", woVar2.i));
        addView(keVar, g2i.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = rf6.M0(2131752021, null);
        } else {
            M0 = rf6.M0(2131751973, null);
        }
        wo woVar = this.b;
        woVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = pm.j0(j, false, false);
        }
        wo woVar2 = this.c;
        woVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        ke keVar = this.a;
        keVar.invalidate();
        keVar.setContentDescription(TextUtils.concat(woVar.i, "\t", woVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.xi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDisabled(boolean z) {
        float f;
        ke keVar = this.a;
        keVar.animate().cancel();
        ViewPropertyAnimator animate = keVar.animate();
        if (z) {
            f = 0.65f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        keVar.setClickable(!z);
    }

    @Override
    public final void updateColors() {
        try {
            wo woVar = this.b;
            if (woVar != null) {
                woVar.u(ave.v0(null, ave.Bi, false));
            }
            wo woVar2 = this.c;
            if (woVar2 != null) {
                woVar2.u(ave.s(ave.v0(null, ave.xi, false), ave.q1(0.7f, ave.v0(null, ave.Bi, false))));
            }
            ke keVar = this.a;
            if (keVar != null) {
                keVar.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
