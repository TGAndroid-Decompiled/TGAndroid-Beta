package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class av3 extends qg0 {
    public final sva s;
    public TLObject w;

    public av3(Context context, rxb rxbVar) {
        super(context, rxbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        sva svaVar = this.e;
        int i2 = vxb.v6;
        xyb.W(svaVar, i2, rxbVar);
        sva svaVar2 = new sva(context);
        this.s = svaVar2;
        svaVar2.setTextSize(16);
        xyb.W(svaVar2, i2, rxbVar);
        if (fi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        svaVar2.setGravity(i);
        addView(svaVar2);
        boolean z = fi6.a0;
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
        svaVar2.setLayoutParams(x2f.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}
