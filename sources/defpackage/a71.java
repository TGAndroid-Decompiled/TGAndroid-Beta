package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class a71 extends FrameLayout implements vsb {
    public final yc a;
    public final gn b;
    public final gn c;

    public a71(Context context) {
        super(context);
        yc ycVar = new yc((byte) 6, context, this);
        this.a = ycVar;
        int i = ctb.Fi;
        ycVar.setBackground(usb.f(i, 24.0f));
        ycVar.setImportantForAccessibility(1);
        f4f.b(ycVar, 0.02f, 1.2f);
        if (ve6.a0) {
            TextView textView = new TextView(context);
            textView.setText(ve6.M0(2131752055, null));
            textView.setGravity(17);
            et2.s(textView, 1, 14.0f);
            aub.X(textView, ctb.Ji, null);
            ycVar.addView(textView, uxe.e(-2, -1, 17));
        }
        gn gnVar = new gn(true, true, true);
        this.b = gnVar;
        q53 q53Var = q53.h;
        gnVar.n(0.25f, 300L, q53Var);
        gnVar.setCallback(ycVar);
        gnVar.w(gl.M(14.0f));
        gnVar.t(ve6.M0(2131752055, null), true, true);
        gnVar.b = 5;
        gnVar.x(gl.o());
        int i2 = ctb.Ji;
        gnVar.u(ctb.w0(null, i2, false));
        gn gnVar2 = new gn(true, true, true);
        this.c = gnVar2;
        gnVar2.n(0.25f, 300L, q53Var);
        gnVar2.setCallback(ycVar);
        gnVar2.w(gl.M(14.0f));
        gnVar2.x(gl.o());
        gnVar2.u(ctb.v(ctb.w0(null, i, false), ctb.p1(0.7f, ctb.w0(null, i2, false))));
        gnVar2.t("", true, true);
        ycVar.setContentDescription(TextUtils.concat(gnVar.i, "\t", gnVar2.i));
        addView(ycVar, uxe.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = ve6.M0(2131752055, null);
        } else {
            M0 = ve6.M0(2131752007, null);
        }
        gn gnVar = this.b;
        gnVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = gl.j0(j, false, false);
        }
        gn gnVar2 = this.c;
        gnVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        yc ycVar = this.a;
        ycVar.invalidate();
        ycVar.setContentDescription(TextUtils.concat(gnVar.i, "\t", gnVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Fi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDisabled(boolean z) {
        float f;
        yc ycVar = this.a;
        ycVar.animate().cancel();
        ViewPropertyAnimator animate = ycVar.animate();
        if (z) {
            f = 0.65f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        ycVar.setClickable(!z);
    }

    @Override
    public final void updateColors() {
        try {
            gn gnVar = this.b;
            if (gnVar != null) {
                gnVar.u(ctb.w0(null, ctb.Ji, false));
            }
            gn gnVar2 = this.c;
            if (gnVar2 != null) {
                gnVar2.u(ctb.v(ctb.w0(null, ctb.Fi, false), ctb.p1(0.7f, ctb.w0(null, ctb.Ji, false))));
            }
            yc ycVar = this.a;
            if (ycVar != null) {
                ycVar.invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
