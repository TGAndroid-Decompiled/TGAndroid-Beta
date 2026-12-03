package defpackage;

import android.content.Context;
public final class kqc extends nt8 {
    public final qqc W;

    public kqc(qqc qqcVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = qqcVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        qqc qqcVar = this.W;
        qqcVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], qqcVar.Z.getMeasuredWidth()};
    }
}
