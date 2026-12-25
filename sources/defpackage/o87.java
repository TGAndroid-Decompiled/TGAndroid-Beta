package defpackage;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
public final class o87 extends j87 {
    public final ImageView A;
    public final ProgressBar B;
    public final TextView C;
    public final RelativeLayout D;
    public final CheckBox E;
    public final float F;
    public final int G;
    public final h6 H;
    public final p87 I;
    public final View z;

    public o87(defpackage.p87 r4, android.view.View r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o87.<init>(p87, android.view.View):void");
    }

    public final boolean v(e97 e97Var) {
        int i;
        if (!e97Var.g()) {
            ci3 b = this.I.x.r.b(e97Var);
            if (b != null) {
                t87 t87Var = (t87) b.a;
                if (t87Var != null) {
                    i = t87Var.b;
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
