package defpackage;

import android.content.Context;
public final class uuc extends dx8 {
    public final avc W;

    public uuc(avc avcVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = avcVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        avc avcVar = this.W;
        avcVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], avcVar.Z.getMeasuredWidth()};
    }
}
