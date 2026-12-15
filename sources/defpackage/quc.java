package defpackage;

import android.content.Context;
public final class quc extends ax8 {
    public final wuc W;

    public quc(wuc wucVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = wucVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        wuc wucVar = this.W;
        wucVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], wucVar.Z.getMeasuredWidth()};
    }
}
