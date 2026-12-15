package defpackage;

import android.content.Context;
public final class suc extends bx8 {
    public final yuc W;

    public suc(yuc yucVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = yucVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        yuc yucVar = this.W;
        yucVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], yucVar.Z.getMeasuredWidth()};
    }
}
