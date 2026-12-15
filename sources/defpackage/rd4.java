package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;
public final class rd4 extends TextView implements oxb {
    public final boolean a;
    public final sd4 b;

    public rd4(sd4 sd4Var, Context context, boolean z) {
        super(context);
        this.b = sd4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(bm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        setMinWidth(bm.M(72.0f));
        h9f.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2;
        int p1;
        int p12;
        float f;
        rxb rxbVar = this.b.a;
        boolean z = this.a;
        if (z) {
            i = vxb.xi;
        } else {
            i = vxb.h6;
        }
        int u0 = vxb.u0(i, rxbVar);
        if (z) {
            i2 = vxb.Bi;
        } else {
            i2 = vxb.h6;
        }
        int u02 = vxb.u0(i2, rxbVar);
        if (isEnabled()) {
            p1 = u02;
        } else {
            p1 = vxb.p1(0.6f, u02);
        }
        setTextColor(p1);
        int M = bm.M(15.0f);
        if (z) {
            p12 = u0;
        } else {
            p12 = vxb.p1(0.1f, u0);
        }
        setBackground(vxb.Y(M, p12));
        int M2 = bm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int p13 = vxb.p1(f, u0);
        setForeground(vxb.g0(M2, M2, M2, M2, 0, p13, p13));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
