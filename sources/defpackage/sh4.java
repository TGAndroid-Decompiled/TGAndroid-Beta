package defpackage;

import android.content.Context;
public final class sh4 extends xi5 {
    public final ek r;

    public sh4(Context context, wue wueVar) {
        super(context);
        int i;
        ek ekVar = new ek(context, true, true, true, (byte) 1);
        this.r = ekVar;
        if (rf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ekVar.setGravity(i);
        bwe.U(ekVar, ave.F6, wueVar);
        ekVar.setTextSize(pm.O(15.0f));
        addView(ekVar, g2i.d(-1, 18.0f, (rf6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        u8i.b(ekVar, 0.04f, 1.2f);
    }
}
