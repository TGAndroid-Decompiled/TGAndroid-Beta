package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;
public final class lc4 extends TextView implements tue {
    public final boolean a;
    public final mc4 b;

    public lc4(mc4 mc4Var, Context context, boolean z) {
        super(context);
        this.b = mc4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(pm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        setMinWidth(pm.M(72.0f));
        u8i.b(this, 0.04f, 1.2f);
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
        wue wueVar = this.b.a;
        boolean z = this.a;
        if (z) {
            i = ave.xi;
        } else {
            i = ave.h6;
        }
        int u0 = ave.u0(i, wueVar);
        if (z) {
            i2 = ave.Bi;
        } else {
            i2 = ave.h6;
        }
        int u02 = ave.u0(i2, wueVar);
        if (isEnabled()) {
            q1 = u02;
        } else {
            q1 = ave.q1(0.6f, u02);
        }
        setTextColor(q1);
        int M = pm.M(15.0f);
        if (z) {
            q12 = u0;
        } else {
            q12 = ave.q1(0.1f, u0);
        }
        setBackground(ave.Z(M, q12));
        int M2 = pm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int q13 = ave.q1(f, u0);
        setForeground(ave.h0(M2, M2, M2, M2, 0, q13, q13));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
