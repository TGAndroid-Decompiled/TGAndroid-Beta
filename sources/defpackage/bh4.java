package defpackage;

import android.content.Context;
public final class bh4 extends mi5 {
    public final ri r;

    public bh4(Context context, ysb ysbVar) {
        super(context);
        int i;
        ri riVar = new ri(context, true, true, true, (byte) 1);
        this.r = riVar;
        if (ve6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        riVar.setGravity(i);
        aub.U(riVar, ctb.L6, ysbVar);
        riVar.setTextSize(gl.O(15.0f));
        addView(riVar, uxe.d(-1, 18.0f, (ve6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        f4f.b(riVar, 0.04f, 1.2f);
    }
}
