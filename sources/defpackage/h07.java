package defpackage;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
public final class h07 extends c07 {
    public final ImageView A;
    public final ProgressBar B;
    public final TextView C;
    public final RelativeLayout D;
    public final CheckBox E;
    public final float F;
    public final int G;
    public final h6 H;
    public final i07 I;
    public final View z;

    public h07(defpackage.i07 r4, android.view.View r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h07.<init>(i07, android.view.View):void");
    }

    public final boolean v(x07 x07Var) {
        int i;
        if (!x07Var.g()) {
            ad3 b = this.I.x.r.b(x07Var);
            if (b != null) {
                m07 m07Var = (m07) b.b;
                if (m07Var != null) {
                    i = m07Var.b;
                } else {
                    i = 1;
                }
                if (i != 3) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final void w(boolean z, boolean z2) {
        CheckBox checkBox = this.E;
        int i = 0;
        checkBox.setEnabled(false);
        this.z.setEnabled(false);
        checkBox.setChecked(z);
        if (z) {
            this.A.setVisibility(4);
            this.B.setVisibility(0);
        }
        if (z2) {
            if (z) {
                i = this.G;
            }
            this.I.D(i, this.D);
        }
    }
}
