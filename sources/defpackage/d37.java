package defpackage;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
public final class d37 extends y27 {
    public final ImageView A;
    public final ProgressBar B;
    public final TextView C;
    public final RelativeLayout D;
    public final CheckBox E;
    public final float F;
    public final int G;
    public final h6 H;
    public final e37 I;
    public final View z;

    public d37(defpackage.e37 r4, android.view.View r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d37.<init>(e37, android.view.View):void");
    }

    public final boolean v(s37 s37Var) {
        int i;
        if (!s37Var.g()) {
            en4 b = this.I.x.r.b(s37Var);
            if (b != null) {
                i37 i37Var = (i37) b.b;
                if (i37Var != null) {
                    i = i37Var.b;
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
