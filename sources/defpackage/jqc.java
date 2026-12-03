package defpackage;

import android.content.Context;
public final class jqc extends mt8 {
    public final pqc W;

    public jqc(pqc pqcVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = pqcVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        pqc pqcVar = this.W;
        pqcVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], pqcVar.Z.getMeasuredWidth()};
    }
}
