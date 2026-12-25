package defpackage;

import android.content.Context;
public final class b6d extends l49 {
    public final h6d c0;

    public b6d(h6d h6dVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = h6dVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        h6d h6dVar = this.c0;
        h6dVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], h6dVar.c0.getMeasuredWidth()};
    }
}
