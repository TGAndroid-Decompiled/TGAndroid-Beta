package defpackage;

import android.content.Context;
public final class flf extends iy8 {
    public final jlf c0;

    public flf(jlf jlfVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = jlfVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        jlf jlfVar = this.c0;
        jlfVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], jlfVar.c0.getMeasuredWidth()};
    }
}
