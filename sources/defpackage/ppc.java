package defpackage;

import android.content.Context;
public final class ppc extends ys8 {
    public final vpc W;

    public ppc(vpc vpcVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = vpcVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        vpc vpcVar = this.W;
        vpcVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], vpcVar.Z.getMeasuredWidth()};
    }
}
