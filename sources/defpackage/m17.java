package defpackage;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
public final class m17 extends h17 {
    public final ImageView A;
    public final ProgressBar B;
    public final TextView C;
    public final RelativeLayout D;
    public final CheckBox E;
    public final float F;
    public final int G;
    public final h6 H;
    public final n17 I;
    public final View z;

    public m17(defpackage.n17 r4, android.view.View r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m17.<init>(n17, android.view.View):void");
    }

    public final boolean v(b27 b27Var) {
        int i;
        if (!b27Var.g()) {
            tm4 b = this.I.x.r.b(b27Var);
            if (b != null) {
                r17 r17Var = (r17) b.b;
                if (r17Var != null) {
                    i = r17Var.b;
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
