package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;
public final class li4 extends TextView implements e8c {
    public final boolean a;
    public final mi4 b;

    public li4(mi4 mi4Var, Context context, boolean z) {
        super(context);
        this.b = mi4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(cn.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        setMinWidth(cn.M(72.0f));
        anf.b(this, 0.04f, 1.2f);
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
        int q1;
        int q12;
        float f;
        h8c h8cVar = this.b.a;
        boolean z = this.a;
        if (z) {
            i = l8c.xi;
        } else {
            i = l8c.h6;
        }
        int u0 = l8c.u0(i, h8cVar);
        if (z) {
            i2 = l8c.Bi;
        } else {
            i2 = l8c.h6;
        }
        int u02 = l8c.u0(i2, h8cVar);
        if (isEnabled()) {
            q1 = u02;
        } else {
            q1 = l8c.q1(0.6f, u02);
        }
        setTextColor(q1);
        int M = cn.M(15.0f);
        if (z) {
            q12 = u0;
        } else {
            q12 = l8c.q1(0.1f, u0);
        }
        setBackground(l8c.Z(M, q12));
        int M2 = cn.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int q13 = l8c.q1(f, u0);
        setForeground(l8c.h0(M2, M2, M2, M2, 0, q13, q13));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
