package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;
public final class ad4 extends TextView implements kvb {
    public final boolean a;
    public final bd4 b;

    public ad4(bd4 bd4Var, Context context, boolean z) {
        super(context);
        this.b = bd4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(ul.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
        setMinWidth(ul.M(72.0f));
        b7f.b(this, 0.04f, 1.2f);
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
        int r1;
        int r12;
        float f;
        nvb nvbVar = this.b.a;
        boolean z = this.a;
        if (z) {
            i = svb.Di;
        } else {
            i = svb.n6;
        }
        int w0 = svb.w0(i, nvbVar);
        if (z) {
            i2 = svb.Hi;
        } else {
            i2 = svb.n6;
        }
        int w02 = svb.w0(i2, nvbVar);
        if (isEnabled()) {
            r1 = w02;
        } else {
            r1 = svb.r1(0.6f, w02);
        }
        setTextColor(r1);
        int M = ul.M(15.0f);
        if (z) {
            r12 = w0;
        } else {
            r12 = svb.r1(0.1f, w0);
        }
        setBackground(svb.b0(M, r12));
        int M2 = ul.M(15.0f);
        if (z) {
            f = 0.18f;
            w0 = w02;
        } else {
            f = 0.25f;
        }
        int r13 = svb.r1(f, w0);
        setForeground(svb.i0(M2, M2, M2, M2, 0, r13, r13));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
