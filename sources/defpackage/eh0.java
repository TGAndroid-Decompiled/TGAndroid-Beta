package defpackage;

import android.content.Context;
public final class eh0 extends hua {
    public final byte R0;

    public eh0(Context context, byte b) {
        super(context);
        this.R0 = b;
    }

    @Override
    public final boolean k(CharSequence charSequence) {
        switch (this.R0) {
            case 0:
                return l(nz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 1:
            case 2:
            case 3:
            default:
                return super.k(charSequence);
            case 4:
                return l(nz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 5:
                return l(nz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 6:
                return l(nz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
        }
    }

    @Override
    public final boolean l(CharSequence charSequence, boolean z) {
        switch (this.R0) {
            case 1:
                return super.l(nz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 2:
                return super.l(nz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), z);
            default:
                return super.l(charSequence, z);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.R0) {
            case 3:
                super.onMeasure(i, i2);
                setPivotY(getMeasuredHeight() / 2.0f);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }
}
