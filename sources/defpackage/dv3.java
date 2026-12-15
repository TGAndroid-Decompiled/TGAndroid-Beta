package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class dv3 extends qg0 {
    public final yva s;
    public TLObject w;

    public dv3(Context context, cyb cybVar) {
        super(context, cybVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        yva yvaVar = this.e;
        int i2 = gyb.v6;
        izb.W(yvaVar, i2, cybVar);
        yva yvaVar2 = new yva(context);
        this.s = yvaVar2;
        yvaVar2.setTextSize(16);
        izb.W(yvaVar2, i2, cybVar);
        if (ki6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        yvaVar2.setGravity(i);
        addView(yvaVar2);
        boolean z = ki6.a0;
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
        yvaVar2.setLayoutParams(l3f.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}
