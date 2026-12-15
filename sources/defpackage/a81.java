package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class a81 extends FrameLayout implements xxb {
    public final kd a;
    public final io b;
    public final io c;

    public a81(Context context) {
        super(context);
        kd kdVar = new kd((byte) 6, context, this);
        this.a = kdVar;
        int i = eyb.xi;
        kdVar.setBackground(wxb.f(i, 24.0f));
        kdVar.setImportantForAccessibility(1);
        t9f.b(kdVar, 0.02f, 1.2f);
        if (ii6.a0) {
            TextView textView = new TextView(context);
            textView.setText(ii6.M0(2131752057, null));
            textView.setGravity(17);
            zu2.r(textView, 1, 14.0f);
            gzb.X(textView, eyb.Bi, null);
            kdVar.addView(textView, j3f.e(-2, -1, 17));
        }
        io ioVar = new io(true, true, true);
        this.b = ioVar;
        f73 f73Var = f73.h;
        ioVar.n(0.25f, 300L, f73Var);
        ioVar.setCallback(kdVar);
        ioVar.w(bm.M(14.0f));
        ioVar.t(ii6.M0(2131752057, null), true, true);
        ioVar.b = 5;
        ioVar.x(bm.o());
        int i2 = eyb.Bi;
        ioVar.u(eyb.v0(null, i2, false));
        io ioVar2 = new io(true, true, true);
        this.c = ioVar2;
        ioVar2.n(0.25f, 300L, f73Var);
        ioVar2.setCallback(kdVar);
        ioVar2.w(bm.M(14.0f));
        ioVar2.x(bm.o());
        ioVar2.u(eyb.s(eyb.v0(null, i, false), eyb.p1(0.7f, eyb.v0(null, i2, false))));
        ioVar2.t("", true, true);
        kdVar.setContentDescription(TextUtils.concat(ioVar.i, "\t", ioVar2.i));
        addView(kdVar, j3f.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = ii6.M0(2131752057, null);
        } else {
            M0 = ii6.M0(2131752009, null);
        }
        io ioVar = this.b;
        ioVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = bm.j0(j, false, false);
        }
        io ioVar2 = this.c;
        ioVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        kd kdVar = this.a;
        kdVar.invalidate();
        kdVar.setContentDescription(TextUtils.concat(ioVar.i, "\t", ioVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.xi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDisabled(boolean z) {
        float f;
        kd kdVar = this.a;
        kdVar.animate().cancel();
        ViewPropertyAnimator animate = kdVar.animate();
        if (z) {
            f = 0.65f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        kdVar.setClickable(!z);
    }

    @Override
    public final void updateColors() {
        try {
            io ioVar = this.b;
            if (ioVar != null) {
                ioVar.u(eyb.v0(null, eyb.Bi, false));
            }
            io ioVar2 = this.c;
            if (ioVar2 != null) {
                ioVar2.u(eyb.s(eyb.v0(null, eyb.xi, false), eyb.p1(0.7f, eyb.v0(null, eyb.Bi, false))));
            }
            kd kdVar = this.a;
            if (kdVar != null) {
                kdVar.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
