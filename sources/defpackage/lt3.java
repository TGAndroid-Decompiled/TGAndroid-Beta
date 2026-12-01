package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class lt3 extends sf0 {
    public final dra s;
    public TLObject w;

    public lt3(Context context, ysb ysbVar) {
        super(context, ysbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        dra draVar = this.e;
        int i2 = ctb.B6;
        aub.W(draVar, i2, ysbVar);
        dra draVar2 = new dra(context);
        this.s = draVar2;
        draVar2.setTextSize(16);
        aub.W(draVar2, i2, ysbVar);
        if (ve6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        draVar2.setGravity(i);
        addView(draVar2);
        boolean z = ve6.a0;
        int i3 = (z ? 3 : 5) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 20.0f;
        }
        draVar2.setLayoutParams(uxe.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}
