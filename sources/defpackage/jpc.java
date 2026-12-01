package defpackage;

import android.content.Context;
public final class jpc extends us8 {
    public final ppc W;

    public jpc(ppc ppcVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = ppcVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        ppc ppcVar = this.W;
        ppcVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], ppcVar.Z.getMeasuredWidth()};
    }
}
