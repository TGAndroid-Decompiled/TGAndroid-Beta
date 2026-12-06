package defpackage;

import android.content.Context;
public final class gsc extends cv8 {
    public final msc W;

    public gsc(msc mscVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = mscVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        msc mscVar = this.W;
        mscVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], mscVar.Z.getMeasuredWidth()};
    }
}
