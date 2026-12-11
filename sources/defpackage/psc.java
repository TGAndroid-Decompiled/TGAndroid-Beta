package defpackage;

import android.content.Context;
public final class psc extends yv8 {
    public final vsc W;

    public psc(vsc vscVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = vscVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        vsc vscVar = this.W;
        vscVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], vscVar.Z.getMeasuredWidth()};
    }
}
