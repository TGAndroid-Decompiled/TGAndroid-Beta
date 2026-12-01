package defpackage;

import android.content.Context;
public final class mpc extends xs8 {
    public final spc W;

    public mpc(spc spcVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = spcVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        spc spcVar = this.W;
        spcVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], spcVar.Z.getMeasuredWidth()};
    }
}
