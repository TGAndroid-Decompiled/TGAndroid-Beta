package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;
public final class ei4 extends TextView implements hrd {
    public final boolean a;
    public final fi4 b;

    public ei4(fi4 fi4Var, Context context, boolean z) {
        super(context);
        this.b = fi4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(an.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        setMinWidth(an.M(72.0f));
        m6h.b(this, 0.04f, 1.2f);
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
        krd krdVar = this.b.a;
        boolean z = this.a;
        if (z) {
            i = ord.xi;
        } else {
            i = ord.h6;
        }
        int u0 = ord.u0(i, krdVar);
        if (z) {
            i2 = ord.Bi;
        } else {
            i2 = ord.h6;
        }
        int u02 = ord.u0(i2, krdVar);
        if (isEnabled()) {
            q1 = u02;
        } else {
            q1 = ord.q1(0.6f, u02);
        }
        setTextColor(q1);
        int M = an.M(15.0f);
        if (z) {
            q12 = u0;
        } else {
            q12 = ord.q1(0.1f, u0);
        }
        setBackground(ord.Z(M, q12));
        int M2 = an.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int q13 = ord.q1(f, u0);
        setForeground(ord.h0(M2, M2, M2, M2, 0, q13, q13));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
