package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class m71 extends FrameLayout implements otb {
    public final gd a;
    public final tn b;
    public final tn c;

    public m71(Context context) {
        super(context);
        gd gdVar = new gd((byte) 6, context, this);
        this.a = gdVar;
        int i = wtb.Fi;
        gdVar.setBackground(ntb.f(i, 24.0f));
        gdVar.setImportantForAccessibility(1);
        d5f.b(gdVar, 0.02f, 1.2f);
        if (of6.a0) {
            TextView textView = new TextView(context);
            textView.setText(of6.M0(2131752055, null));
            textView.setGravity(17);
            wt2.t(textView, 1, 14.0f);
            uub.X(textView, wtb.Ji, null);
            gdVar.addView(textView, sye.e(-2, -1, 17));
        }
        tn tnVar = new tn(true, true, true);
        this.b = tnVar;
        j63 j63Var = j63.h;
        tnVar.n(0.25f, 300L, j63Var);
        tnVar.setCallback(gdVar);
        tnVar.w(ol.M(14.0f));
        tnVar.t(of6.M0(2131752055, null), true, true);
        tnVar.b = 5;
        tnVar.x(ol.o());
        int i2 = wtb.Ji;
        tnVar.u(wtb.w0(null, i2, false));
        tn tnVar2 = new tn(true, true, true);
        this.c = tnVar2;
        tnVar2.n(0.25f, 300L, j63Var);
        tnVar2.setCallback(gdVar);
        tnVar2.w(ol.M(14.0f));
        tnVar2.x(ol.o());
        tnVar2.u(wtb.v(wtb.w0(null, i, false), wtb.p1(0.7f, wtb.w0(null, i2, false))));
        tnVar2.t("", true, true);
        gdVar.setContentDescription(TextUtils.concat(tnVar.i, "\t", tnVar2.i));
        addView(gdVar, sye.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = of6.M0(2131752055, null);
        } else {
            M0 = of6.M0(2131752007, null);
        }
        tn tnVar = this.b;
        tnVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = ol.j0(j, false, false);
        }
        tn tnVar2 = this.c;
        tnVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        gd gdVar = this.a;
        gdVar.invalidate();
        gdVar.setContentDescription(TextUtils.concat(tnVar.i, "\t", tnVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Fi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDisabled(boolean z) {
        float f;
        gd gdVar = this.a;
        gdVar.animate().cancel();
        ViewPropertyAnimator animate = gdVar.animate();
        if (z) {
            f = 0.65f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        gdVar.setClickable(!z);
    }

    @Override
    public final void updateColors() {
        try {
            tn tnVar = this.b;
            if (tnVar != null) {
                tnVar.u(wtb.w0(null, wtb.Ji, false));
            }
            tn tnVar2 = this.c;
            if (tnVar2 != null) {
                tnVar2.u(wtb.v(wtb.w0(null, wtb.Fi, false), wtb.p1(0.7f, wtb.w0(null, wtb.Ji, false))));
            }
            gd gdVar = this.a;
            if (gdVar != null) {
                gdVar.invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
