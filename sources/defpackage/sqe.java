package defpackage;

import android.content.Context;
public final class sqe extends f59 {
    public final yqe c0;

    public sqe(yqe yqeVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = yqeVar;
    }

    @Override
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        yqe yqeVar = this.c0;
        yqeVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], yqeVar.c0.getMeasuredWidth()};
    }
}
