package defpackage;

import android.content.Context;
public final class byc extends sy8 {
    public final hyc W;

    public byc(hyc hycVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = hycVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        hyc hycVar = this.W;
        hycVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], hycVar.Z.getMeasuredWidth()};
    }
}
