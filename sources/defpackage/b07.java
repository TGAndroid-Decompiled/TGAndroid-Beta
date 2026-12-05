package defpackage;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
public final class b07 extends wz6 {
    public final ImageView A;
    public final ProgressBar B;
    public final TextView C;
    public final RelativeLayout D;
    public final CheckBox E;
    public final float F;
    public final int G;
    public final g6 H;
    public final c07 I;
    public final View z;

    public b07(defpackage.c07 r4, android.view.View r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b07.<init>(c07, android.view.View):void");
    }

    public final boolean v(r07 r07Var) {
        int i;
        if (!r07Var.g()) {
            or3 b = this.I.x.r.b(r07Var);
            if (b != null) {
                g07 g07Var = (g07) b.a;
                if (g07Var != null) {
                    i = g07Var.b;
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
