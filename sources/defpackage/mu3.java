package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class mu3 extends qg0 {
    public final kua s;
    public TLObject w;

    public mu3(Context context, ewb ewbVar) {
        super(context, ewbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        kua kuaVar = this.e;
        int i2 = jwb.B6;
        hxb.W(kuaVar, i2, ewbVar);
        kua kuaVar2 = new kua(context);
        this.s = kuaVar2;
        kuaVar2.setTextSize(16);
        hxb.W(kuaVar2, i2, ewbVar);
        if (jh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        kuaVar2.setGravity(i);
        addView(kuaVar2);
        boolean z = jh6.a0;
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
        kuaVar2.setLayoutParams(b1f.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}
