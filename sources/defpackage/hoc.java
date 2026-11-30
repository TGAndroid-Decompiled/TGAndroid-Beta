package defpackage;

import android.content.Context;
public final class hoc extends tr8 {
    public final noc W;

    public hoc(noc nocVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = nocVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        noc nocVar = this.W;
        nocVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], nocVar.Z.getMeasuredWidth()};
    }
}
