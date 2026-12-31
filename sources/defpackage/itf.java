package defpackage;

import android.content.Context;
public final class itf extends it8 {
    public final mtf c0;

    public itf(mtf mtfVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = mtfVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        mtf mtfVar = this.c0;
        mtfVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], mtfVar.c0.getMeasuredWidth()};
    }
}
