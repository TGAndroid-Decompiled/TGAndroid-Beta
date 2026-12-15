package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;
public final class td4 extends TextView implements vxb {
    public final boolean a;
    public final ud4 b;

    public td4(ud4 ud4Var, Context context, boolean z) {
        super(context);
        this.b = ud4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(bm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        setMinWidth(bm.M(72.0f));
        r9f.b(this, 0.04f, 1.2f);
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
        yxb yxbVar = this.b.a;
        boolean z = this.a;
        if (z) {
            i = cyb.xi;
        } else {
            i = cyb.h6;
        }
        int u0 = cyb.u0(i, yxbVar);
        if (z) {
            i2 = cyb.Bi;
        } else {
            i2 = cyb.h6;
        }
        int u02 = cyb.u0(i2, yxbVar);
        if (isEnabled()) {
            p1 = u02;
        } else {
            p1 = cyb.p1(0.6f, u02);
        }
        setTextColor(p1);
        int M = bm.M(15.0f);
        if (z) {
            p12 = u0;
        } else {
            p12 = cyb.p1(0.1f, u0);
        }
        setBackground(cyb.Y(M, p12));
        int M2 = bm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int p13 = cyb.p1(f, u0);
        setForeground(cyb.g0(M2, M2, M2, M2, 0, p13, p13));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
