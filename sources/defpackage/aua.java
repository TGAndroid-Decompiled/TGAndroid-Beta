package defpackage;

import android.content.Context;
import android.view.View;
public final class aua extends View {
    public int a;
    public final int b;
    public boolean c;
    public boolean d;

    public aua(Context context, le9 le9Var) {
        super(context);
        this.c = true;
        this.d = true;
        this.a = 12;
        int i = this.b;
        if (i == 0) {
            setBackground(null);
        } else {
            setBackgroundColor(i);
        }
    }

    private int getBackgroundResId() {
        boolean z = this.c;
        boolean z2 = this.d;
        if (z) {
            if (z2) {
                return 2131231237;
            }
            return 2131231238;
        } else if (z2) {
            return 2131231239;
        } else {
            return 2131232827;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(this.a), 1073741824));
    }

    public void setSize(int i) {
        this.a = i;
    }

    public aua(Context context, Object obj) {
        this(context, (le9) null);
    }

    public aua(Context context) {
        this(context, (le9) null);
    }

    public aua(Context context, int i, int i2) {
        super(context);
        this.c = true;
        this.d = true;
        this.b = i;
        this.a = 12;
        if (i == 0) {
            setBackground(null);
        } else {
            setBackgroundColor(i);
        }
    }
}
