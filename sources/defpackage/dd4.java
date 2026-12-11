package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;
public final class dd4 extends TextView implements bwb {
    public final boolean a;
    public final ed4 b;

    public dd4(ed4 ed4Var, Context context, boolean z) {
        super(context);
        this.b = ed4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(am.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
        setMinWidth(am.M(72.0f));
        n7f.b(this, 0.04f, 1.2f);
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
        ewb ewbVar = this.b.a;
        boolean z = this.a;
        if (z) {
            i = jwb.Di;
        } else {
            i = jwb.n6;
        }
        int w0 = jwb.w0(i, ewbVar);
        if (z) {
            i2 = jwb.Hi;
        } else {
            i2 = jwb.n6;
        }
        int w02 = jwb.w0(i2, ewbVar);
        if (isEnabled()) {
            r1 = w02;
        } else {
            r1 = jwb.r1(0.6f, w02);
        }
        setTextColor(r1);
        int M = am.M(15.0f);
        if (z) {
            r12 = w0;
        } else {
            r12 = jwb.r1(0.1f, w0);
        }
        setBackground(jwb.b0(M, r12));
        int M2 = am.M(15.0f);
        if (z) {
            f = 0.18f;
            w0 = w02;
        } else {
            f = 0.25f;
        }
        int r13 = jwb.r1(f, w0);
        setForeground(jwb.i0(M2, M2, M2, M2, 0, r13, r13));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
