package defpackage;

import android.content.Context;
public final class l7d extends k59 {
    public final r7d c0;

    public l7d(r7d r7dVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = r7dVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        r7d r7dVar = this.c0;
        r7dVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], r7dVar.c0.getMeasuredWidth()};
    }
}
