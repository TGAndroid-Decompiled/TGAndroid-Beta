package defpackage;

import android.content.Context;
public final class jnc extends sq8 {
    public final pnc W;

    public jnc(pnc pncVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = pncVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        pnc pncVar = this.W;
        pncVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], pncVar.Z.getMeasuredWidth()};
    }
}
