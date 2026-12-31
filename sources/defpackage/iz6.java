package defpackage;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
public final class iz6 extends dz6 {
    public final ImageView A;
    public final ProgressBar B;
    public final TextView C;
    public final RelativeLayout D;
    public final CheckBox E;
    public final float F;
    public final int G;
    public final i6 H;
    public final jz6 I;
    public final View z;

    public iz6(defpackage.jz6 r4, android.view.View r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz6.<init>(jz6, android.view.View):void");
    }

    public final boolean v(xz6 xz6Var) {
        int i;
        if (!xz6Var.g()) {
            ej4 b = this.I.x.r.b(xz6Var);
            if (b != null) {
                nz6 nz6Var = (nz6) b.b;
                if (nz6Var != null) {
                    i = nz6Var.b;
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
