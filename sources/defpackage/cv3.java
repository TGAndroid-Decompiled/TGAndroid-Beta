package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class cv3 extends qg0 {
    public final vva s;
    public TLObject w;

    public cv3(Context context, yxb yxbVar) {
        super(context, yxbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        vva vvaVar = this.e;
        int i2 = cyb.v6;
        ezb.W(vvaVar, i2, yxbVar);
        vva vvaVar2 = new vva(context);
        this.s = vvaVar2;
        vvaVar2.setTextSize(16);
        ezb.W(vvaVar2, i2, yxbVar);
        if (hi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        vvaVar2.setGravity(i);
        addView(vvaVar2);
        boolean z = hi6.a0;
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
        vvaVar2.setLayoutParams(h3f.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}
