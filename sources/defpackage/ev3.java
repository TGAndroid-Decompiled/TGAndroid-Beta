package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class ev3 extends qg0 {
    public final xxa s;
    public TLObject w;

    public ev3(Context context, k0c k0cVar) {
        super(context, k0cVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        xxa xxaVar = this.e;
        int i2 = p0c.v6;
        r1c.W(xxaVar, i2, k0cVar);
        xxa xxaVar2 = new xxa(context);
        this.s = xxaVar2;
        xxaVar2.setTextSize(16);
        r1c.W(xxaVar2, i2, k0cVar);
        if (wi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        xxaVar2.setGravity(i);
        addView(xxaVar2);
        boolean z = wi6.a0;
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
        xxaVar2.setLayoutParams(o6f.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}
