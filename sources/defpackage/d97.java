package defpackage;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
public final class d97 extends y87 {
    public final ImageView A;
    public final ProgressBar B;
    public final TextView C;
    public final RelativeLayout D;
    public final CheckBox E;
    public final float F;
    public final int G;
    public final h6 H;
    public final e97 I;
    public final View z;

    public d97(defpackage.e97 r4, android.view.View r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d97.<init>(e97, android.view.View):void");
    }

    public final boolean v(t97 t97Var) {
        int i;
        if (!t97Var.g()) {
            ei3 b = this.I.x.r.b(t97Var);
            if (b != null) {
                i97 i97Var = (i97) b.a;
                if (i97Var != null) {
                    i = i97Var.b;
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
