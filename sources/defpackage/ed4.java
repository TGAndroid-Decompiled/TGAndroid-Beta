package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;
public final class ed4 extends TextView implements fwb {
    public final boolean a;
    public final fd4 b;

    public ed4(fd4 fd4Var, Context context, boolean z) {
        super(context);
        this.b = fd4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(bm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        setMinWidth(bm.M(72.0f));
        w7f.b(this, 0.04f, 1.2f);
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
        iwb iwbVar = this.b.a;
        boolean z = this.a;
        if (z) {
            i = nwb.Di;
        } else {
            i = nwb.n6;
        }
        int w0 = nwb.w0(i, iwbVar);
        if (z) {
            i2 = nwb.Hi;
        } else {
            i2 = nwb.n6;
        }
        int w02 = nwb.w0(i2, iwbVar);
        if (isEnabled()) {
            r1 = w02;
        } else {
            r1 = nwb.r1(0.6f, w02);
        }
        setTextColor(r1);
        int M = bm.M(15.0f);
        if (z) {
            r12 = w0;
        } else {
            r12 = nwb.r1(0.1f, w0);
        }
        setBackground(nwb.b0(M, r12));
        int M2 = bm.M(15.0f);
        if (z) {
            f = 0.18f;
            w0 = w02;
        } else {
            f = 0.25f;
        }
        int r13 = nwb.r1(f, w0);
        setForeground(nwb.i0(M2, M2, M2, M2, 0, r13, r13));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
