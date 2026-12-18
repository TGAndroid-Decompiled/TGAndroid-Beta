package defpackage;

import android.content.Context;
public final class c5d extends w39 {
    public final i5d c0;

    public c5d(i5d i5dVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = i5dVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        i5d i5dVar = this.c0;
        i5dVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], i5dVar.c0.getMeasuredWidth()};
    }
}
