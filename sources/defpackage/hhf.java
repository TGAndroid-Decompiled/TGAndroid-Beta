package defpackage;

import android.content.Context;
public final class hhf extends rw8 {
    public final lhf c0;

    public hhf(lhf lhfVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = lhfVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        lhf lhfVar = this.c0;
        lhfVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], lhfVar.c0.getMeasuredWidth()};
    }
}
