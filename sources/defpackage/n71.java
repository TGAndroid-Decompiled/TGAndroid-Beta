package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class n71 extends FrameLayout implements evb {
    public final hd a;
    public final un b;
    public final un c;

    public n71(Context context) {
        super(context);
        hd hdVar = new hd((byte) 6, context, this);
        this.a = hdVar;
        int i = lvb.Fi;
        hdVar.setBackground(dvb.f(i, 24.0f));
        hdVar.setImportantForAccessibility(1);
        x6f.b(hdVar, 0.02f, 1.2f);
        if (ag6.a0) {
            TextView textView = new TextView(context);
            textView.setText(ag6.M0(2131752055, null));
            textView.setGravity(17);
            zt2.s(textView, 1, 14.0f);
            jwb.X(textView, lvb.Ji, null);
            hdVar.addView(textView, j0f.e(-2, -1, 17));
        }
        un unVar = new un(true, true, true);
        this.b = unVar;
        j63 j63Var = j63.h;
        unVar.n(0.25f, 300L, j63Var);
        unVar.setCallback(hdVar);
        unVar.w(pl.M(14.0f));
        unVar.t(ag6.M0(2131752055, null), true, true);
        unVar.b = 5;
        unVar.x(pl.o());
        int i2 = lvb.Ji;
        unVar.u(lvb.w0(null, i2, false));
        un unVar2 = new un(true, true, true);
        this.c = unVar2;
        unVar2.n(0.25f, 300L, j63Var);
        unVar2.setCallback(hdVar);
        unVar2.w(pl.M(14.0f));
        unVar2.x(pl.o());
        unVar2.u(lvb.v(lvb.w0(null, i, false), lvb.p1(0.7f, lvb.w0(null, i2, false))));
        unVar2.t("", true, true);
        hdVar.setContentDescription(TextUtils.concat(unVar.i, "\t", unVar2.i));
        addView(hdVar, j0f.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = ag6.M0(2131752055, null);
        } else {
            M0 = ag6.M0(2131752007, null);
        }
        un unVar = this.b;
        unVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = pl.j0(j, false, false);
        }
        un unVar2 = this.c;
        unVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        hd hdVar = this.a;
        hdVar.invalidate();
        hdVar.setContentDescription(TextUtils.concat(unVar.i, "\t", unVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Fi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDisabled(boolean z) {
        float f;
        hd hdVar = this.a;
        hdVar.animate().cancel();
        ViewPropertyAnimator animate = hdVar.animate();
        if (z) {
            f = 0.65f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        hdVar.setClickable(!z);
    }

    @Override
    public final void updateColors() {
        try {
            un unVar = this.b;
            if (unVar != null) {
                unVar.u(lvb.w0(null, lvb.Ji, false));
            }
            un unVar2 = this.c;
            if (unVar2 != null) {
                unVar2.u(lvb.v(lvb.w0(null, lvb.Fi, false), lvb.p1(0.7f, lvb.w0(null, lvb.Ji, false))));
            }
            hd hdVar = this.a;
            if (hdVar != null) {
                hdVar.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
