package defpackage;

import android.content.Context;
import android.view.View;
public final class pha extends View {
    public int a;
    public final int b;
    public boolean c;
    public boolean d;

    public pha(Context context, nm9 nm9Var) {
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
                return 2131231235;
            }
            return 2131231236;
        } else if (z2) {
            return 2131231237;
        } else {
            return 2131232816;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(this.a), 1073741824));
    }

    public void setSize(int i) {
        this.a = i;
    }

    public pha(Context context, Object obj) {
        this(context, (nm9) null);
    }

    public pha(Context context) {
        this(context, (nm9) null);
    }

    public pha(Context context, int i, int i2) {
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
