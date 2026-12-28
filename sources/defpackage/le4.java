package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;
public final class le4 extends TextView implements tie {
    public final boolean a;
    public final me4 b;

    public le4(me4 me4Var, Context context, boolean z) {
        super(context);
        this.b = me4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(nm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        setMinWidth(nm.M(72.0f));
        cxh.b(this, 0.04f, 1.2f);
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
        wie wieVar = this.b.a;
        boolean z = this.a;
        if (z) {
            i = aje.xi;
        } else {
            i = aje.h6;
        }
        int u0 = aje.u0(i, wieVar);
        if (z) {
            i2 = aje.Bi;
        } else {
            i2 = aje.h6;
        }
        int u02 = aje.u0(i2, wieVar);
        if (isEnabled()) {
            q1 = u02;
        } else {
            q1 = aje.q1(0.6f, u02);
        }
        setTextColor(q1);
        int M = nm.M(15.0f);
        if (z) {
            q12 = u0;
        } else {
            q12 = aje.q1(0.1f, u0);
        }
        setBackground(aje.Z(M, q12));
        int M2 = nm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int q13 = aje.q1(f, u0);
        setForeground(aje.h0(M2, M2, M2, M2, 0, q13, q13));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
