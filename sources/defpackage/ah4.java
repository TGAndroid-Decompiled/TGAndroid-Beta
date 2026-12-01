package defpackage;

import android.content.Context;
public final class ah4 extends li5 {
    public final ri r;

    public ah4(Context context, vsb vsbVar) {
        super(context);
        int i;
        ri riVar = new ri(context, true, true, true, (byte) 1);
        this.r = riVar;
        if (ue6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        riVar.setGravity(i);
        xtb.U(riVar, zsb.L6, vsbVar);
        riVar.setTextSize(gl.O(15.0f));
        addView(riVar, rxe.d(-1, 18.0f, (ue6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        c4f.b(riVar, 0.04f, 1.2f);
    }
}
