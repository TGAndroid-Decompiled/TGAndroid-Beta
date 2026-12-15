package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;
public final class ud4 extends TextView implements zxb {
    public final boolean a;
    public final vd4 b;

    public ud4(vd4 vd4Var, Context context, boolean z) {
        super(context);
        this.b = vd4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(bm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        setMinWidth(bm.M(72.0f));
        v9f.b(this, 0.04f, 1.2f);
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
        cyb cybVar = this.b.a;
        boolean z = this.a;
        if (z) {
            i = gyb.xi;
        } else {
            i = gyb.h6;
        }
        int u0 = gyb.u0(i, cybVar);
        if (z) {
            i2 = gyb.Bi;
        } else {
            i2 = gyb.h6;
        }
        int u02 = gyb.u0(i2, cybVar);
        if (isEnabled()) {
            p1 = u02;
        } else {
            p1 = gyb.p1(0.6f, u02);
        }
        setTextColor(p1);
        int M = bm.M(15.0f);
        if (z) {
            p12 = u0;
        } else {
            p12 = gyb.p1(0.1f, u0);
        }
        setBackground(gyb.Y(M, p12));
        int M2 = bm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int p13 = gyb.p1(f, u0);
        setForeground(gyb.g0(M2, M2, M2, M2, 0, p13, p13));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
