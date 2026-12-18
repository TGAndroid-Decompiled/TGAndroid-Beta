package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;
public final class hh4 extends TextView implements c6c {
    public final boolean a;
    public final ih4 b;

    public hh4(ih4 ih4Var, Context context, boolean z) {
        super(context);
        this.b = ih4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(cm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        setMinWidth(cm.M(72.0f));
        nkf.b(this, 0.04f, 1.2f);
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
        f6c f6cVar = this.b.a;
        boolean z = this.a;
        if (z) {
            i = j6c.xi;
        } else {
            i = j6c.h6;
        }
        int u0 = j6c.u0(i, f6cVar);
        if (z) {
            i2 = j6c.Bi;
        } else {
            i2 = j6c.h6;
        }
        int u02 = j6c.u0(i2, f6cVar);
        if (isEnabled()) {
            p1 = u02;
        } else {
            p1 = j6c.p1(0.6f, u02);
        }
        setTextColor(p1);
        int M = cm.M(15.0f);
        if (z) {
            p12 = u0;
        } else {
            p12 = j6c.p1(0.1f, u0);
        }
        setBackground(j6c.Y(M, p12));
        int M2 = cm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int p13 = j6c.p1(f, u0);
        setForeground(j6c.g0(M2, M2, M2, M2, 0, p13, p13));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
